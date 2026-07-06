package activeone;


public class MenuItem {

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


