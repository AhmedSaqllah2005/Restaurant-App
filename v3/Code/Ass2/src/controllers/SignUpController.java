/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import activeone.Connection_DB;
import activeone.DachBord;
import activeone.PasswordUtil;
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
    
   private  Pane p;
   private Connection_DB con;
   private  Connection co;
   private DachBord das; 

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        das = new DachBord();
    }    

    @FXML
    private void handleRegister(ActionEvent event) throws IOException { // باختصار بقارن كلمة  السر مع الكونفيرم لانو لازم يكونو زي بعض
        Connection_DB x =  new Connection_DB();
        
        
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
     // هان خزنت اوامر تيكست
              String selctEmai = "SELECT email FROM users Where email = ?";

            if (email.contains("@gmail.com")&& password.length() >=8){ // اذا علامة الايميل موجودة في الانبت تم هاي العملية
             String Hash = PasswordUtil.encryptMD5(password);
          
                try{
                    con = new Connection_DB();
                      co = con.Conf_conn();
                 PreparedStatement checkStmt = co.prepareStatement(selctEmai);//حطيت امر 
                checkStmt.setString(1, email); // قتلتوا انو المقارنة من الاتربيوتس كلها رح يقاران الايميل
                ResultSet rs = checkStmt.executeQuery(); // بخزن ناتج الايميل في الريزلت سيت
                if(rs.next()){ // اذا كانت مكررة يبعت رسالة خطأ
                    x.Erro_Massege("Emial !!", "Emial is exist");
                }   // لم تكن بتم عملية الاضافة 
                   String SQL = "INSERT INTO users (first_name , last_name , email , password_hash) VALUES(? , ? , ? , ?)";
                 PreparedStatement ps  = co.prepareStatement(SQL); //فعلنا  PreparedStatement عشان بمنع الثعرات

                ps.setString(1, fName); // حددنا كل عنصر على حسب مكانوا بدل علامة الاستفهام
                ps.setString(2 , lName);
                ps.setString(3 , email);
                ps.setString(4, Hash);
               ps.executeUpdate();// عشان يحدث عملية الاضافة

                ps.close();
                
                  this.p = FXMLLoader.load(getClass().getResource("/activeone/Login.fxml"));// كلمة السر تمام بوديني على تسجيل الدخول عشان يسجلها كمان رة
              
                      das.addDach("Login.fxml", event, "Login");
                      
            
                
                }catch(Exception f){ 
                    x.Erro_Massege("Error !! ", "unexcpted Error in the Connectin");
                }
                
            }else{
                x.Erro_Massege("Error", "You Must Write @gmial.com in email input and password At Least 8 Charchater Or Number");
            }
 

        
        }
    }
    
    

    @FXML
    private void handleBackToLogin(ActionEvent event) { // ضغط زبط بالك بودي على صفحة اللوقن
        
        das.addDach("Login.fxml", event, "Login");

       
        }
        
        
        
        
        
        
        
    }
    

