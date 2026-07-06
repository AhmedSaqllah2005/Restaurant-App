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
import java.sql.PreparedStatement;
import java.sql.SQLException;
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
import java.sql.*;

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
    private Connection_DB x;
    private Connection_DB con;
    private Connection co;
     private DachBord s;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        s = new DachBord();

    }

    @FXML

    private void handleLogin(ActionEvent event) throws IOException { // اذا كانت فاضية يبعت رسالة خطا
        x=  new Connection_DB (); // عشان يمرر رسالة الخطأ وميروحش على الكاتش مباشرة
        if (this.emailField.getText().isEmpty() || this.passwordField.getText().isEmpty()) {//اذا كان الانبت فاضي يطبع الكلام هاد

            x.Erro_Massege("Unable To Login", "The Email or Password is Emptey");

        } else { // اذا لأ بخزن ادخال الانبت وبعمل عملية تشفير لكلمر السر
            String email = this.emailField.getText();
            String pass = this.passwordField.getText();
            String hashP = PasswordUtil.encryptMD5(pass);

            String SQL = "SELECT password_hash FROM users Where password_hash = ? AND email = ? ";

            Connection_DB con = new Connection_DB();
            co = con.Conf_conn();
            try {
                PreparedStatement ps = co.prepareStatement(SQL);//باخد جملة 
                ps.setString(1, hashP);//بلقله المقارنة من الاتربيوت حتكون لكملة المرور المشفرة
                ps.setString(2, email);//وهان انا بقارن الايميل
                ResultSet rs = ps.executeQuery();//وعشان استغلام مش تحديث ولا حذف ولا افافة حطيتها
                if (rs.next()) {
                    // ذا تمام بدخل على الداش بورد بدون اي مشكلة
                   s.addDach("Dashboard.fxml", event, "Dashboard");
                    ps.close();
                } else {
                    x.Erro_Massege("Login !", "Invalid Login in password or email");


                }

            } catch (SQLException ex) {
                x.Erro_Massege("", "UN Excpted Error !! ");

            }

        }
    }

    @FXML
    private void handleGoToSignUp(ActionEvent event) {
         // بودييني على صفحة تسجيل 
        s.addDach("SignUp.fxml", event, "Sign Up");

    }

}
