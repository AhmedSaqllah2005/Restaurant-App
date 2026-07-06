/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import activeone.Alerts;
import activeone.Concat;
import activeone.DachBord;
import activeone.PasswordUtil;
import activeone.User;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 * FXML Controller class
 *
 * @author HP
 */
public class LoginController implements Initializable {

    @FXML
    private TextField emailField; // الايميل
    @FXML
    private PasswordField passwordField; // كلمة السر
    private Alerts x;
     private DachBord s;
     
    private EntityManagerFactory fm = Persistence.createEntityManagerFactory("Ass2PU");
        //ضفناها وترتيب هو 
    //Persistence them  EntityManagerFactory them EntityManager them Sql Command 


    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        s = new DachBord();
       x = new Alerts();
        
       

    }

    @FXML

    private void handleLogin(ActionEvent event) throws IOException { // اذا كانت فاضية يبعت رسالة خطا
        
        if (this.emailField.getText().isEmpty() || this.passwordField.getText().isEmpty()) {//اذا كان الانبت فاضي يطبع الكلام هاد

            x.Erro_Massege("Unable To Login", "The Email or Password is Emptey");

        } else  { // اذا لأ بخزن ادخال الانبت وبعمل عملية تشفير لكلمر السر
            try{
            String email = this.emailField.getText();
            String pass = this.passwordField.getText();
            String hashP = PasswordUtil.encryptMD5(pass);
            Concat.email = email; // ربطها عشان اقارنها في الداشبورد
            
            EntityManager em =fm.createEntityManager(); //انشأت الصنع ثم الانتيتي ثم امر الكويري
            
            User  u  = (User) em.createNamedQuery("Check_PasswordAndEmail")//حددت الكويري الي انشأتها
                   .setParameter("email", email)//حطيت العناصر الي بدي اقارنها ب سيت باراميتر
                    .setParameter("passwordHash", hashP)
                    .getSingleResult();//كون ناتج واحد يا اه يا لأ حطيت  سينقل
            
                    s.addDach("Dashboard.fxml", event, "Dashboard");
            

        }catch(Exception s){
         x.Erro_Massege("Unable To Login", "Invalid Password And Email");// في مشاكل بعمل راسلة خطأ

        }
        
    
    }
    }

    @FXML
    private void handleGoToSignUp(ActionEvent event) {
         // بودييني على صفحة تسجيل 
        s.addDach("SignUp.fxml", event, "Sign Up");

    }

}
