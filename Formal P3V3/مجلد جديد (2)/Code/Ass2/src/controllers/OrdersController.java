package controllers;

import activeone.Connection_DB;
import activeone.DachBord;
import activeone.MenuItem;
import activeone.Order;
import activeone.Tables;
import com.sun.jdi.connect.spi.Connection;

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
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.scene.control.SelectionMode;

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
    private Connection_DB con = new Connection_DB();
    private Connection co;
    @FXML
    private Button EditOrder;
    @FXML
    private Button DeleteORder;
    private DachBord x;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // هلقيت بنربط كل عمود  
        //property
        x = new DachBord();
        this.colOrderId.setCellValueFactory(new PropertyValueFactory("id"));
        this.colOrderTable.setCellValueFactory(new PropertyValueFactory("tableId"));

        this.colOrderItem.setCellValueFactory(new PropertyValueFactory("itemName"));

        this.colOrderQty.setCellValueFactory(new PropertyValueFactory("quantity"));
        this.colStatus.setCellValueFactory(new PropertyValueFactory("status"));
        this.celTotlaPrice.setCellValueFactory(new PropertyValueFactory("totalPrice"));

        this.itemSelectCombo1.setItems(MenuController.menuData);
        this.tableSelectCombo.setItems(TablesController.tablesData);

        // هلقيت بنجيب الطاولات والمنيو من ال 
        //static 
        // وطبعا بطوله من اسم الكلاس 
        ObservableList<Tables> tData = TablesController.tablesData;
        ObservableList<activeone.MenuItem> mData = MenuController.menuData;

        if (tData == null || tData.isEmpty()) {

        }
        // لو المنيو فاضي بنحمله مباشرة من الملف عشان ما يطلع  
        //ComboBox فاضي
        if (mData == null || mData.isEmpty()) {
        }

        // بنمسح القائمة قبل ما نحمل عشان نتجنب التكرار
        storData.clear();

        storData.clear();
        storData.addAll();
        // بنربط القائمة بالجدول عشان تظهر البيانات
        this.ordersTable.setItems(storData);
        // بنحط عناصر المنيو في  
        //ComboBox
        this.itemSelectCombo1.setItems(mData);
        // بنحط الطاولات في  
        //ComboBox
        this.tableSelectCombo.setItems(tData);

        this.ordersTable.getSelectionModel().selectedItemProperty().addListener((oldV, curv, newV) -> {//عرفت السيلكشين ايش ميختار ببين في الانبت
            if (newV != null) {

                this.OrderIDTextFiled.setText(newV.getId() + "");
                this.quantityField1.setText(newV.getQuantity() + "");
                this.statusCombo.setValue(newV.getStatus());
            }
        });
        this.OrderIDTextFiled.setEditable(false);

        // بنضيف خيارات الحالة  
        statusCombo.getItems().addAll("Pending", "Preparing", "Served");

        // بنضيف خيارات الترتيب والفلترة  
        ComboBoxSorted.getItems().addAll(
                "Quantity ASC", "Quantity DESC", "Pending", "Preparing", "Served"
        );

        reload_Store(); // هان اختصرت اشي كبير في قصة تحديث المخزن 

    }

    @FXML
    private void handleAddOrder(ActionEvent event) { // خزنت المدخلات كاملة
        Tables tableId = tableSelectCombo.getValue();
        MenuItem selectedItem = itemSelectCombo1.getValue();
        int qty = Integer.parseInt(quantityField1.getText());
        String status = statusCombo.getValue();

        try {
            java.sql.Connection co = con.Conf_conn(); // فعلت الاتصال ثم حطيت امر الاضافة
            String SQL = "INSERT INTO orders ( table_id, item_id, quantity, status) VALUES ( ?, ?, ?, ?)";//نفس الي حكيته بضيف القيم عن طريق الانديكس
            PreparedStatement ps = co.prepareStatement(SQL);
            ps.setInt(1, tableId.getId());
            ps.setInt(2, selectedItem.getId());
            ps.setInt(3, qty);
            ps.setString(4, status);
            ps.executeUpdate();//يحفظ التغيرات
            ps.close();
            reload_Store();
        } catch (SQLException e) {
            con.Erro_Massege("Error", "Failed to save order");
        }

        quantityField1.clear();//ثم بنظف كل اشي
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
        x.addDach("Dashboard.fxml", event, "Register");
    }

    @FXML
    private void ComboBoxSorted(ActionEvent event) {

        List<Order> list;
        // بنجيب القيمة المختارة من الكومبو
        String value = this.ComboBoxSorted.getValue();
        // لو ما اختار اشي بنعرضله خطأ
        if (value.isEmpty()) {

            con.Erro_Massege("Error", "Choose the state");
            // لو اختار ترتيب تصاعدي بالكمية
        } else if (value.equalsIgnoreCase("Quantity ASC")) {
            list = storData.stream()
                    .sorted(Comparator.comparing(Order::getQuantity)).collect(Collectors.toList());
            this.ordersTable.setItems(FXCollections.observableArrayList(list));
            // لو اختار ترتيب تنازلي بالكمية
        } else if (value.equalsIgnoreCase("Quantity DESC")) {
            list = storData.stream()
                    .sorted(Comparator.comparing(Order::getQuantity).reversed()).collect(Collectors.toList());
            this.ordersTable.setItems(FXCollections.observableArrayList(list));
            // لو اختار فلترة بالحالة (Pending, Preparing, Served)
        } else {
            list = this.storData.stream().filter(i -> i.getStatus().equalsIgnoreCase(value)).collect(Collectors.toList());
            this.ordersTable.setItems(FXCollections.observableArrayList(list));
        }
    }

    @FXML
    private void ButtounSearcg(ActionEvent event) {
        // بنجيب النص اللي كتبه المستخدم بحقل البحث
        String search = this.textFiledSearch.getText();
        // لو الحقل فاضي بنعرضله خطأ
        if (search.isEmpty()) {
            con.Erro_Massege("Eroor", "input is Emptey !!");
            // لو في نص بنكمل بالبحث
        } else if (!search.isEmpty()) {
            // بنحول النص لرقم عشان نقارنه برقم الطاولة
            int s = Integer.parseInt(search);
            try {
                // هلقيت بنفلتر الطلبات اللي رقم طاولتها يساوي اللي كتبه المستخدم
                List<Order> list = this.storData.stream().filter(i -> i.getTableId() == s)
                        .collect(Collectors.toList());
                // بنعرض النتائج بالجدول
                this.ordersTable.setItems(FXCollections.observableArrayList(list));

            } catch (Exception c) {
                // لو صار خطأ بالتحويل لرقم بنعرض خطأW
                con.Erro_Massege("Error", "Enter The Number !!");
            }
        } else {
            // هاد ما راح يتنفذ عملياً بس حطيناه للاحتياط
            con.Erro_Massege("Error", "The Iteam Not Found");
        }
    }

    @FXML
    private void handleEditOrder(ActionEvent event) {
        try {
            java.sql.Connection co = con.Conf_conn(); // هاد فعلت الاتصال عشان اقدر استخدم الاوامر الخاصة بقاعدة لبنات
            PreparedStatement ps = co.prepareStatement("UPDATE orders SET status = ?, quantity = ? WHERE id = ?");
            ps.setString(1, statusCombo.getValue());//عرفت القيم حسب الانديكس
            ps.setInt(2, Integer.parseInt(this.quantityField1.getText()));
            ps.setInt(3, Integer.parseInt(OrderIDTextFiled.getText()));
            ps.executeUpdate();//طبعا لازم اعمل تحديث في اي عملية نفس الي سويته قبل اضافة حذف تعديل
            ps.close();
            reload_Store();
        } catch (SQLException e) {
            con.Erro_Massege("Error", "Failed to update order");
        }

    }

    @FXML
    private void HandelDeleteOrder(ActionEvent event) {
        Order selected = ordersTable.getSelectionModel().getSelectedItem(); // عشان اخزن شو الاختار لانو لو مش مخنار اشي يطبع ايرور
        if (selected == null) {
            con.Erro_Massege("Error", "Select an order first");
        }
        try {
            java.sql.Connection co = con.Conf_conn(); // اذا تم الاختاير بفعل الاتصال
            PreparedStatement ps = co.prepareStatement("DELETE FROM orders WHERE id = ?"); // هان بتكون المقارنة على الاي دي فقط 
            ps.setInt(1, selected.getId());//بحدد الاي دي المقارنة
            ps.executeUpdate();//بحدث
            ps.close();
            reload_Store();
        } catch (SQLException e) {
            con.Erro_Massege("Error", "Failed to delete order");
        }

    }

    private void reload_Store() { // اعملت ميثود تحديث المخزن بحيب الكود يكون مرن اكتر واقصر واي تعديل بعدل على هاي فقط
        try {
            java.sql.Connection co = con.Conf_conn(); // فعتل الاتصال
            String SQL = "SELECT orders.id, tables_res.table_number, menuitems.name, "
                    + "orders.quantity, orders.status, tables_res.id as tid, menuitems.id as mid, "
                    + "menuitems.price, menuitems.category "
                    + "FROM orders "
                    + "JOIN tables_res ON orders.table_id = tables_res.id "
                    + "JOIN menuitems ON orders.item_id = menuitems.id"; // بجيب كل اعممدة الجدول
            storData.clear();
            ResultSet rs = co.createStatement().executeQuery(SQL);//عشان استعلام استخدمت الكويري
            while (rs.next()) {
                MenuItem m = new MenuItem(rs.getInt("mid"), rs.getString("name"), rs.getDouble("price"), rs.getString("category"));
                Tables t = new Tables(rs.getInt("tid"), rs.getInt("table_number"), 0);
                storData.add(new Order(rs.getInt("id"), t, m.getId(), rs.getString("status"), rs.getInt("quantity"), m));
                //هان خزنت بالكونستكتر ثم ضفتهم باكونتسرمتور الاساسية الي هي الارد
            }
            this.ordersTable.setItems(storData);//ثم بضيف التغيرات الي في المخزن على الجدول 
        } catch (SQLException e) {
            con.Erro_Massege("Error", "Failed to reload orders");
        }
    }

}
