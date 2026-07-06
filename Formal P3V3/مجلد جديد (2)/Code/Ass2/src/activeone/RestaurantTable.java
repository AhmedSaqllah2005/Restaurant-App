package activeone;
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

public class RestaurantTable {

    private int id;
    private int tableNumber;
    private int capacity;
    // نفس الفكرة عرف الاتربيوت 
        // واعملت الاتربيوت 
    //private 
    public RestaurantTable(int id, int tableNumber, int capacity) {
        this.id = id;
        this.tableNumber = tableNumber;
        this.capacity = capacity;
    }

    public int getId() {
        return id;
    }

   
    public void setId(int id) {
        this.id = id;
    }

  
    public int getTableNumber() {
        return tableNumber;
    }

   
    public void setTableNumber(int tableNumber) {
        this.tableNumber = tableNumber;
    }

  
    public int getCapacity() {
        return capacity;
    }

    
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

}


