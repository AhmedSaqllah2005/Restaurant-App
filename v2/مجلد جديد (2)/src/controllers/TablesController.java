/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import activeone.Tables;
import activeone.UserFileHandler;
import java.io.IOException;
import java.net.URL;
import java.util.Comparator;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author HP
 */
public class TablesController implements Initializable {

    @FXML
    private TextField tableNumberField; // حقل نص لإدخال رقم الطاولة
    @FXML
    private TextField capacityField; // حقل نص لإدخال سعة الطاولة
    @FXML
    private TextField IDColunmTable; //  الاي دي حقل نص لإدخا تبع الطاولة
    @FXML
    private TableColumn<Tables, String> IDColunm;  // هدول اعمدة التيبل فيوا 
    @FXML
    private TableColumn<Tables, Integer> TableNumberColunm;
    @FXML
    private TableColumn<Tables, Integer> capacitColunm; 
    @FXML
    private TableView<Tables> TableView; 
    @FXML
    private Button ButtounReset; // زر الريسيت
    @FXML
    private Button Back; // زر الرجوع
    public static ObservableList<Tables> tablesData = FXCollections.observableArrayList(); // كامل المعومات تبعت الطاولات الي جبتهم منتو ستنرق
                                                                                    //To String

    @FXML
    private ComboBox<String> comcboxsort; 
    @FXML
    private Button ButtounSearch; 
    @FXML
    private TextField textFiledSearchNum; 

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        IDColunm.setCellValueFactory(new PropertyValueFactory("id")); // ربط عمود الاي دي  بالاتربيوت الاي دي
        TableNumberColunm.setCellValueFactory(new PropertyValueFactory("NoOfTable")); // ربطت عدد الطاولات
        capacitColunm.setCellValueFactory(new PropertyValueFactory("capacity")); //سعة الطاولات ربطتها برضه
        comcboxsort.getItems().addAll("ACS" , "DCS"); //ضفت خيارات الترتيب
        
        this.TableView.setItems(tablesData); // ربط الجدول بقائمة الطاولات
        try {
             tablesData.clear(); // مسح القائمة قبل التحميل عشان ما يتكرر
            tablesData.addAll(UserFileHandler.loadTables()); // تحميل الطاولات من الملف وإضافتها للقائمة
        } catch (IOException ex) {
            Logger.getLogger(TablesController.class.getName()).log(Level.SEVERE, null, ex); // طباعة الخطأ لو صار مشكلة بالتحميل
        }

        
        
    }    

    @FXML
    private void handleSaveTable(ActionEvent event) throws IOException {
            String  id = IDColunmTable.getText(); // أخذ الـ ID المدخل من الحقل
            
            boolean b = tablesData.stream().anyMatch(ind -> ind.getId().equalsIgnoreCase(id));// عشان اعرف اذا موجود ولا لأ واذا موجود بقرا الانبت وبضيفه
                                                                                    // observablelist
            
            
            if (! b){ // إذا الـ ID مش مكرر
        
        Tables t = new Tables(); // إنشاء كائن طاولة جديد
            t.setId(id); // تحديد الايدي
        
        t.setNoOfTable(Integer.parseInt(this.tableNumberField.getText())); // تحديد رقم الطاولة
        t.setCapacity(Integer.parseInt(this.capacityField.getText())); // تحديد سعة الطاولة
        tablesData.add(t); // إضافة الطاولة للقائمة
        UserFileHandler.saveTable(t); // حفظ الطاولة في الملف

        this.IDColunmTable.clear(); 
        this.capacityField.clear(); 
        this.tableNumberField.clear(); 
        // بعد ما احفظهم بسمح كامل حقول الانبت عشان اخلي المستخدم يكتب عليهم كمان مرة
        this.comcboxsort.getSelectionModel().clearSelection(); // إلغاء تحديد الكومبوبوكس 
      
        }else{ // اذا الاي دي مكرر
              Alert f  = new Alert(Alert.AlertType.ERROR);
            f.setTitle("Un Expted Error !! ");
            f.setContentText("The Iteams is Duiplacted "); // إظهار رسالة خطأ إن العنصر مكرر
            f.show();
        }
        
        
        
        
        
    }

    @FXML
    private void HandelReset(ActionEvent event) {
        
        
        this.TableView.setItems(tablesData);// بعرض البينات الاصلية فقط
        
        
        
        
    }

    @FXML
    private void handelBackTable(ActionEvent event) throws IOException {
                  Pane e =FXMLLoader.load(getClass().getResource("/activeone/Dashboard.fxml")); // تحميل صفحة الداشبورد
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow(); // أخذ  Stage الحالي
                stage.setTitle("Dashboard"); // تغيير عنوان النافذة
                Scene sc = new Scene(e); // إنشاء scene جديدة
                stage.setScene(sc); // تعيين  scene الجديدة
                stage.show(); // عرض النافذة
    }


    @FXML
    private void HandelTextFieldSearch(ActionEvent event) {
        Alert f; 
        if(this.textFiledSearchNum.getText().isEmpty()){ // التحقق إذا حقل البحث فاضي
             f  = new Alert(Alert.AlertType.ERROR);
            f.setTitle("Un Expted Error !! ");
            f.setContentText("Please Enter The Number of the table "); // إظهار رسالة خطأ إن الحقل فاضي
            f.show();
        }
        try{
       int noOfTable = Integer.parseInt(this.textFiledSearchNum.getText()); // تحويل النص المدخل لرقم
       
      
    boolean isFound = tablesData.stream().anyMatch(t ->  t.getNoOfTable() == noOfTable ); // البحث إذا في طاولة بهاد الرقم بالـ Stream
        if(isFound){ // إذا لقى الطاولة
           List<Tables> x  = tablesData.stream().filter(t ->  t.getNoOfTable() == noOfTable).collect(Collectors.toList()); // فلترة الطاولات اللي رقمها يساوي المدخل
           
       this.TableView.setItems(FXCollections.observableArrayList(x)); // عرض النتائج في الجدول

           
        }else{ // إذا ما لقى الطاولة
             f  = new Alert(Alert.AlertType.ERROR);
            f.setTitle("Un Expted Error !! ");
            f.setContentText("The Iteams Not Found Sorry !! "); // إظهار رسالة خطأ إن الطاولة مش موجودة
            f.show();
        }
        
          }catch(Exception s){
             f  = new Alert(Alert.AlertType.ERROR);
            f.setTitle("Un Expted Error !! ");
            f.setContentText("Please Enter The Number of Table "); // إظهار رسالة خطأ إ ن ادخل حرف من رقم
            f.show();
        }
       
        
    }

    @FXML
    private void sortedIteams(ActionEvent event) {
           List<Tables> list; // قائمة مؤقتة للطاولات المرتبة
        String valueSorted = this.comcboxsort.getValue(); // أخذ قيمة الترتيب المختارة
        
        if(valueSorted.isEmpty()){
            
             Alert a = new Alert(Alert.AlertType.ERROR);
              a.setContentText("Choose Sort Type");
                     a.show();
        }else if(valueSorted.equals("ACS")){ // إذا اختار ترتيب تصاعدي
             list = tablesData.stream()
                   .sorted( Comparator.comparing(Tables::getCapacity)) // ترتيب تصاعدي حسب السعة  Stream
                   .collect(Collectors.toList());
             
               this.TableView.setItems(FXCollections.observableArrayList(list)); // عرض القائمة المرتبة في الجدول
               

            
        }else if (valueSorted.equals("DCS")){ // إذا اختار ترتيب تنازلي
            
            list = tablesData.stream().sorted(Comparator.comparing(Tables::getCapacity).reversed()) // ترتيب تنازلي حسب السعة  Stream
                    .collect(Collectors.toList());
            
            this.TableView.setItems(FXCollections.observableArrayList(list)); // عرض القائمة المرتبة في الجدول
            
            
            
        }else{
                Alert a = new Alert(Alert.AlertType.ERROR);
              a.setContentText("UnExpted Error !! ");
                     a.show();
            
        }
        
    }

    
}