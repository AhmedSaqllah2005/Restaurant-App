/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;

import activeone.MenuItem;
import activeone.Order;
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
    public  static ObservableList<MenuItem> menuData = FXCollections.observableArrayList(); // اهم اشي عشانه اخزن اوبحكت المنيو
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

    Alert x ;
    
    List<MenuItem>li;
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
        this.categoryComboBox.getItems().addAll("Food" , "Drink");
        //ثم بضيف التيبل وبياخد المعلومات من الاوبز فليبل ليست عشان مهمة وحدة وهي العرض فقط
        this.menuTable.setItems(menuData);
        
        ComboBoxPrice.getItems().addAll("ASC" , "DECS");
        ComboxCategorey.getItems().addAll("Food" , "Drink");
        //حطيت ايش حيكون بداخل كل واحد من الكومبو بوكس
        
        try {
              menuData.clear();
              // الاوبز فيبل ليست بياخد المعلمومات من الفايل الي انشأتها
            menuData.addAll(UserFileHandler.loadMenuItems());
        } catch (IOException ex) {
            Logger.getLogger(MenuController.class.getName()).log(Level.SEVERE, null, ex);
        }

        
        
    }    

    @FXML
    private void handleSaveItem(ActionEvent event) throws IOException {
        
     int id =  Integer.parseInt(  this.textFiledID.getText());
    String name =  this.itemNameField.getText();
  String cobaBoxCate =   this.categoryComboBox.getValue();
double price=  Double.parseDouble(this.itemPriceField.getText());


boolean isDup = false;
for(MenuItem item:menuData ){
    if(item.getId() == id || item.getName().equals(name)){
        isDup = true; 
    } // هان بدي امنع التكرار فخزنت بولين

    
}
       
MenuItem x = new MenuItem(id , name ,cobaBoxCate ,price );
if(isDup){ // اذا البولين مكرر طلع ببعت رسالة خطأ
    Alert al  = new Alert(Alert.AlertType.ERROR);
    al.setContentText("The Iteams is Duplicate : ");
    al.show();
    
}else{ // لأ بخزنه  فيه الاوبز فيبل ليست والفايل
menuData.add(x);
UserFileHandler.saveMenuItem(x);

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
                  Pane e =FXMLLoader.load(getClass().getResource("/activeone/Dashboard.fxml"));
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                Scene sc = new Scene(e);
                stage.setScene(sc);
                stage.setTitle("Dashboard");
                stage.show();
    }

    @FXML
    private void handelButtounSearch(ActionEvent event) { // البحث
        String value =this.textFiledSearch.getText();//بخزن قيمة الانبت بمتغير
     
        if(!value.isEmpty()){ // اذا مكنش فاضي بعمل فلتر اذا طلغ متشابه الاسم مع الاسم المخزن عندي في الاوبجكت
            li = menuData.stream().filter(i -> i.getName().equalsIgnoreCase(value))
                    .collect(Collectors.toList());
            this.menuTable.setItems(FXCollections.observableArrayList(li));// ثم بحول الاري ل اوبزفيبل ليست عشان يستقبلها الجدول
        }else if (value.isEmpty()){
            
             x = new Alert(Alert.AlertType.ERROR); // اي مشكلة ببغعت للايرور
            x.setTitle("Eroor");
            x.setContentText("The Iteams Not Found : ");
            x.show();
        
        }else{
            x = new Alert(Alert.AlertType.ERROR);
            x.setTitle("Eroor");
            x.setContentText("The Input Is Imptey");
            x.show();
        }
        
        
        
        
    }

    @FXML
    private void HandelComboBoxPrice(ActionEvent event) {
        
        String value = ComboBoxPrice.getValue(); // يخزن الكومبو بوكس
        
        if(value.equalsIgnoreCase("ASC")){ // برتيب تصاعدي بالكومبير
 li =  menuData.stream().sorted(Comparator.comparing(MenuItem :: getPrice))
          .collect(Collectors.toList());
        
   this.menuTable.setItems(FXCollections.observableArrayList(li));
        }else if (value.equalsIgnoreCase("DECS")){ // تنازلي بس اهم اشي اعمل ريفريس
             li =  menuData.stream().sorted(Comparator.comparing(MenuItem :: getPrice).reversed())
          .collect(Collectors.toList());
        
   this.menuTable.setItems(FXCollections.observableArrayList(li));
        }
        
        
    }

    @FXML
    private void HandelComboxCategorey(ActionEvent event) { // اذا كان نفس اسم الكاتجوري في الاوبجكت بتم العملية وبنحولها لاوبز فيبل ليست 
                                                    // عشان يستقبها الجدول
        String value = ComboxCategorey.getValue();
        li =  menuData.stream().filter( i -> i.getCategory().equalsIgnoreCase(value))
                .collect(Collectors.toList());
        
           this.menuTable.setItems(FXCollections.observableArrayList(li));

        
    }
    
}
