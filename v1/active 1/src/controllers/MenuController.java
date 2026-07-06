/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import activeone.MenuItem;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author HP
 */
public class MenuController implements Initializable {

    @FXML
    private TextField itemNameField;
    @FXML
    private TextField itemPriceField;
    @FXML
    private ComboBox<String> categoryComboBox;
    @FXML
    private TableView<MenuItem> menuTable;
    @FXML
    private TableColumn<MenuItem, Integer> colMenuId;
    @FXML
    private TableColumn<MenuItem, String> colItemName;
    @FXML
    private TableColumn<MenuItem, String> colCategory;
    @FXML
    private TableColumn<MenuItem, Double> colPrice;
    @FXML
    private Button ButtounSave;
    @FXML
    private TextField textFiledID;
    @FXML
    private Button ButtounReset;
    @FXML
    private Button ButtounBack;
    public static ObservableList<MenuItem> menuData = FXCollections.observableArrayList();

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        
        colMenuId.setCellValueFactory(new PropertyValueFactory("id"));
        colItemName.setCellValueFactory(new PropertyValueFactory("name"));
        colCategory.setCellValueFactory(new PropertyValueFactory("category"));
        colPrice.setCellValueFactory(new PropertyValueFactory("price"));   
        this.categoryComboBox.getItems().addAll("Food" , "Drink");
        this.menuTable.setItems(menuData);
        
    }    

    @FXML
    private void handleSaveItem(ActionEvent event) {
        
     int id =  Integer.parseInt(  this.textFiledID.getText());
    String name =  this.itemNameField.getText();
  String cobaBoxCate =   this.categoryComboBox.getValue();
double price=  Double.parseDouble(this.itemPriceField.getText());


boolean isDup = false;
for(MenuItem item:menuData ){
    if(item.getId() == id || item.getName().equals(name)){
        isDup = true;
    }

    
}



        
MenuItem x = new MenuItem(id , name ,cobaBoxCate ,price );
if(isDup){
    Alert al  = new Alert(Alert.AlertType.ERROR);
    al.setContentText("The Iteams is Duplicate : ");
    al.show();
    
}else{
menuData.add(x);
}
        
       
        
        
    }

    @FXML
    private void handelButtounReset(ActionEvent event) {
        
            menuData.clear();
    }

    @FXML
    private void handleButtounBack(ActionEvent event) throws IOException {
                  Pane e =FXMLLoader.load(getClass().getResource("/activeone/Dashboard.fxml"));
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                Scene sc = new Scene(e);
                stage.setScene(sc);
                stage.show();
    }
    
}
