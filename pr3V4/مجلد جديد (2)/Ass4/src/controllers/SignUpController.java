/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import activeone.Alerts;
import activeone.DachBord;
import activeone.PasswordUtil;
import activeone.User;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import java.sql.PreparedStatement;
import java.sql.*;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
/**
 * FXML Controller class
 *
 * @author HP
 */
public class SignUpController implements Initializable {

    @FXML
    private TextField firstNameField;// ادخال الاسم الاول
    @FXML
    private TextField lastNameField; // التاني
    @FXML
    private TextField emailField; // الايميل 
    @FXML
    private PasswordField passwordField; // كلمة السر
    @FXML
    private PasswordField confirmPasswordField;// نفس كلمة السر السابقة
   private Alerts x;
   private DachBord das; 
   private EntityManagerFactory fm = Persistence.createEntityManagerFactory("Ass2PU"); 
    //ضفناها وترتيب هو 
    //Persistence them  EntityManagerFactory them EntityManager them Sql Command 

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        das = new DachBord();
        x =  new Alerts();

    }    

    @FXML
    private void handleRegister(ActionEvent event) throws IOException { // باختصار بقارن كلمة  السر مع الكونفيرم لانو لازم يكونو زي بعض
        
        
        if(! this.passwordField.getText().equals(this.confirmPasswordField.getText())){ //اذا لأ بطبع اليرت انو في مشكلة
            x.Erro_Massege("Unable to Sing Up", "The passowrd not similar"); // استدعيت الميثود وهاي الطريقة أرتب
                       
        }else if (this.confirmPasswordField.getText().isEmpty() || this.emailField.getText().isEmpty() ||
        this.firstNameField.getText().isEmpty() || this.lastNameField.getText().isEmpty() || this.passwordField.getText().isEmpty())
        {
         x.Erro_Massege("There is Emptey Input !!", "Erro");
        }else if(this.passwordField.getText().equals(this.confirmPasswordField.getText())){ // اذا تمام بخزن العناصر وبضيفهم على الاوبجت
     String fName = firstNameField.getText();
     String lName = lastNameField.getText();
     String email = emailField.getText();   
     String password = passwordField.getText();  

            if (email.contains("@gmail.com")&& password.length() >=8){ // اذا علامة الايميل موجودة في الانبت تم هاي العملية
             String Hash = PasswordUtil.encryptMD5(password);
            
             EntityManager em = fm.createEntityManager();  //انشأت العبارة هلقيت بدي استدعي الي بجيب كامل الاتربيوت عشان اقارن
                                                            //هل الايميل مخزن عندي مسبقا
           List<User> list = em.createNamedQuery("All_Iteams_Users").getResultList();
         
         boolean isFound =   list.stream().anyMatch(i -> i.getEmail().equals(email));//فعلت الامبيد بشوف الايميل وبعمل مقارنة
         
         if(isFound) {// اذا موجود ببعت رسالة خطأ
             x.Erro_Massege("Email !! ", "Email Is Exists");
         }else{ // اذا لأ بعرف الأوبجكت  وبخزن في الأوبجكت عشان اعمل عملية حفظ 
             
                User u = new User();   
                   u.setFirstName(fName);
                   u.setLastName(lName);
                   u.setEmail(email);
                   u.setPasswordHash(Hash);
                   
                   
                  em.getTransaction().begin();//بداية الترنزكشت
                  em.persist(u);//الحفظ
                  em.getTransaction().commit();//نهاية الترنزكشن
                  
                  
                  
                  
                  das.addDach("Login.fxml", event, "Login");// بعد ميخزن بوديني على الوق ان
                  em.close();

         }
             
            }else{
                x.Erro_Massege("Error", "You Must Write @gmial.com in email input and password At Least 8 Charchater Or Number");
            }//مفش علامة الاميل يبعت رسالة خطأ
 

        
        }
    }
    
    

    @FXML
    private void handleBackToLogin(ActionEvent event) { // ضغط زبط بالك بودي على صفحة اللوقن
        
        das.addDach("Login.fxml", event, "Login");

       
        }
        
        
        
        
        
        
        
    }
    

