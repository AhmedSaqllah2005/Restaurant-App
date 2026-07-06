/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package activeone;

import controllers.DashboardController;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author HP
 */
public class DachBord {

    
    public  void addDach(String path , ActionEvent event,String tiltle ){ // هان اعملت اختصار حلو ضفت العنوان  والحدث و المسار
                                                                        // وهيك بخلي الكود اقصر واكثر مرونة
        Parent x;
        try {
            x = FXMLLoader.load(getClass().getResource("/activeone/" + path));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(x));
            stage.setTitle(tiltle);
            stage.show();
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }
    
}
