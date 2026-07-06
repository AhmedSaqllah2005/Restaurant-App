/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import activeone.Alerts;
import activeone.Concat;
import activeone.DachBord;
import activeone.User;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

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
    private Alerts s;
    private EntityManagerFactory ef = Persistence.createEntityManagerFactory("Ass2PU");
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        x = new DachBord(); // فعلت الداش بورد عشان اضيف اختصار الانتقال من الصفحات
        EntityManager em =   ef.createEntityManager();
      User u =   (User) em.createNamedQuery("Select_Name_Dach")//استدعيت هاي الكويري الي بتطبع الاسم الاول والتاني حسب تطابق الايميل
              .setParameter("email",Concat.email )//المقارنة بين الايميل و الساتيك الي ربتطها في اللوقن مع اللاميل
              .getSingleResult();
           String fname = u.getFirstName();
           String lname = u.getLastName();
           
           this.LabelWelcome.setText("Weclome : "+fname +" " + lname);
                
        
       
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
    private void showBills(ActionEvent event) {
        x.addDach("Bills.fxml", event, "Bills");  
    }

    @FXML
    private void showReports(ActionEvent event) {
        x.addDach("Reports.fxml", event, "Reports");
    }

    @FXML
    private void handleLogout(ActionEvent event) { // بوديني على صفحة التسجيل
                                                       // حطيت عنوان التسجيل

        x.addDach("Login.fxml", event, "Login");

      
    }
    
}
