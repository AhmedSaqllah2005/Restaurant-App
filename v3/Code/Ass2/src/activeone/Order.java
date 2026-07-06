
package activeone;


public class Order {
    private int id;
    private int tableId;
    private String itemName; 
    private int quantity;
    private String status;
    private MenuItem item ;
    // نفس الفكرة عرف الاتربيوت 
        // واعملت الاتربيوت 
    //private 
    // عشان ما نصل الهم في اكلاسات الاخرة ولا في المين
    // اعملت كونستركتور وضفت اوبحكت المينوا عشان اقدر اصل للاتربيوت الي بداخلها  الي هو اسم الوجبة

  public Order(int id, Tables table, int itemId, String status, int quantity, MenuItem item) { 
      // طبعا في الكونستركتور ربطت الشغلات الي بدي اياها من كل كلاس مثلا الجدول بدي عدد الطلاب فضفتها وهكذا
        this.id = id;
        this.tableId = table.getNoOfTable(); 
        this.item = item;
        this.itemName = item.getName(); 
        this.status = status;
        this.quantity = quantity;
    }
  public Order(int id, int tableId, String status, int quantity, MenuItem item) {
    this.id = id;
    this.tableId = tableId;
    this.item = item;
    this.itemName = item.getName();
    this.status = status;
    this.quantity = quantity;
}

    
    public double getTotalPrice(){
       return this.getQuantity() * this.getItem().getPrice();
    }

    /**
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * @return the tableId
     */
    public int getTableId() {
        return tableId;
    }

    /**
     * @param tableId the tableId to set
     */
    public void setTableId(int tableId) {
        this.tableId = tableId;
    }

    /**
     * @return the itemName
     */
    public String getItemName() {
        return itemName;
    }

    /**
     * @param itemName the itemName to set
     */
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    /**
     * @return the quantity
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * @param quantity the quantity to set
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * @return the status
     */
    public String getStatus() {
        return status;
    }

    /**
     * @param status the status to set
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * @return the item
     */
    public MenuItem getItem() {
        return item;
    }

    /**
     * @param item the item to set
     */
    public void setItem(MenuItem item) {
        this.item = item;
    }
  


}


