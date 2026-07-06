/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import activeone.Alerts;
import activeone.DachBord;
import activeone.Tables;
import java.io.IOException;
import java.net.URL;
import java.util.Comparator;
import java.util.List;
import java.util.ResourceBundle;
import java.util.stream.Collectors;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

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

    private Alerts con;
    @FXML
    private Button textFiledEdit;
    @FXML
    private Button textFiledRemove;
    private DachBord x;
    private EntityManagerFactory ef ; 
    private EntityManager em ; 

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        ef = Persistence.createEntityManagerFactory("Ass2PU");
        em = ef.createEntityManager();
          x = new DachBord(); // عشان ما ترجع نلل
        IDColunm.setCellValueFactory(new PropertyValueFactory("id")); // ربط عمود الاي دي  بالاتربيوت الاي دي
        TableNumberColunm.setCellValueFactory(new PropertyValueFactory("NoOfTable")); // ربطت عدد الطاولات
        capacitColunm.setCellValueFactory(new PropertyValueFactory("capacity")); //سعة الطاولات ربطتها برضه
        comcboxsort.getItems().addAll("ACS", "DCS"); //ضفت خيارات الترتيب
      
        this.TableView.setItems(tablesData); // ربط الجدول بقائمة الطاولات

        con = new Alerts();
        
        tablesData.clear();
     List<Tables>  l =   em.createNamedQuery("Tables.AllIteams").getResultList();//جبت كل العناصر وضفتها في المخزن
     tablesData.addAll(l);

        this.TableView.getSelectionModel().selectedItemProperty().addListener((oldV, CurrentV, newV) -> {
             if (newV != null) { // Listener عشان اي اشي احددده يتخزن في الانبت
            this.IDColunmTable.setText(newV.getId() + "");
            this.tableNumberField.setText(newV.getNoOfTable() + "");
            this.capacityField.setText(newV.getCapacity() + "");
             }
        });
        
        this.IDColunmTable.setEditable(false);//عشان امنع الكتابة على الانبت
    }

    @FXML
    private void handleSaveTable(ActionEvent event) throws IOException {
        int noOFTable = Integer.parseInt(this.tableNumberField.getText());
        int Capcity = Integer.parseInt(this.capacityField.getText());
        boolean b = tablesData.stream().anyMatch(ind -> ind.getNoOfTable() == noOFTable);// عشان اعرف اذا موجود ولا لأ واذا موجود بقرا الانبت وبضيفه

          if (!b) { 
        try{
      // إذا     مش مكرر عدد الطاولات
            Tables t =  new Tables(noOFTable , Capcity );
                em.getTransaction().begin();
                em.persist(t);
                em.getTransaction().commit();
                 Reload_Store();
    

        }catch (Exception e) {
        con.Erro_Massege("Error", "Inable Save File");
        }
        
        
            this.IDColunmTable.clear();
            this.capacityField.clear();
            this.tableNumberField.clear();
            // بعد ما احفظهم بسمح كامل حقول الانبت عشان اخلي المستخدم يكتب عليهم كمان مرة
            this.comcboxsort.getSelectionModel().clearSelection(); // إلغاء تحديد الكومبوبوكس 
        }else { // اذا الاي دي مكرر
            con.Erro_Massege("Eroor", "Invalid Connected Error");
        }

    }

    @FXML
    private void HandelReset(ActionEvent event) {

        this.TableView.setItems(tablesData);// بعرض البينات الاصلية فقط

    }

    @FXML
    private void handelBackTable(ActionEvent event) throws IOException { //بوديني على الداش بورد
        x.addDach("Dashboard.fxml", event, "Dashboard");
    }

    @FXML
    private void HandelTextFieldSearch(ActionEvent event) {
        if (this.textFiledSearchNum.getText().isEmpty()) { // التحقق إذا حقل البحث فاضي
            con.Erro_Massege("Un Expted Error !!", "Please Enter The Number of the table");
        }
        try {
            int noOfTable = Integer.parseInt(this.textFiledSearchNum.getText()); // تحويل النص المدخل لرقم

            boolean isFound = tablesData.stream().anyMatch(t -> t.getNoOfTable() == noOfTable); // البحث إذا في طاولة بهاد الرقم بالـ Stream
            if (isFound) { // إذا لقى الطاولة
                List<Tables> x = tablesData.stream().filter(t -> t.getNoOfTable() == noOfTable).collect(Collectors.toList()); // فلترة الطاولات اللي رقمها يساوي المدخل

                this.TableView.setItems(FXCollections.observableArrayList(x)); // عرض النتائج في الجدول

            } else { // إذا ما لقى الطاولة      
               con.Erro_Massege("Un Expted Error !!", "The Iteams Not Found Sorry !!");     
            }

        } catch (Exception s) {//اذا دخل حرف مش رقم
          con.Erro_Massege("Un Expted Error !!", "Please Enter The Number of Table");

        }

    }

    @FXML
    private void sortedIteams(ActionEvent event) {
        List<Tables> list; // قائمة مؤقتة للطاولات المرتبة
        String valueSorted = this.comcboxsort.getValue(); // أخذ قيمة الترتيب المختارة

        if (valueSorted.isEmpty()) {

            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Choose Sort Type");
            a.show();
        } else if (valueSorted.equals("ACS")) { // إذا اختار ترتيب تصاعدي
            list = tablesData.stream()
                    .sorted(Comparator.comparing(Tables::getCapacity)) // ترتيب تصاعدي حسب السعة  Stream
                    .collect(Collectors.toList());

            this.TableView.setItems(FXCollections.observableArrayList(list)); // عرض القائمة المرتبة في الجدول

        } else if (valueSorted.equals("DCS")) { // إذا اختار ترتيب تنازلي

            list = tablesData.stream().sorted(Comparator.comparing(Tables::getCapacity).reversed()) // ترتيب تنازلي حسب السعة  Stream
                    .collect(Collectors.toList());

            this.TableView.setItems(FXCollections.observableArrayList(list)); // عرض القائمة المرتبة في الجدول

        } else {
          con.Erro_Massege("Eroor", "UNExpted Error");

        }

    }

    @FXML
    private void HandelTextFieldEdit(ActionEvent event) {
        
        int noOFTable = Integer.parseInt(this.tableNumberField.getText()); // خزنت التكست
        int Capcity = Integer.parseInt(this.capacityField.getText());
        int ID = Integer.parseInt(this.IDColunmTable.getText());
        con = new Alerts();
        try {
            em.getTransaction().begin();
            em.createNamedQuery("Tables.update")
                    .setParameter("noOfTable", noOFTable)
                    .setParameter("capacity", Capcity)
                    .setParameter("id", ID)
                    .executeUpdate();
            em.getTransaction().commit();
                          Reload_Store();

               

        } catch (Exception ex) {
            con.Erro_Massege("Error", "Invalid Connection in The DataBase");
            System.out.println(ex.getMessage());//عشان اذا في مشكلة يطبعلي اياها
        }

    }

    @FXML
    private void HandelTextFiledRemve(ActionEvent event) {
        con = new Alerts();//رسالة الخطأ
        int id  = Integer.parseInt(this.IDColunmTable.getText()); // عشان احطه في المقارنة
            EntityManager em2 = ef.createEntityManager();
        try {
             em2 .getTransaction().begin();
             em2.createNamedQuery("Tables.remove")//اسم الكيوير
                     .setParameter("id",  id) //المقارنة تبعت الكويري
                     .executeUpdate();//يحفظ المتغيرات
             em2.getTransaction().commit();
             Reload_Store();
             

         em2.getTransaction().begin(); // عشان يضفر الاي دي ويؤرجع للواحد مش يكمل 
        em2.createNativeQuery("ALTER TABLE tables_res AUTO_INCREMENT = 1")
           .executeUpdate();
        em2.getTransaction().commit();
            
             this.IDColunmTable.clear();
            this.capacityField.clear();
            this.tableNumberField.clear();
            // بعد ما احفظهم بسمح كامل حقول الانبت عشان اخلي المستخدم يكتب عليهم كمان مرة
            this.comcboxsort.getSelectionModel().clearSelection(); // إلغاء تحديد الكومبوبوكس 
        } catch (Exception ex) {
            con.Erro_Massege("Error", "Invalid Connection in The DataBase");
            System.out.println(ex.getMessage());
        }
    }

    
    
    public void Reload_Store(){ // عشان احدث البينات
        tablesData.clear();
            EntityManager em2 = ef.createEntityManager(); 
    tablesData.addAll(em2.createNamedQuery("Tables.AllIteams")
                         .getResultList());
        em2.close();

    }


}
