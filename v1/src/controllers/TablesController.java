/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import activeone.Tables;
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
import javafx.scene.control.Button;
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
public class TablesController implements Initializable {

    @FXML
    private TextField tableNumberField;
    @FXML
    private TextField capacityField;
    @FXML
    private TextField IDColunmTable;
    @FXML
    private TableColumn<Tables, String> IDColunm;
    @FXML
    private TableColumn<Tables, Integer> TableNumberColunm;
    @FXML
    private TableColumn<Tables, Integer> capacitColunm;
    @FXML
    private TableView<Tables> TableView;
    @FXML
    private Button ButtounReset;
    @FXML
    private Button Back;
       @FXML
    public static ObservableList<Tables> tablesData = FXCollections.observableArrayList();

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        IDColunm.setCellValueFactory(new PropertyValueFactory("id"));
        TableNumberColunm.setCellValueFactory(new PropertyValueFactory("NoOfTable"));
        capacitColunm.setCellValueFactory(new PropertyValueFactory("capacity"));
        
    }    

    @FXML
    private void handleSaveTable(ActionEvent event) {
        
        Tables t = new Tables();
        t.setId(this.IDColunmTable.getText());
        t.setNoOfTable(Integer.parseInt(this.tableNumberField.getText()));
        t.setCapacity(Integer.parseInt(this.capacityField.getText()));
        this.TableView.getItems().add(t);
        tablesData.add(t);
        
        this.IDColunmTable.clear();
        this.capacityField.clear();
        this.tableNumberField.clear();
        
        
        
        
    }

    @FXML
    private void HandelReset(ActionEvent event) {
        
        
        this.TableView.getItems().clear();
        
        
        
        
    }

    @FXML
    private void handelBackTable(ActionEvent event) throws IOException {
                  Pane e =FXMLLoader.load(getClass().getResource("/activeone/Dashboard.fxml"));
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                Scene sc = new Scene(e);
                stage.setScene(sc);
                stage.show();
    }
    
}
