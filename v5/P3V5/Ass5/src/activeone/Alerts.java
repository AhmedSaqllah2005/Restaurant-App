/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package activeone;

/**
 *
 * @author HP
 */
import java.sql.Connection;
import java.sql.DriverManager;
import javafx.scene.control.Alert;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;

public class Alerts { // هان انا اعملت كلاس لحال بحيث انو استدعيها مرة واحد لكل كلاس بدل ما اكل كلاس اكتبها كاملة
    private Alert x;
    public void Erro_Massege(String title , String contentText){ // بدل ما اضل اعرف اليت اعملت وحدة جاهزة
        x = new Alert(Alert.AlertType.ERROR);
        x.setTitle(title);
        x.setContentText(contentText);
        x.showAndWait(); // هلقيت هادي يعني يشوف رسالة الخطأ ويوقف الكود مش يكمل زي الشو
    }
    
    
 
    
    
}
