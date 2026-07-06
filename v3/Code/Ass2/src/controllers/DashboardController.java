/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import activeone.Connection_DB;
import activeone.DachBord;
import com.sun.jdi.connect.spi.Connection;
import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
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
    
    @FXML
    private ImageView imageView;
    private DachBord x;
    // هان حطيت جملة ترحيببة وزعت عناصر ب 
    //border pane
    // وحطيت مجموعة من الانبت كلوا عن طريق البيلدر
    @FXML
    private Label LabelWelcome;
    private Connection_DB cd;


    @Override
    public void initialize(URL url, ResourceBundle rb) {
        x = new DachBord(); // فعلت الداش بورد عشان اضيف اختصار الانتقال من الصفحات
        cd = new Connection_DB();//فعلت الاتصال عشان اشغل ميثود التصال بقادعة البينات
        String  result = "";
        java.sql.Connection x =  cd.Conf_conn();
        try {
            ResultSet rs = x.createStatement().executeQuery("SELECT first_name , last_name FROM users ");
            while(rs.next()){
                String f_name = rs.getString("first_name");
                String l_name= rs.getString("last_name");
                result = f_name +" "+ l_name;
                
            }
            this.LabelWelcome.setText("Welcome Mr : "+result);
        } catch (SQLException ex) {
            cd.Erro_Massege("Eror", "Invalid Connected");
        }
        
        
        
        
    }    

    @FXML
    private void showTables(ActionEvent event) { // بوديني على الجدول
                                                       // حطيت عنوان الجداول
                x.addDach("Tables.fxml", event, "Tables");
    }

    @FXML
    private void showMenu(ActionEvent event) {//بوديين على المنيو
                                                       // حطيت عنوان المينيوا

             x.addDach("Menu.fxml", event, "Menue");

    }

    @FXML
    private void showOrders(ActionEvent event) {//بوديني على الاوردرز
                                               // حطيت عنوان الاوردر
       x.addDach("Orders.fxml", event, "Orders");

    }

    @FXML
    private void handleLogout(ActionEvent event) { // بوديني على صفحة التسجيل
                                                       // حطيت عنوان التسجيل

        x.addDach("Login.fxml", event, "Login");

      
    }
    
}
