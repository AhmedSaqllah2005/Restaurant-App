package activeone;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

@Entity
@Table(name = "orders") //سميت الجدول 
@NamedQueries({ 
    @NamedQuery(name = "Order_AllIteams", query = "SELECT o FROM Order o"),
    @NamedQuery(name = "Order.update", query = "UPDATE Order o SET o.status = :status, o.quantity = :quantity WHERE o.id = :id"),
    @NamedQuery(name = "Order.delete", query = "DELETE FROM Order o WHERE o.id = :id"),
    @NamedQuery(name = "Order.findByTable", query = "SELECT o FROM Order o WHERE o.table.id = :tableId"),
    @NamedQuery(name = "Order.findByStatus", query = "SELECT o FROM Order o WHERE o.status = :status"),
    @NamedQuery(name = "Order.findActiveOrders", query = "SELECT o FROM Order o WHERE o.status NOT IN ('Served', 'Cancelled')")
})

public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//فعلت البريمري كي والاي دي على حسب الكومبيلر وهو افضل خيار من الأوتو
    private int id;

    @ManyToOne
    @JoinColumn(name = "table_id", referencedColumnName = "table_number")
    private Tables table;

    @ManyToOne
    @JoinColumn(name = "item_id")
    private MenuItem item;

    private int quantity;
    private String status;

    @Column(name = "total_price")
    private double totalPrice;

    // نفس الفكرة عرف الاتربيوت 
    // واعملت الاتربيوت 
    //private 
    // عشان ما نصل الهم في اكلاسات الاخرة ولا في المين
    // اعملت كونستركتور وضفت اوبحكت المينوا عشان اقدر اصل للاتربيوت الي بداخلها  الي هو اسم الوجبة

    public Order() {
    }

    public Order(int id, Tables table, String status, int quantity, MenuItem item) {
        this.id = id;
        this.table = table;
        this.item = item;
        this.status = status;
        this.quantity = quantity;

        // حساب السعر مباشرة
        this.totalPrice = item.getPrice() * quantity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // table relation
    public Tables getTable() {
        return table;
    }

    public void setTable(Tables table) {
        this.table = table;
    }

    // item relation
    public MenuItem getItem() {
        return item;
    }

    public void setItem(MenuItem item) {
        this.item = item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        if (this.item != null) {
            this.totalPrice = this.item.getPrice() * quantity;
        }
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getTotalPrice() {
        if (item != null) {
            return item.getPrice() * quantity;
        }
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }



}