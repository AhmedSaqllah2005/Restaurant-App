/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author HP
 */
public class DashboardController implements Initializable { 
    

    @FXML
    private StackPane contentArea; 
    @FXML
    private Label welcomeLabel;
    
      Parent x;
    @FXML
    private ImageView imageView;
    // هان حطيت جملة ترحيببة وزعت عناصر ب 
    //border pane
    // وحطيت مجموعة من الانبت كلوا عن طريق البيلدر


    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }    

    @FXML
    private void showTables(ActionEvent event) { // بوديني على الجدول
                                                       // حطيت عنوان الجداول

                try {
              Parent x =  FXMLLoader.load(getClass().getResource("/activeone/Tables.fxml"));
              Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(x));
        stage.setTitle("Tables");
        stage.show();
        } catch (IOException ex) {
                    System.out.println(ex.getMessage());
        }
    }

    @FXML
    private void showMenu(ActionEvent event) {//بوديين على المنيو
                                                       // حطيت عنوان المينيوا

             try {
               x =  FXMLLoader.load(getClass().getResource("/activeone/Menu.fxml"));
              Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(x));
        stage.setTitle("Menue");
        stage.show();
        } catch (IOException ex) {
            Logger.getLogger(DashboardController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @FXML
    private void showOrders(ActionEvent event) {//بوديني على الاوردرز
                                               // حطيت عنوان الاوردر
               try {
               x =  FXMLLoader.load(getClass().getResource("/activeone/Orders.fxml"));
              Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(x));
        stage.setTitle("Order");
        stage.show();
        } catch (IOException ex) {
            Logger.getLogger(DashboardController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @FXML
    private void handleLogout(ActionEvent event) { // بوديني على صفحة التسجيل
                                                       // حطيت عنوان التسجيل

        try {
               x =  FXMLLoader.load(getClass().getResource("/activeone/Login.fxml"));
              Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(x));
        stage.setTitle("Login");
        stage.show();
        } catch (IOException ex) {
            Logger.getLogger(DashboardController.class.getName()).log(Level.SEVERE, null, ex);
        }
      
    }
    
}
