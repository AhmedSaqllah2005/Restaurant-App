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
    private TextField firstNameField;
    @FXML
    private TextField lastNameField;
    @FXML
    private TextField emailField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private PasswordField confirmPasswordField;
    
   private  Pane p;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void handleRegister(ActionEvent event) {
        if(! this.passwordField.getText().equals(this.confirmPasswordField.getText())){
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
        }else if(this.passwordField.getText().equals(this.confirmPasswordField.getText())){
            
        
        
        
        
    String fName = firstNameField.getText();
    String lName = lastNameField.getText();
    String email = emailField.getText();
    String password = passwordField.getText();
            
    String Hash = PasswordUtil.encryptMD5(password);
    
    int IDR = PasswordUtil.generateRandomId();
    
    User us = new User(IDR,fName , lName , email , Hash);
            try {
                UserFileHandler.saveUser(us);
            } catch (IOException ex) {
                Logger.getLogger(SignUpController.class.getName()).log(Level.SEVERE, null, ex);
            }
   
      
            try {
                this.p = FXMLLoader.load(getClass().getResource("/activeone/Login.fxml"));
            } catch (IOException ex) {
                Logger.getLogger(SignUpController.class.getName()).log(Level.SEVERE, null, ex);
            }
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene sc = new Scene(this.p);
        stage.setScene(sc);
        stage.show();
        
        }else{
            System.out.println("unkonw Error!!");
        }
        }
    

    @FXML
    private void handleBackToLogin(ActionEvent event) {
        
             try{
         this.p  = FXMLLoader.load(getClass().getResource("/activeone/Login.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene sc = new Scene(p);
        stage.setScene(sc);
        stage.show();

        
        }catch(Exception d){
            System.out.println(d.getMessage());
        }
        
        
        
        
        
        
        
    }
    
}
