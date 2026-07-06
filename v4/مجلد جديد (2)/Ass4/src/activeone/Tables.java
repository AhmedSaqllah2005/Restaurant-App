/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package activeone;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

/**
 *
 * @author HP
 */
@Entity 
@Table(name = "tables_res")

@NamedQueries({
    @NamedQuery(
        name = "Tables.AllIteams",query = "SELECT t FROM Tables t" ),
    @NamedQuery(name = "Tables.update",query = "UPDATE Tables t SET t.NoOfTable = :noOfTable, t.capacity = :capacity WHERE t.id = :id"
    ),
    @NamedQuery(name = "Tables.remove",query = "DELETE FROM Tables t WHERE t.id = :id"
    )
})
public class Tables {
   @Id @GeneratedValue(strategy = GenerationType.IDENTITY)//فعلت البريمري كي والاي دي على حسب الكومبيلر وهو افضل خيار من الأوتو
    private int id ;
    @Column(name = "table_number")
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
        public Tables( int NoOfTable, int capacity) { // ID : بتولد تلقائيا عشان هيك محطتش في الكونستركتور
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
