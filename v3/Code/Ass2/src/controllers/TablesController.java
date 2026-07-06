/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import activeone.Connection_DB;
import activeone.DachBord;
import activeone.Tables;
import com.sun.jdi.connect.spi.Connection;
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
import java.sql.*;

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

    private Connection_DB con;
    @FXML
    private Button textFiledEdit;
    @FXML
    private Button textFiledRemove;
    private DachBord x;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
          x = new DachBord(); // عشان ما ترجع نلل
        IDColunm.setCellValueFactory(new PropertyValueFactory("id")); // ربط عمود الاي دي  بالاتربيوت الاي دي
        TableNumberColunm.setCellValueFactory(new PropertyValueFactory("NoOfTable")); // ربطت عدد الطاولات
        capacitColunm.setCellValueFactory(new PropertyValueFactory("capacity")); //سعة الطاولات ربطتها برضه
        comcboxsort.getItems().addAll("ACS", "DCS"); //ضفت خيارات الترتيب
      
        this.TableView.setItems(tablesData); // ربط الجدول بقائمة الطاولات

        String SQL = "SELECT * FROM tables_res "; // حطيت امر الي بستدعي كامل الاتربيوت في التيبل
        con = new Connection_DB();
        java.sql.Connection co = con.Conf_conn();//عرفت الاتصال
        tablesData.clear();//تنضيف كل شي قبل اي عملية تحدث اله لاحقا
        try {
            Statement s = co.createStatement();
            ResultSet rs = s.executeQuery(SQL);//لانو الامر بتعلق بالاستلعام انا استخدمتها
            while (rs.next()) {//خزنت القيم كلها ثم ضفتها بالكونستكتور
                int id = rs.getInt("id");
                int NoTable = rs.getInt("table_number");
                int Capcitey = rs.getInt("capacity");

                Tables t = new Tables(id, NoTable, Capcitey);
                tablesData.addAll(t);

            }
        } catch (SQLException s) {
            con.Erro_Massege("Error", "Invalid Connection in The DataBase");

        }

        this.TableView.getSelectionModel().selectedItemProperty().addListener((oldV, CurrentV, newV) -> {
             if (newV != null) {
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

        if (!b) { // إذا  ID مش مكرر

            String SQL = "INSERT INTO tables_res (table_number, capacity) VALUES ( ? ,?)";
            con = new Connection_DB();
            java.sql.Connection co = con.Conf_conn();//عرفت الاتصال
            try {
                PreparedStatement ps = co.prepareStatement(SQL);//عبيت علامات الاسنفاهم كل واحد على حسب الانديكس الخاص فيه
                ps.setInt(1, noOFTable);
                ps.setInt(2, Capcity);

                ps.execute();//عشان يحفظ التغيرات الي صارت
                PreparedStatement reset = co.prepareStatement("ALTER TABLE tables_res AUTO_INCREMENT = 1");
                reset.executeUpdate(); // عشان يرجع ويبلش من  واحد مش من الرقم الي محذوف
                reset.close();
            ResultSet rs = co.createStatement().executeQuery("SELECT * FROM tables_res");//بجيب كل الاتربيوت
            tablesData.clear(); //عشان يقوم بعملة الابديت
            while (rs.next()) {
                tablesData.add(new Tables(rs.getInt("id"), rs.getInt("table_number"), rs.getInt("capacity")));//نفس الفكرة بضيف الشغلات الجديدة في المخزن
            }
                

            } catch (SQLException ex) {
                con.Erro_Massege("Error !! ", "Ivalid Connected in DB");
            }

            this.IDColunmTable.clear();
            this.capacityField.clear();
            this.tableNumberField.clear();
            // بعد ما احفظهم بسمح كامل حقول الانبت عشان اخلي المستخدم يكتب عليهم كمان مرة
            this.comcboxsort.getSelectionModel().clearSelection(); // إلغاء تحديد الكومبوبوكس 

        } else { // اذا الاي دي مكرر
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
        String SQL = "UPDATE tables_res SET table_number = ? , capacity = ? WHERE id = ?";//جددت العناصر الي رح نعوضها 
        con = new Connection_DB();
        java.sql.Connection co = con.Conf_conn();//فعلت الاتصال
        try {
            PreparedStatement ps = co.prepareStatement(SQL);//حدد امر الداتا بيز ثم خزنت الانبت وحدد مكان كل وحدة حسب الانديكس الخاص فيها
            ps.setInt(1, Integer.parseInt(this.tableNumberField.getText()));
            ps.setInt(2, Integer.parseInt(this.capacityField.getText()));
            ps.setInt(3, Integer.parseInt(this.IDColunmTable.getText()));
            ps.executeUpdate();
            ps.close();
             reloadTables();
        } catch (SQLException ex) {
            con.Erro_Massege("Error", "Invalid Connection in The DataBase");
            System.out.println(ex.getMessage());//عشان اذا في مشكلة يطبعلي اياها
        }

    }

    @FXML
    private void HandelTextFiledRemve(ActionEvent event) {
        String SQL = "DELETE FROM tables_res WHERE id = ?";//نفس الخطوات السابقة حددت العناصر الاي دي
        con = new Connection_DB();//فعهلت الاتصال
        java.sql.Connection co = con.Conf_conn();
        try {
            PreparedStatement ps = co.prepareStatement(SQL);//عوضت العناصر
            ps.setInt(1, Integer.parseInt(this.IDColunmTable.getText()));
            ps.executeUpdate();
            ps.close();
            PreparedStatement reset = co.prepareStatement("ALTER TABLE tables_res AUTO_INCREMENT = 1");//عشان يرجع لواحد ما يكمل الاي دي الي انحذف
            reset.executeUpdate();
            reset.close();

            reloadTables();
             this.IDColunmTable.clear();
            this.capacityField.clear();
            this.tableNumberField.clear();
            // بعد ما احفظهم بسمح كامل حقول الانبت عشان اخلي المستخدم يكتب عليهم كمان مرة
            this.comcboxsort.getSelectionModel().clearSelection(); // إلغاء تحديد الكومبوبوكس 
        } catch (SQLException ex) {
            con.Erro_Massege("Error", "Invalid Connection in The DataBase");
            System.out.println(ex.getMessage());
        }
    }
    private void reloadTables() { // نفس الفكرة اعملت ميثود لتحديث المخزن والجدول عشان امنع التكارا ويكون اقصر الكود وارتب
    try {
        con = new Connection_DB();
        java.sql.Connection co = con.Conf_conn();
        tablesData.clear();
        ResultSet rs = co.createStatement().executeQuery("SELECT * FROM tables_res");
        while (rs.next()) {
            tablesData.add(new Tables(rs.getInt("id"), rs.getInt("table_number"), rs.getInt("capacity")));
        }
        this.TableView.setItems(tablesData);
    } catch (SQLException ex) {
        con.Erro_Massege("Error", "Invalid Connection in The DataBase");
    }
}


}
