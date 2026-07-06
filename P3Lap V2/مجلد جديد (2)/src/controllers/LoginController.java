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
public class LoginController implements Initializable {

    @FXML
    private TextField emailField; // الايميل
    @FXML
    private PasswordField passwordField; // كلمة السر
    private Alert al; // رسالة الخطأ

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }    

    @FXML
    
    private void handleLogin(ActionEvent event) throws IOException { // اذا كانت فاضية يبعت رسالة خطا
        if(this.emailField.getText().isEmpty() || this.passwordField.getText().isEmpty()){
            al = new Alert(Alert.AlertType.ERROR);
            al.setTitle("Unable To Login");
            al.setContentText("The Email or Password is Emptey");
            al.show();
            
        }else { // اذا لأ بخزن ادخال الانبت وبعمل عملية تشفير لكلمر السر
                 String email =   this.emailField.getText();
            String pass  = this.passwordField.getText();
       String hashP =      PasswordUtil.encryptMD5(pass);
            
     
                List<User>l =  UserFileHandler.loadUsers();
                 // هان استبدلت اللوب العادية بلامبيد عشان اتأكد الايميل والباسورد هل موجود ام غير موجود
                boolean isFoundEmail = l.stream().anyMatch(i -> i .getEmail().equals(email) &&
                        i.getPasswordHash().equals(hashP));
                      if (isFoundEmail){
                  Pane e =FXMLLoader.load(getClass().getResource("/activeone/Dashboard.fxml"));
                  // ذا تمام بدخل على الداش بورد بدون اي مشكلة
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                Scene sc = new Scene(e);
                stage.setScene(sc);
                stage.setTitle("Dashboard");
                stage.show();
                    }else{ // اذا فشي تطابق بطيع  رسالة خطأ
                              Alert s = new Alert(Alert.AlertType.ERROR);
                            s.setContentText("Error in the password or email !!");
                                    s.show();
                      }
                }
    }

    @FXML
    private void handleGoToSignUp(ActionEvent event) {
        try{ // بودييني على صفحة تسجيل 
        Pane p  = FXMLLoader.load(getClass().getResource("/activeone/SignUp.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene sc = new Scene(p);
        stage.setScene(sc);
        stage.setTitle("Sing Up");
        stage.show();
        }catch(Exception d){
            System.out.println(d.getMessage());
        }
        
    }
    
}
