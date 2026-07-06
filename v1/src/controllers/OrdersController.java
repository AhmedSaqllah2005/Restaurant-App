package controllers;

import activeone.MenuItem;
import activeone.Order;
import activeone.Tables;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class OrdersController implements Initializable {

    @FXML
    private ComboBox<Tables> tableSelectCombo; 
    @FXML
    private ComboBox<String> statusCombo; 
    @FXML
    private ComboBox<MenuItem> itemSelectCombo1;
    @FXML
    private TextField quantityField1;          

    @FXML
    private TableView<Order> ordersTable;     
    
    @FXML
    private TableColumn<Order, Integer> colOrderId;
    @FXML
    private TableColumn<Order, Integer> colOrderTable;
    @FXML
    private TableColumn<Order, String> colOrderItem;  
    @FXML
    private TableColumn<Order, Integer> colOrderQty;
    @FXML
    private TableColumn<Order, String> colStatus;
    @FXML
    private TableColumn<Order, Double> celTotlaPrice;
    @FXML
    private TextField OrderIDTextFiled;
    @FXML
    private Button ResetButtoun;
    @FXML
    private Button AddButoun;
    @FXML
    private Button FinalBackBtn;

    @Override
public void initialize(URL url, ResourceBundle rb) {
    this.colOrderId.setCellValueFactory(new PropertyValueFactory("id"));
    this.colOrderTable.setCellValueFactory(new PropertyValueFactory("tableId"));
    
    this.colOrderItem.setCellValueFactory(new PropertyValueFactory("itemName")); 
    
    this.colOrderQty.setCellValueFactory(new PropertyValueFactory("quantity"));
    this.colStatus.setCellValueFactory(new PropertyValueFactory("status"));  
    this.celTotlaPrice.setCellValueFactory(new PropertyValueFactory("totalPrice"));  // MenuIteam 
    
    itemSelectCombo1.setItems(MenuController.menuData);
   tableSelectCombo.setItems(  TablesController.tablesData);    
    statusCombo.getItems().addAll("Pending", "Preparing", "Served");
}

    @FXML
    private void handleAddOrder(ActionEvent event) {
            int id = Integer.parseInt(OrderIDTextFiled.getText());
            Tables tableId = tableSelectCombo.getValue();
            
       MenuItem selectedItem = itemSelectCombo1.getValue(); 
            
            int qty = Integer.parseInt(quantityField1.getText());
            String status = statusCombo.getValue();

            Order newOrder = new Order(id, tableId, selectedItem.getId(), status, qty, selectedItem); 
            ordersTable.getItems().add(newOrder);

            quantityField1.clear();
            OrderIDTextFiled.clear();

       
    }

    @FXML
    private void handleRestOrder(ActionEvent event) {
        
        this.ordersTable.getItems().clear();
    }



    @FXML
    private void handleBack(ActionEvent event) throws IOException {
                  Pane e =FXMLLoader.load(getClass().getResource("/activeone/Dashboard.fxml"));
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                Scene sc = new Scene(e);
                stage.setScene(sc);
                stage.show();
    }
                
             
    
} // 