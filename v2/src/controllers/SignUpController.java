/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import activeone.PasswordUtil;
import activeone.User;
import activeone.UserFileHandler;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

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

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }    

    @FXML
    private void handleRegister(ActionEvent event) throws IOException { // باختصار بقارن كلمة  السر مع الكونفيرم لانو لازم يكونو زي بعض
        if(! this.passwordField.getText().equals(this.confirmPasswordField.getText())){ //اذا لأ بطبع اليرت انو في مشكلة
            Alert a  = new Alert(Alert.AlertType.ERROR);
            a.setTitle("Unable to Sing Up");
            a.setContentText("The passowrd not similar");
            a.show();
        }else if (this.confirmPasswordField.getText().isEmpty() || this.emailField.getText().isEmpty() ||
        this.firstNameField.getText().isEmpty() || this.lastNameField.getText().isEmpty() || this.passwordField.getText().isEmpty())
        {
         Alert aW = new Alert(Alert.AlertType.WARNING);
         aW.setContentText("There is Emptey Input !!");
        aW.show();
        }else if(this.passwordField.getText().equals(this.confirmPasswordField.getText())){ // اذا تمام بخزن العناصر وبضيفهم على الاوبجت
    String fName = firstNameField.getText();
    String lName = lastNameField.getText();
    String email = emailField.getText();
        List<User> users = UserFileHandler.loadUsers(); // روحت على الفايل وقريب الفايل
        boolean isFound = users.stream().anyMatch(i -> i.getEmail().equalsIgnoreCase(email)); 
        // استخدمت الامبيد  عشان اتأكد انو ما في تكرار للاميميل
       
    String password = passwordField.getText();
            
    String Hash = PasswordUtil.encryptMD5(password);
    
    int IDR = PasswordUtil.generateRandomId();
    if (! isFound){
    User us = new User(IDR,fName , lName , email , Hash);// ثم بحفظهم بالفايل ونتقل مباشرة على صفحة تسجيل الدخول
            try {
                UserFileHandler.saveUser(us);
            } catch (IOException ex) {
                Logger.getLogger(SignUpController.class.getName()).log(Level.SEVERE, null, ex);
            }
   
      
            try {
                this.p = FXMLLoader.load(getClass().getResource("/activeone/Login.fxml"));// كلمة السر تمام بوديني على تسجيل الدخول عشان يسجلها كمان رة
            } catch (IOException ex) {
                Logger.getLogger(SignUpController.class.getName()).log(Level.SEVERE, null, ex);
            }
    
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene sc = new Scene(this.p);
        stage.setScene(sc);
        stage.setTitle("Login");
        stage.show();
        
        }else{
     Alert a = new Alert(Alert.AlertType.ERROR);
    a.setContentText("Email Already Exists");
    a.show();
    }
        }else{
            System.out.println("UnExpted Error !! ");
        }
    }

    @FXML
    private void handleBackToLogin(ActionEvent event) { // ضغط زبط بالك بودي على صفحة اللوقن
        
             try{
         this.p  = FXMLLoader.load(getClass().getResource("/activeone/Login.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene sc = new Scene(p);
        stage.setScene(sc);
        stage.setTitle("Login");
        stage.show();

        
        }catch(Exception d){
            System.out.println(d.getMessage());
        }
        
        
        
        
        
        
        
    }
    
}
