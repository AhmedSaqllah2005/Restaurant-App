/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package activeone;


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
 * @author
 */

@NamedQueries ({//استخدمت هاي الطريقة بحيث في الكنترول الأمر بكون من الأسم فقط ويهك بوفر مجهود بوفور وقت

    @NamedQuery (name = "All_Iteams_Users" , query ="SELECT i FROM User i" ) ,
    @NamedQuery(name = "Check_PasswordAndEmail"  , query ="SELECT i FROM User i WHERE i.email = :email AND i.passwordHash = :passwordHash  " ) ,
    @NamedQuery(name = "Select_Name_Dach" , query = "SELECT i FROM User i WHERE i.email = :email ")        
    
})


@Entity//فعلت الانتيتي الي  رح يكون كل الاتربيوت الي في الكلاس هان أعمدة في الداتا بيز
@Table(name  = "users")//حطيت اسم لجدول
public class User {
    
    @Id@GeneratedValue(strategy = GenerationType.IDENTITY)//فعلت البريمري كي والاي دي على حسب الكومبيلر وهو افضل خيار من الأوتو
    private int id;
        @Column(name = "first_name") //حطيت اسماء عشان تطابق مع اسماء الأعمدة
    private String firstName;
       @Column(name = "last_name")//حطيت اسماء عشان تطابق مع اسماء الأعمدة
    private String lastName;
    private String email;
         @Column(name = "password_hash")//حطيت اسماء عشان تطابق مع اسماء الأعمدة
    private String passwordHash;
//نفس الفكرة الي شرحتهم فوق
    // عرفت اتربيوت الوصول خاص عشان ما يظهر في الكلاسات الاخر ولا في المين واعملت كونسركتور 
    public User(int id, String firstName, String lastName, String email, String passwordHash) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.passwordHash = passwordHash;
    }
public User(){};
   
    public int getId() {
        return id;
    }

   
    public void setId(int id) {
        this.id = id;
    }

    
    public String getFirstName() {
        return firstName;
    }

    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

 
    public String getEmail() {
        return email;
    }

   
    public void setEmail(String email) {
        this.email = email;
    }

  
    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    
   
    
    

}

    
    
    
    

