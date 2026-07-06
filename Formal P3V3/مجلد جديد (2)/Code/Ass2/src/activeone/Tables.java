/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package activeone;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 *
 * @author HP
 */
public class Tables {
    
    private int id ;
    private int NoOfTable;
    private int capacity;
        // نفس الفكرة عرف الاتربيوت 
        // واعملت الاتربيوت 
    //private 
    // واعملت مثود 
    // to String 
    // عشان يظهر الاتربيوت وما يظهر مكانها في الذاكرة
    
    
    
    public Tables (){
        
    }

    public Tables(int id, int NoOfTable, int capacity) {
        this.id = id;
        this.NoOfTable = NoOfTable;
        this.capacity = capacity;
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
     * @return the NoOfTable
     */
    public int getNoOfTable() {
        return NoOfTable;
    }

    /**
     * @param NoOfTable the NoOfTable to set
     */
    public void setNoOfTable(int NoOfTable) {
        this.NoOfTable = NoOfTable;
    }

    /**
     * @return the capacity
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * @param capacity the capacity to set
     */
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return  "id : " + id + ", NoOfTable : " + NoOfTable + ", capacity : " + capacity ;
    }
    
    
    
    
}
