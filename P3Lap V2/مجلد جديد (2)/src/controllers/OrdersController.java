package controllers;

import activeone.MenuItem;
import activeone.Order;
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
import java.util.stream.Stream;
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
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class OrdersController implements Initializable {

    @FXML
    private ComboBox<Tables> tableSelectCombo; 
    @FXML
    private ComboBox<String> statusCombo; 
    @FXML
    private ComboBox<MenuItem> itemSelectCombo1;
    // حقل إدخال الكمية
    @FXML
    private TextField quantityField1;          

    // الجدول اللي بيعرض الطلبات
    @FXML
    private TableView<Order> ordersTable;     
    
    @FXML
    private TableColumn<Order, Integer> colOrderId;
    // عمود رقم الطاولة
    @FXML
    private TableColumn<Order, Integer> colOrderTable;
    // عمود اسم العنصر المطلوب
    @FXML
    private TableColumn<Order, String> colOrderItem;  
    // عمود الكمية
    @FXML
    private TableColumn<Order, Integer> colOrderQty;
    // عمود الحالة
    @FXML
    private TableColumn<Order, String> colStatus;
    // عمود السعر الكلي
    @FXML
    private TableColumn<Order, Double> celTotlaPrice;
    @FXML
    private TextField OrderIDTextFiled;
    // زر الريسيت
    @FXML
    private Button ResetButtoun;
    // زر الإضافة
    @FXML
    private Button AddButoun;
    // زر الرجوع
    @FXML
    private Button FinalBackBtn;
    // حقل البحث
    @FXML
    private TextField textFiledSearch;
    // الـ ComboBox اللي بنختار منه طريقة الترتيب أو الفلترة
    @FXML
    private ComboBox<String> ComboBoxSorted;
    // زر البحث
    @FXML
    private Button HandelButtounSearch;
    
    // القائمة اللي بتحمل الطلبات وبتربطها بالجدول
    ObservableList<Order> storData = FXCollections.observableArrayList();
    //    عشان نعرض رسائل الخطأ
    Alert x ;


    @Override
    public void initialize(URL url, ResourceBundle rb) {

        // هلقيت بنربط كل عمود  
        //property
        this.colOrderId.setCellValueFactory(new PropertyValueFactory("id"));
        this.colOrderTable.setCellValueFactory(new PropertyValueFactory("tableId"));
        
        this.colOrderItem.setCellValueFactory(new PropertyValueFactory("itemName")); 
        
        this.colOrderQty.setCellValueFactory(new PropertyValueFactory("quantity"));
        this.colStatus.setCellValueFactory(new PropertyValueFactory("status"));  
        this.celTotlaPrice.setCellValueFactory(new PropertyValueFactory("totalPrice"));
        
 
    
        try {
            // هلقيت بنجيب الطاولات والمنيو من ال 
            //static 
            // وطبعا بطوله من اسم الكلاس 
            ObservableList<Tables> tData = TablesController.tablesData;
            ObservableList<activeone.MenuItem> mData = MenuController.menuData;

            if (tData == null || tData.isEmpty()) {
                tData = FXCollections.observableArrayList(UserFileHandler.loadTables());
            }
            // لو المنيو فاضي بنحمله مباشرة من الملف عشان ما يطلع  
            //ComboBox فاضي
            if (mData == null || mData.isEmpty()) {
                mData = FXCollections.observableArrayList(UserFileHandler.loadMenuItems());
            }

            // بنمسح القائمة قبل ما نحمل عشان نتجنب التكرار
            storData.clear();
            // هلقيت بنحمل الطلبات من الملف بناءً على الطاولات والمنيو اللي جهزناهم
            List<Order> loaded = UserFileHandler.loadOrders(tData, mData);
        
            // بنمسح مرة ثانية للتأكد ثم بنضيف الطلبات المحملة
            storData.clear();
            storData.addAll(loaded);
            // بنربط القائمة بالجدول عشان تظهر البيانات
            this.ordersTable.setItems(storData);
            // بنحط عناصر المنيو في  
            //ComboBox
            this.itemSelectCombo1.setItems(mData);
            // بنحط الطاولات في  
            //ComboBox
            this.tableSelectCombo.setItems(tData);

        } catch (IOException e) {
            System.out.println("Error Loading Data: " + e.getMessage());
            e.printStackTrace(); 
        };  
   
   
        // بنضيف خيارات الحالة  
        statusCombo.getItems().addAll("Pending", "Preparing", "Served");
    
        // بنضيف خيارات الترتيب والفلترة  
        ComboBoxSorted.getItems().addAll(
            "Quantity ASC",   "Quantity DESC",  "Pending","Preparing","Served"
        );    
    }

    @FXML
    private void handleAddOrder(ActionEvent event) throws IOException {
            // بنجيب ال ID من الحقل
            int id = Integer.parseInt(OrderIDTextFiled.getText());
            // بنجيب الطاولة المختارة من ال 
            //ComboBox
            Tables tableId = tableSelectCombo.getValue();
            
            // بنجيب العنصر المختار من الكومبوا بوكس
            MenuItem selectedItem = itemSelectCombo1.getValue(); 
            
            // بنجيب الكمية من الحقل
            int qty = Integer.parseInt(quantityField1.getText());
            // بنجيب الحالة من الكومبوبوكس
            String status = statusCombo.getValue();

            // هلقيت بنبني الطلب الجديد من البيانات اللي جبناها
            Order newOrder = new Order(id, tableId, selectedItem.getId(), status, qty, selectedItem); 
            // بنضيف الطلب للقائمة عشان يظهر بالجدول فوراً
            this.storData.add(newOrder);
            // بنحفظ الطلب بالملف عشان ما يضيع لما نقفل البرنامج
            UserFileHandler.saveOrder(newOrder);

            // بنمسح الحقول بعد الإضافة عشان تكون جاهزة لطلب جديد
            quantityField1.clear();
            OrderIDTextFiled.clear();
    }

    @FXML
    private void handleRestOrder(ActionEvent event) {
        // بنمسح كل الطلبات من الجدول
        this.ordersTable.setItems(storData);
    }

    @FXML
    private void handleBack(ActionEvent event) throws IOException {
        // بنرجع لصفحة الداش بورد
        Pane e =FXMLLoader.load(getClass().getResource("/activeone/Dashboard.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene sc = new Scene(e);
        stage.setScene(sc);
        stage.setTitle("Register");
        stage.show();
    }

    @FXML
    private void ComboBoxSorted(ActionEvent event) {
        
        List<Order> list ;
        // بنجيب القيمة المختارة من الكومبو
        String value = this.ComboBoxSorted.getValue();
        // لو ما اختار اشي بنعرضله خطأ
        if( value.isEmpty()){
              x = new Alert(Alert.AlertType.ERROR);
              x.setTitle("Error");
              x.setContentText("Choose the state");
              x.show();  
        // لو اختار ترتيب تصاعدي بالكمية
        }else if (value.equalsIgnoreCase("Quantity ASC")){
            list = storData.stream()
                    .sorted(Comparator.comparing(Order::getQuantity)).collect(Collectors.toList());
              this.ordersTable.setItems(FXCollections.observableArrayList(list));
        // لو اختار ترتيب تنازلي بالكمية
        }else if (value.equalsIgnoreCase("Quantity DESC")){
            list = storData.stream()
                    .sorted(Comparator.comparing(Order::getQuantity).reversed()).collect(Collectors.toList());
              this.ordersTable.setItems(FXCollections.observableArrayList(list));
        // لو اختار فلترة بالحالة (Pending, Preparing, Served)
        }else{
          list = this.storData.stream().filter(i -> i.getStatus().equalsIgnoreCase(value)).collect(Collectors.toList());
         this.ordersTable.setItems(FXCollections.observableArrayList(list));
        }
    }

    @FXML
    private void ButtounSearcg(ActionEvent event) {
        // بنجيب النص اللي كتبه المستخدم بحقل البحث
        String search = this.textFiledSearch.getText();
        // لو الحقل فاضي بنعرضله خطأ
        if(search.isEmpty()){
            x = new Alert(Alert.AlertType.ERROR);
            x.setTitle("Error");
            x.setContentText("input is Emptey !! ");
            x.show();
        // لو في نص بنكمل بالبحث
        }else if (!search.isEmpty() ){
            // بنحول النص لرقم عشان نقارنه برقم الطاولة
            int s = Integer.parseInt(search);
            try {
                // هلقيت بنفلتر الطلبات اللي رقم طاولتها يساوي اللي كتبه المستخدم
                List<Order> list = this.storData.stream().filter(i -> i.getTableId() == s)
                        .collect(Collectors.toList());
                // بنعرض النتائج بالجدول
                this.ordersTable.setItems(FXCollections.observableArrayList(list));
          
            }catch(Exception c){
                // لو صار خطأ بالتحويل لرقم بنعرض خطأ
                x = new Alert(Alert.AlertType.ERROR);
                x.setTitle("Error");
                x.setContentText("Enter The Number !!  ");
                x.show();  
            }
        }else{
            // هاد ما راح يتنفذ عملياً بس حطيناه للاحتياط
            x = new Alert(Alert.AlertType.ERROR);
            x.setTitle("Error");
            x.setContentText("The Iteam Not Found  ");
            x.show();  
        }
    }
}