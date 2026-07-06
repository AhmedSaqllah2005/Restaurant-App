/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package activeone;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

/**
 *
 * @author HP
 */
public class ActiveOne extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)  {
        
        launch(args);
        
        
        
    }

    @Override
    public void start(Stage stage) throws Exception {
        
        Map<String , Parent> m = new HashMap<>();
        
        Parent login = FXMLLoader.load(getClass().getResource("/activeone/Login.fxml"));
        Parent SingUp = FXMLLoader.load(getClass().getResource("/activeone/SignUp.fxml"));
        
        m.put("login", login);
        m.put("SingUp", SingUp);

        
        
        Scene sc  = new Scene(m.get("SingUp"));
        stage.setScene(sc);
        stage.setTitle("Sing up");
        stage.show();
    }
    
}
