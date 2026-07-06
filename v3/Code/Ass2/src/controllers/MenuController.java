/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import activeone.Connection_DB;
import activeone.MenuItem;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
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
public class MenuController implements Initializable {

    @FXML
    private TextField itemNameField; // اسم الوجبة
    @FXML
    private TextField itemPriceField;//حقها
    @FXML
    private ComboBox<String> categoryComboBox; // النوع اكل ولا شرب
    @FXML
    private TableView<MenuItem> menuTable; // جدول الي بظهرلي العناصر هاي
    @FXML
    private TableColumn<MenuItem, Integer> colMenuId; // الاي دي
    @FXML
    private TableColumn<MenuItem, String> colItemName; // اسم الوجبة
    @FXML
    private TableColumn<MenuItem, String> colCategory; // النوع
    @FXML
    private TableColumn<MenuItem, Double> colPrice;//  السعر
    @FXML
    private Button ButtounSave;//زر الحفظ
    @FXML
    private TextField textFiledID;//ادخال الاي دي
    @FXML
    private Button ButtounReset;
    @FXML
    private Button ButtounBack;
    public static ObservableList<MenuItem> menuData = FXCollections.observableArrayList(); // اهم اشي عشانه اخزن اوبحكت المنيو
    // الي انا حددت عناصر من الاتربيوت في ميثود التو سترنق وتظهر عندي في الاوردر
    // وهي مهمتها التخزين والعرض بكون فقط من التيبل فيو واي عملية بتصير من فلترة لهاي من التيبل فيو هيك اتعملتها يا هندسة
    @FXML
    private TextField textFiledSearch;//ادخال البحث
    @FXML
    private Button buttounSearch;
    @FXML
    private ComboBox<String> ComboBoxPrice;
    @FXML
    private ComboBox<String> ComboxCategorey;

    private Connection_DB con;
    private Connection co;

    List<MenuItem> li;
    @FXML
    private Button ButtounEdit;
    @FXML
    private Button ButtoundDelete;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {

        //عرفت الاعمدة بالخلايا كل واحد على حسب الاوبحكت الخاص فيه
        colMenuId.setCellValueFactory(new PropertyValueFactory("id"));
        colItemName.setCellValueFactory(new PropertyValueFactory("name"));
        colCategory.setCellValueFactory(new PropertyValueFactory("category"));
        colPrice.setCellValueFactory(new PropertyValueFactory("price"));
        this.categoryComboBox.getItems().addAll("Food", "Drink");
        //ثم بضيف التيبل وبياخد المعلومات من الاوبز فليبل ليست عشان مهمة وحدة وهي العرض فقط
        this.menuTable.setItems(menuData);

        ComboBoxPrice.getItems().addAll("ASC", "DECS");
        ComboxCategorey.getItems().addAll("Food", "Drink");
        //حطيت ايش حيكون بداخل كل واحد من الكومبو بوكس

        con = new Connection_DB();
        co = con.Conf_conn();
        String SQL = "SELECT * FROM menuitems ";
        menuData.clear();//عشان امنع التكرار في الجدول
        try {
            Statement s = co.createStatement(); // هان استخدمت الطريقة التقليدية لأنو متغيرات ثايتة مفش فيها قصة اختراق
            ResultSet query = s.executeQuery(SQL);
            while (query.next()) {
                int id = query.getInt("id");
                String name = query.getString("name");
                String cat = query.getString("category");
                double pr = query.getDouble("price"); // خزنت نتائح الاستلعلام في متغيرات

                MenuItem mi = new MenuItem(id, name, pr, cat); // ضفناهم في الكونستركتور

                menuData.add(mi);//ضفت العناصر كلها في menuDate
                // عشان تظهر في الجدول
                this.textFiledID.setEditable(false);//امنع كتابة id عشان رح يجيب البرانمج تلقائي


            }

        } catch (Exception c) {
            con.Erro_Massege("Connection", "invalid connected");
        }

        this.menuTable.getSelectionModel().selectedItemProperty().addListener((Old, current, new_iteam) -> { // هان اي صف بختاره بجيب على الانبت مباشرة
            if (new_iteam != null) {

                this.textFiledID.setText(new_iteam.getId() + "");//حولتها لسترنق عشان تطبع في التيكت فيلد
                this.itemNameField.setText(new_iteam.getName());//وهيك انا خزنت باقي العناصر
                this.categoryComboBox.setValue(new_iteam.getCategory());
                this.itemPriceField.setText(new_iteam.getPrice() + "");
            }
        });
        this.textFiledID.setEditable(false);

    }

    @FXML
    private void handleSaveItem(ActionEvent event) throws IOException {

        String name = this.itemNameField.getText();
        String cobaBoxCate = this.categoryComboBox.getValue();
        double price = Double.parseDouble(this.itemPriceField.getText());

        boolean isDup = false;
        for (MenuItem item : menuData) {
            if (item.getName().equals(name)) {
                isDup = true;
            } // هان بدي امنع التكرار  اسماء الوجبات فخزنت بولين

        }

        if (isDup) { // اذا البولين مكرر طلع ببعت رسالة خطأ

            con.Erro_Massege("Error", "The Name is Duplicted");

        } else { // لأ بخزنه  فيه الاوبز فيبل ليست والفايل

            String SQL = "INSERT INTO menuitems (name, category, price) VALUES (?, ?, ?)";

            try {
                PreparedStatement ps = co.prepareStatement(SQL);
                ps.setString(1, name);
                ps.setString(2, cobaBoxCate);
                ps.setDouble(3, price);
                ps.executeUpdate();

                menuData.clear();
                ResultSet rs = co.createStatement().executeQuery("SELECT * FROM menuitems");
                while (rs.next()) {
                    menuData.add(new MenuItem( // هان انا ضفت الاي دي و اختصرت الكود انو اعمل كونستركتور واضيف في المخزن الخاص فيا
                            rs.getInt("id"),
                           rs.getString("name"),
                          rs.getDouble("price"),
                        rs.getString("category")
                    ));
}            } catch (SQLException e) {
                con.Erro_Massege("Error", "Could not save to Database!");
                System.out.println(e.getMessage());//لو في مشكلة يطبع الخطأ عشان نعرف وين المشكل
            }

            this.textFiledID.setText("");
            this.itemNameField.setText("");
            this.categoryComboBox.getSelectionModel().clearSelection();
            this.itemPriceField.setText("");
            this.ComboxCategorey.getSelectionModel().clearSelection();;
// ثم بفضي الانبت والكومبو بوكس عشان المستخدم يكتب كمان  ومرة واحسن انو هو الي يقيمها يدويا

        }

    }

    @FXML
    private void handelButtounReset(ActionEvent event) {

        this.menuTable.setItems(menuData); //  بنضف   المعلومات الاصلية فقط

    }

    @FXML
    private void handleButtounBack(ActionEvent event) throws IOException { // بوديني على الداش بورد مع وضع اسم لكل واحدة
        Pane e = FXMLLoader.load(getClass().getResource("/activeone/Dashboard.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene sc = new Scene(e);
        stage.setScene(sc);
        stage.setTitle("Dashboard");
        stage.show();
    }

    @FXML
    private void handelButtounSearch(ActionEvent event) { // البحث
        String value = this.textFiledSearch.getText();//بخزن قيمة الانبت بمتغير

        if (!value.isEmpty()) { // اذا مكنش فاضي بعمل فلتر اذا طلغ متشابه الاسم مع الاسم المخزن عندي في الاوبجكت
            li = menuData.stream().filter(i -> i.getName().equalsIgnoreCase(value))
                    .collect(Collectors.toList());
            this.menuTable.setItems(FXCollections.observableArrayList(li));// ثم بحول الاري ل اوبزفيبل ليست عشان يستقبلها الجدول
        } else if (value.isEmpty()) {

            con.Erro_Massege("Eroor", "The Iteams Not Found ");

        } else {
            con.Erro_Massege("Error", "The Input Is Imptey");
        }

    }

    @FXML
    private void HandelComboBoxPrice(ActionEvent event) {

        String value = ComboBoxPrice.getValue(); // يخزن الكومبو بوكس

        if (value.equalsIgnoreCase("ASC")) { // برتيب تصاعدي بالكومبير
            li = menuData.stream().sorted(Comparator.comparing(MenuItem::getPrice))
                    .collect(Collectors.toList());

            this.menuTable.setItems(FXCollections.observableArrayList(li));
        } else if (value.equalsIgnoreCase("DECS")) { // تنازلي بس اهم اشي اعمل ريفريس
            li = menuData.stream().sorted(Comparator.comparing(MenuItem::getPrice).reversed())
                    .collect(Collectors.toList());

            this.menuTable.setItems(FXCollections.observableArrayList(li));
        }

    }

    @FXML
    private void HandelComboxCategorey(ActionEvent event) { // اذا كان نفس اسم الكاتجوري في الاوبجكت بتم العملية وبنحولها لاوبز فيبل ليست 
        // عشان يستقبها الجدول
        String value = ComboxCategorey.getValue();
        li = menuData.stream().filter(i -> i.getCategory().equalsIgnoreCase(value))
                .collect(Collectors.toList());

        this.menuTable.setItems(FXCollections.observableArrayList(li));

    }

    @FXML
    private void HandelButtounEdit(ActionEvent event) {

        String Sql = "UPDATE menuitems SET name = ? , price = ? , category = ? WHERE id = ?";//عرفهم وحطيت علامات استفهام عشان رح اعوضهم على حسب الانديكس
        con = new Connection_DB();
        Connection c = con.Conf_conn(); // عرفت الاتصال مع ميثود الاتصال
        try {
            PreparedStatement ps = c.prepareStatement(Sql);
            //هان خزنت القيم على حسب الانديكس
            ps.setString(1, this.itemNameField.getText());
            ps.setDouble(2, Double.parseDouble(this.itemPriceField.getText()));
            ps.setString(3, this.categoryComboBox.getValue());
            ps.setInt(4, Integer.parseInt(this.textFiledID.getText()));

            ps.executeUpdate(); // عشان يحفظ التعديلات الي احنا ضفناها
            ps.close();

            menuData.clear();
            try {
                ResultSet rs = c.createStatement().executeQuery("SELECT * FROM menuitems");
                while (rs.next()) {
                    menuData.add(new MenuItem( // هان عشان يعمل تحديث لاي تغير في قاعدة البينات بدل ما اضغط على رجوع ثم ادخل كمان مرة عشان اشةف الواتب لأ انا اختصرتها بهاي الطريقة
                            rs.getInt("id"),
                           rs.getString("name"),
                          rs.getDouble("price"),
                        rs.getString("category")
                    ));
                }
                  this.menuTable.setItems(menuData); //بضيف التحديث عمن المخزن على الجدول
            } catch (SQLException e) {
                con.Erro_Massege("Error", "Failed to reload");
                System.out.println(e.getMessage());
            }

        } catch (SQLException ex) {
            con.Erro_Massege("Connection !! ", "invalid to Connection in the DB");
            System.out.println(ex.getMessage());

        }

    }

    @FXML
    private void HandelButtounDelete(ActionEvent event) {

        String Sql = "DELETE FROM menuitems  WHERE id = ?";
        con = new Connection_DB();
        Connection c = con.Conf_conn();

        try {
            PreparedStatement ps12 = c.prepareStatement(Sql);
            ps12.setInt(1, Integer.parseInt(this.textFiledID.getText()));
            ps12.executeUpdate();
            ps12.close();

            PreparedStatement rese1t = c.prepareStatement("ALTER TABLE menuitems AUTO_INCREMENT = 1");
            rese1t.executeUpdate();
            rese1t.close();
              menuData.clear();
            try {
                ResultSet rs = c.createStatement().executeQuery("SELECT * FROM menuitems");
                while (rs.next()) {
                    menuData.add(new MenuItem( // هان عشان يعمل تحديث لاي تغير في قاعدة البينات بدل ما اضغط على رجوع ثم ادخل كمان مرة عشان اشةف الواتب لأ انا اختصرتها بهاي الطريقة
                            rs.getInt("id"),
                           rs.getString("name"),
                          rs.getDouble("price"),
                        rs.getString("category")
                    ));
                }
                this.menuTable.setItems(menuData); //بضيف التحديث عمن المخزن على الجدول
                
            this.textFiledID.setText("");
            this.itemNameField.setText("");
            this.categoryComboBox.getSelectionModel().clearSelection();
            this.itemPriceField.setText("");
            this.ComboxCategorey.getSelectionModel().clearSelection();;
            } catch (SQLException e) {
                con.Erro_Massege("Error", "Failed to reload");
                System.out.println(e.getMessage());
            }

        } catch (SQLException ex) {//برمي رسالة خطأ لو في مشكلة
            con.Erro_Massege("Connection !! ", "invalid to Connection in the DB");
            System.out.println(ex.getMessage());

        }
    }

}
