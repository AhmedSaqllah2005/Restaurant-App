package activeone;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;


@NamedQueries ({
 // :  ?12 43 
 @NamedQuery (name = "Menu_All_Iteams" , query ="SELECT i FROM MenuItem i " ),
  @NamedQuery(
    name = "Menu_Update",query = "UPDATE MenuItem m SET m.name = :name, m.price = :price, m.category = :category WHERE m.id = :id"
) ,
    @NamedQuery(name = "Menu_Delete", query = "DELETE FROM MenuItem i WHERE i.id = :id")
       

})

@Entity 
@Table(name = "menuitems" )//اسم لجدول
public class MenuItem {
    @Id@GeneratedValue(strategy = GenerationType.IDENTITY)//فعلت البريمري كي والاي دي على حسب الكومبيلر وهو افضل خيار من الأوتو
    
    private int id;
    private String name;
    private double price;
    private String category;
    // عرفت الاتربيوت الي انا محتاجها ثم اهم اشي اعملت
    //to String
    //عشان  تظهر عندي في الكومبو بوكس الخاص ب الاوردر 
    // وعشان ما بظهر مكانها في الميووريط
    // واعملت الاتربيوت 
    //private 
    // عشان ما نصل الهم في اكلاسات الاخرة ولا في المين

    public MenuItem() { // من المتطلبات الاساية لانشاء الكلاس
    }
    

    
    
    public MenuItem(int id, String name, double price,String category ) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
     
    }
    public MenuItem(String name, double price, String category) {
    this.name = name;
    this.price = price;
    this.category = category;
}

    
    public int getId() {
        return id;
    }

   
    public void setId(int id) {
        this.id = id;
    }

    
    public String getName() {
        return name;
    }

   
    public void setName(String name) {
        this.name = name;
    }


    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }


    public String getCategory() {
        return category;
    }

    
    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return   "Name Meal : " + name + " price :  " + price + " category : " + category ;
    }

    
}


