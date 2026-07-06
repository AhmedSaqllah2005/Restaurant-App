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
public class Connection_DB { // هان انا اعملت كلاس لحال بحيث انو استدعيها مرة واحد لكل كلاس بدل ما اكل كلاس اكتبها كاملة
    
    private  String url_DB = "jdbc:mysql://localhost:3306/restaurant?useSSL=false&serverTimezone=UTC";// هان حطيت الرابط في الطريقة الجديدة زي مقلنا الدكتور عبد الكريم
    private  String name  = "root";
    private  String pass =   ""; // عرفت هان العنوان والاسم تبع السيرفر وكلمة السر الي هي انا عندي فاضية
     private Connection conn;   
     private Alert x ; // عشان يطبع رسالة الخطأ الا رح ابعتها في حال وجود مشكلة في الاتصال
    
    
    
    public Connection Conf_conn (){
        try{ // تقعيل اول اشي بحدد الكلاس وبحط طريقة نوع البينات فانا هان استخدمت  
            //MYSQL
            Class.forName("com.mysql.cj.jdbc.Driver");
      conn  =   DriverManager.getConnection(url_DB , name , pass);//ومررت الاتصال بالبينات العنوان والاسم والمرور عشان تم عمليةا لاتصال
        }catch(Exception c ){
           x = new Alert(Alert.AlertType.ERROR);//هان بطبع رسائل الخطأ
           x.setTitle("Error");
           x.setContentText("Error in Connection ");
           x.showAndWait();
           conn = null;
        }
        return conn;
        
        
    }
    public void Erro_Massege(String title , String contentText){ // بدل ما اضل اعرف اليت اعملت وحدة جاهزة
        x = new Alert(Alert.AlertType.ERROR);
        x.setTitle(title);
        x.setContentText(contentText);
        x.showAndWait(); // هلقيت هادي يعني يشوف رسالة الخطأ ويوقف الكود مش يكمل زي الشو
    }
    
    
    
}
