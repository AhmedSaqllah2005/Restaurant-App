package controllers;

import activeone.Alerts;
import activeone.DachBord;
import activeone.Order;
import activeone.Tables;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.TextArea;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class BillsController implements Initializable {

    @FXML
    private ComboBox<Tables> tableComboBox;
    @FXML
    private Button GenerateBillButtoun;
    @FXML
    private Button CancelBillButtoun;
    @FXML
    private ProgressIndicator billProgressIndicator;
    @FXML
    private Label billStatusLabel;
    @FXML
    private TextArea billOutputArea;
    @FXML
    private Button BillBackButtoun;

    private Alerts con;
    private DachBord dash;
    private EntityManagerFactory ef = Persistence.createEntityManagerFactory("Ass2PU");
    private ObservableList<Tables> tablesData = FXCollections.observableArrayList();
    private Task currentTask;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        con = new Alerts();
        dash = new DachBord();

        EntityManager em = ef.createEntityManager();
        tablesData.addAll(em.createNamedQuery("Tables.AllIteams", Tables.class).getResultList());
        em.close();

        tableComboBox.setItems(tablesData);
        billProgressIndicator.setVisible(false);
    }

    @FXML
    private void handleGenerateBill(ActionEvent event) {
        Tables selectedTable = tableComboBox.getValue();

        if (selectedTable == null) {
            con.Erro_Massege("Error", "Please select a table first");
        }

        int tableId = selectedTable.getId();

        Task<String> task = new Task<String>() {
            @Override
            protected String call() throws Exception {
                updateMessage("Loading orders...");
                EntityManager em = ef.createEntityManager();
                try {
                    List<Order> orders = em.createNamedQuery("Order.findByTable")//بجيب العنصر على حسب الاي دي
                            .setParameter("tableId", tableId)
                            .getResultList();

                    if (orders.isEmpty()) {
                        return "No orders found for the selected table.";
                    }

                    StringBuilder sb = new StringBuilder();
                    sb.append(" BILL \n");
                    sb.append("Table: ").append(selectedTable.getNoOfTable()).append("\n");//بخزن عدد الطاولا

                    double finalTotal = 0;
                    int n = orders.size();//بخزن الحجم
                    for (int i = 0; i < n; i++) {
                        if (isCancelled()) {
                            break;
                        }
                        Order o = orders.get(i);
                        String itemName = o.getItem() != null ? o.getItem().getName() : "—";
                        double lineTotal = o.getItem() != null ? o.getItem().getPrice() * o.getQuantity() : 0;
                        finalTotal += lineTotal;
                        sb.append(itemName).append(" x").append(o.getQuantity())
                          .append("  ...$").append(String.format("%.2f", lineTotal)).append("\n");
                        updateProgress(i + 1, n);
                        updateMessage("Processed " + (i + 1) + "/" + n + " orders");
                    }

                    sb.append("\n----------------\n");
                    sb.append("TOTAL: $").append(String.format("%.2f", finalTotal)).append("\n");
                    sb.append("================\n");
                    return sb.toString();
                } finally {
                    em.close();
                }
            }
        };

        currentTask = task;
        billProgressIndicator.setVisible(true);
        billProgressIndicator.progressProperty().bind(task.progressProperty());
        billStatusLabel.textProperty().bind(task.messageProperty());
        GenerateBillButtoun.disableProperty().bind(task.runningProperty());

        task.setOnSucceeded(e -> {
            billOutputArea.setText(task.getValue());
            billProgressIndicator.setVisible(false);
            billStatusLabel.textProperty().unbind();
            billStatusLabel.setText("");
        });
        task.setOnFailed(e -> {
            con.Erro_Massege("Error", "Failed to generate bill: " + task.getException().getMessage());
            billProgressIndicator.setVisible(false);
            billStatusLabel.textProperty().unbind();
            billStatusLabel.setText("");
        });
        task.setOnCancelled(e -> {
            billProgressIndicator.setVisible(false);
            billStatusLabel.textProperty().unbind();
            billStatusLabel.setText("Cancelled");
            con.Erro_Massege("Info", "Bill generation canceled.");
        });

        new Thread(task, "bill-gen-task").start();
    }

    @FXML
    private void handleCancelBill(ActionEvent event) {
        if (currentTask != null && currentTask.isRunning()) {
            currentTask.cancel();
        }
    }

    @FXML
    private void handleBack(ActionEvent event) {
        dash.addDach("Dashboard.fxml", event, "Dashboard");
    }
}
