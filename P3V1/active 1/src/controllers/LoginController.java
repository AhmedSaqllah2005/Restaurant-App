/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import activeone.PasswordUtil;
import activeone.User;
import activeone.UserFileHandler;
import java.io.FileNotFoundException;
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
public class LoginController implements Initializable {

    @FXML
    private TextField emailField;
    @FXML
    private PasswordField passwordField;
    private Alert al;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }    

    @FXML
    
    private void handleLogin(ActionEvent event) {
            boolean isFound = false;

        if(this.emailField.getText().isEmpty() || this.passwordField.getText().isEmpty()){
            al = new Alert(Alert.AlertType.ERROR);
            al.setTitle("Unable To Login");
            al.setContentText("The Email or Password is Emptey");
            al.show();
            
        }else {
                 String email =   this.emailField.getText();
            String pass  = this.passwordField.getText();
       String hashP =      PasswordUtil.encryptMD5(pass);
            
     
            try {
                List<User>l =  UserFileHandler.loadUsers();
                for(User cuurent : l){
                    if(cuurent.getEmail().equals(email) && cuurent.getPasswordHash().equals(hashP) ){
                  Pane e =FXMLLoader.load(getClass().getResource("/activeone/Dashboard.fxml"));
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                Scene sc = new Scene(e);
                stage.setScene(sc);
                isFound = true;
                stage.show();
                    }
                }
                
            } catch (IOException ex) {
                System.out.println(ex.getMessage());
            }
            
               
            
            
            
            
            
        }
        
        if(!isFound){
            Alert s = new Alert(Alert.AlertType.WARNING);
            s.setContentText("Eroor in the password or email !!");
            s.show();
        }
        
        
        
    }

    @FXML
    private void handleGoToSignUp(ActionEvent event) {
        try{
        Pane p  = FXMLLoader.load(getClass().getResource("/activeone/SignUp.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene sc = new Scene(p);
        stage.setScene(sc);
        stage.show();
        }catch(Exception d){
            System.out.println(d.getMessage());
        }
        
    }
    
}
