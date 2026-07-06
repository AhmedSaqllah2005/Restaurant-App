package controllers;

import activeone.Alerts;
import activeone.DachBord;
import activeone.MenuItem;
import activeone.Order;
import activeone.Tables;
import java.net.URL;
import java.util.Comparator;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class OrdersController implements Initializable {
     

    @FXML 
    private TextField OrderIDTextFiled;
    @FXML
    private ComboBox<Tables> tableSelectCombo;
    @FXML
    private ComboBox<MenuItem> itemSelectCombo1;
    @FXML
    
   private TextField quantityField1;
    @FXML
    private ComboBox<String> statusCombo;
    @FXML
    private Button AddButoun;
    @FXML
    private Button EditOrder;
    @FXML
    private Button DeleteORder;
    @FXML
    private TextField textFiledSearch;
    @FXML
    private ComboBox<String> ComboBoxSorted;
    @FXML
    private Button HandelButtounSearch;
    @FXML
    private TableView<Order> ordersTable;
    @FXML
    private TableColumn<Order, Integer> colOrderId;
    @FXML 
    private TableColumn<Order, String> colOrderTable;
    @FXML 
    private TableColumn<Order, String> colOrderItem;
    @FXML
    private TableColumn<Order, Integer> colOrderQty;
    @FXML
    private TableColumn<Order, String> colStatus;
    @FXML 
    private TableColumn<Order, Double> celTotlaPrice;
    @FXML 
    private Button ResetButtoun;
    @FXML
    private Button FinalBackBtn;
                               //هان خزنت العناصر الاوبزر عشان اضيفهم في الكومبوكس 
    private ObservableList<Order> ordersData = FXCollections.observableArrayList();
    private ObservableList<Tables> tablesData = FXCollections.observableArrayList();
    private ObservableList<MenuItem> menuData  = FXCollections.observableArrayList();

    private Alerts con;//عشان اطبع رسالة الخطأ
    private DachBord dash;//عشان اختصر الانتقالات
    private EntityManagerFactory ef = Persistence.createEntityManagerFactory("Ass2PU");//نفس الترتيب 
    //Persistence  و Factory و EntityManager و الامر الي بدنا نحطه

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        con  = new Alerts();
        dash = new DachBord();
        
            //عرفت الخلايا لكل الجدول
        colOrderId.setCellValueFactory(new PropertyValueFactory<>("id"));

        // رقم الطاولة من داخل object الـ Tables
        colOrderTable.setCellValueFactory(data -> {
            Tables t = data.getValue().getTable();
            return new SimpleStringProperty(t != null ? String.valueOf(t.getNoOfTable()) : "—");
        });

        // اسم الوجبة من داخل object الـ MenuItem
        colOrderItem.setCellValueFactory(data -> {
            MenuItem m = data.getValue().getItem();
            return new SimpleStringProperty(m != null ? m.getName() : "—");
        });

        colOrderQty.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        celTotlaPrice.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));

        ordersTable.setItems(ordersData);//ربط الجدول في المخزن تبعي

        loadComboData();

        tableSelectCombo.setItems(tablesData); // ضفت الكومبوا بوكس
        itemSelectCombo1.setItems(menuData);
        statusCombo.getItems().addAll("Preparing", "Served", "Cancelled");
        ComboBoxSorted.getItems().addAll("ASC", "DESC");

        ordersTable.getSelectionModel().selectedItemProperty()
                .addListener((old, current, newItem) -> {
            if (newItem != null) {//add listner بمجرد الضفط بضع العناصر في الانبت
                OrderIDTextFiled.setText(String.valueOf(newItem.getId()));
                tableSelectCombo.setValue(newItem.getTable());
                itemSelectCombo1.setValue(newItem.getItem());
                quantityField1.setText(String.valueOf(newItem.getQuantity()));
                statusCombo.setValue(newItem.getStatus());
            }
        });

        OrderIDTextFiled.setEditable(false);//ممنوغ اي حدا يكتب في خانة الايدي
        Reload_Store();//تحديث للمخزن
    }

    
    private void loadComboData() { // هان ميود مهمة انا اعملتها انو يجيب كل العناصر الي موجود في جدول التيبلز ونخزنها
                                  // في الاوبرز ليست وهذا للمنيوا عشان تتحدث اول بأول
        EntityManager em = ef.createEntityManager();
        tablesData.clear();
        menuData.clear();
        tablesData.addAll(em.createNamedQuery("Tables.AllIteams", Tables.class).getResultList());
        menuData.addAll(em.createNamedQuery("Menu_All_Iteams", MenuItem.class).getResultList());
        em.close();
    }

    @FXML
    private void handleAddOrder(ActionEvent event) {
        try { // خزنت المتغيرات وطبعا الجدول والمنيو حطيتهم متغيرات لانو الكومبو بوكس بخزن اوبجكتس
            Tables selectedTable = tableSelectCombo.getValue();
            MenuItem selectedItem = itemSelectCombo1.getValue();
            String status = statusCombo.getValue();
            String qtyText = quantityField1.getText();

            if (selectedTable == null || selectedItem == null // عشان اضمن انو ما في اي مشاكل ممنوع يكون فارغ 
                    || status == null || qtyText.isEmpty()) {
                con.Erro_Massege("Error", "Please fill all fields");
            }

            int qty = Integer.parseInt(qtyText);
            double total = selectedItem.getPrice() * qty;

            //getTrancaiton : اخدناه مخصصة للاضافة والحذف والتعديل والكلام هاد فهان بدي اعمل عملية اضفاةة
            Order o = new Order();
            o.setTable(selectedTable);
            o.setItem(selectedItem);
            o.setQuantity(qty);
            o.setStatus(status);
            o.setTotalPrice(total);
            //خزنتهم بالاوجطنت عشان اضيفوا في 
            //persist

            EntityManager em = ef.createEntityManager();//انشا الانتيت
            em.getTransaction().begin();//البداية
            em.persist(o);//حفظتها
            em.getTransaction().commit();//النهاية
            em.close();//سكرت الانتي كون المهمة خلصت

            Reload_Store();//تحديث
            clearFields();
            
        } catch (Exception e) {
            con.Erro_Massege("Error", "Failed to add: " + e.getMessage());
        }
    }

    @FXML
    private void handleEditOrder(ActionEvent event) {
        try {
            //نفس الفكرة
            int id  = Integer.parseInt(OrderIDTextFiled.getText().trim());
            int qty = Integer.parseInt(quantityField1.getText().trim());
            String status = statusCombo.getValue();

            if (status == null) {
                con.Erro_Massege("Error", "Select a status");
                
            }
            
            EntityManager em = ef.createEntityManager();
            em.getTransaction().begin();
            em.createNamedQuery("Order.update")
              .setParameter("status",   status) // عشان المقارنة
              .setParameter("quantity", qty)
              .setParameter("id",       id)
              .executeUpdate();
            em.getTransaction().commit();
            em.close();

            Reload_Store();
            clearFields();

        } catch (Exception e) {
            con.Erro_Massege("Error", "Failed to edit: " + e.getMessage());
        }
    }

    @FXML
    private void HandelDeleteOrder(ActionEvent event) {
        try {
            int id = Integer.parseInt(OrderIDTextFiled.getText().trim());

            EntityManager em = ef.createEntityManager();
            em.getTransaction().begin();
            em.createNamedQuery("Order.delete")
              .setParameter("id", id)
              .executeUpdate();
            em.getTransaction().commit();
            em.close();

            Reload_Store();
            clearFields();

        }catch (Exception e) {
            con.Erro_Massege("Error", "Select a row first");
        }
    }

    @FXML
    private void ComboBoxSorted(ActionEvent event) {
        String val = ComboBoxSorted.getValue();
        if (val == null) {
            con.Erro_Massege("Erorr!!", "Selected To Sorted");
        }

        List<Order> sorted;
        if (val.equals("ASC")) {
            sorted = ordersData.stream()
                    .sorted(Comparator.comparingDouble(Order::getTotalPrice))
                    .collect(Collectors.toList());
        } else {
            sorted = ordersData.stream()
                    .sorted(Comparator.comparingDouble(Order::getTotalPrice).reversed())
                    .collect(Collectors.toList());
        }
        ordersTable.setItems(FXCollections.observableArrayList(sorted));
    }

    @FXML
    private void ButtounSearcg(ActionEvent event) {
        String input = textFiledSearch.getText().trim();
        if (input.isEmpty()) {
            con.Erro_Massege("Error", "Enter table number");
            return;
        }
        try {
            int tableNum = Integer.parseInt(input);
            List<Order> result = ordersData.stream()
                    .filter(o -> o.getTable() != null
                              && o.getTable().getNoOfTable() == tableNum)
                    .collect(Collectors.toList());

            if (result.isEmpty()) {
                con.Erro_Massege("Not Found", "No orders for table " + tableNum);
            } else {
                ordersTable.setItems(FXCollections.observableArrayList(result));
            }
        } catch (NumberFormatException e) {
            con.Erro_Massege("Error", "Enter a valid number");
        }
    }

    @FXML
    private void handleRestOrder(ActionEvent event) {
        ordersTable.setItems(ordersData);
    }

    @FXML
    private void handleBack(ActionEvent event) {
        dash.addDach("Dashboard.fxml", event, "Dashboard");
    }

    public void Reload_Store() {
        ordersData.clear();
        EntityManager em = ef.createEntityManager();
        ordersData.addAll(
            em.createNamedQuery("Order_AllIteams", Order.class).getResultList()
        );
        em.close();
    }

    private void clearFields() {
        OrderIDTextFiled.clear();
        tableSelectCombo.getSelectionModel().clearSelection();
        itemSelectCombo1.getSelectionModel().clearSelection();
        quantityField1.clear();
        statusCombo.getSelectionModel().clearSelection();
    }
}