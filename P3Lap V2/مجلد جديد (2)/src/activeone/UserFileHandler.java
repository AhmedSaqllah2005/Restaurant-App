package activeone;
 
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import javafx.collections.ObservableList;
 

public class UserFileHandler {
 
    private static final String FILE_NAME   = "src/admin.txt";
    private static final String TABLES_FILE = "src/tables.txt";
    private static final String MENU_FILE   = "src/menu.txt";
    private static final String ORDERS_FILE = "src/orders.txt";
    //هان حطيت كل مسارات الملفات الي عندي
 


    // دالة لحفظ مستخدم جديد في الملف
    public static void saveUser(User user) throws IOException {
        //
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            // بنكتب بيانات المستخدم مفصولة بفاصلة
            bw.write(user.getId() + "," + user.getFirstName() + "," + user.getLastName() + "," +
                     user.getEmail() + "," + user.getPasswordHash());
            // بنضيف سطر جديد بعد كل مستخدم
            bw.newLine();
        }
    }
 
   
    // دالة لتحميل كل المستخدمين من الملف
    public static List<User> loadUsers() throws IOException {
        // بضيف ملفات بدون حذف ما قبله
        if (!Files.exists(Paths.get(FILE_NAME))) return new ArrayList<>();
 
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            return br.lines()
                    // بنتجاهل السطور الفاضية
                    .filter(line -> !line.isBlank())
                    .map(line -> {
                        // بنقسم كل سطر على الفاصلة عشان نطلع البيانات
                        String[] parts = line.split(",");
                        return new User(
                            Integer.parseInt(parts[0]), // الاي دي
                            parts[1],                   // الاسم الأول
                            parts[2],                   // الاسم الأخير
                            parts[3],                   // الإيميل
                            parts[4]                    // الباسورد المشفر
                        );
                    })
                    .collect(Collectors.toList());
         }
        }
 


    // دالة لحفظ طاولة جديدة في الملف
    public static void saveTable(Tables t) throws IOException {
        
        // بضيف ملفات بدون حذف ما قبلهئ
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TABLES_FILE, true))) {
            // بنكتب بيانات الطاولة مفصولة بفاصلة
            bw.write(t.getId() + "," + t.getNoOfTable() + "," + t.getCapacity());
            // بنضيف سطر جديد بعد كل طاولة
            bw.newLine();
        }
    }
 

    // دالة لتحميل كل الطاولات من الملف
    public static List<Tables> loadTables() throws IOException {
        // لو الملف مش موجود بنرجع قائمة فاضية
        if (!Files.exists(Paths.get(TABLES_FILE))) return new ArrayList<>();
 
        try (BufferedReader br = new BufferedReader(new FileReader(TABLES_FILE))) {
            return br.lines()
                    // بنتجاهل السطور الفاضية عشان اوفر وقت ومساحة للبرنامج
                    .filter(line -> !line.isBlank())
                    .map(line -> { // Lambda: حوّل كل سطر لـ Tables
                        // بنقسم كل سطر على الفاصلة
                        String[] parts = line.split(",");
                        //  طاولة فاضي وبنحط فيه البيانات
                        Tables table = new Tables();
                        table.setId(parts[0]);     // رقم تعريف الطاولة
                        table.setNoOfTable(Integer.parseInt(parts[1])); // رقم الطاولة
                        table.setCapacity(Integer.parseInt(parts[2]));  // عدد الاشخاص الي بتكفيهم طاولة
                        return table;
                    })
                    .collect(Collectors.toList());
        }
            }
 
    // دالة لحفظ كل الطاولات دفعة وحدة (بتمسح القديم وبتكتب الجديد)
    public static void saveAllTables(List<Tables> tables) throws IOException {
        // بنفتح الملف بوضع الكتابة من الأول  يعني بنمسح القديم
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TABLES_FILE, false))) {
            tables.forEach(t -> {  // Lambda: كتابة كل طاولة
                try {
                    // بنكتب بيانات كل طاولة
                    bw.write(t.getId() + "," + t.getNoOfTable() + "," + t.getCapacity());
                    bw.newLine();
                } catch (IOException e) {
                    System.out.println("Error saving table: " + e.getMessage());
                }
            });
        }
          }
 


    // دالة لحفظ عنصر منيو جديد في الملف
    public static void saveMenuItem(MenuItem item) throws IOException {
        // بنفتح الملف بوضع الإضافة  بدون ما احزف اشي 
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(MENU_FILE, true))) {
            // بنكتب بيانات العنصر مفصولة بفاصلة
            bw.write(item.getId() + "," + item.getName() + "," +
                     item.getCategory() + "," + item.getPrice());
            // بنضيف سطر جديد بعد كل عنصر
            bw.newLine();
        }
              }
        

    // دالة لتحميل كل عناصر المنيو من الملف
    public static List<MenuItem> loadMenuItems() throws IOException {
        // لو الملف مش موجود بنرجع قائمة فاضية
        if (!Files.exists(Paths.get(MENU_FILE))) return new ArrayList<>();
 
        try (BufferedReader br = new BufferedReader(new FileReader(MENU_FILE))) {
            return br.lines()
                    // بنتجاهل السطور الفاضية
                    .filter(line -> !line.isBlank())
                    .map(line -> {                          // Lambda: حوّل كل سطر لـ MenuItem
                        // بنقسم كل سطر على الفاصلة
                        String[] parts = line.split(",");
                        // بنبني object عنصر منيو من البيانات
                        return new MenuItem(
                            Integer.parseInt(parts[0]),     // الـ ID
                            parts[1],                       // اسم العنصر
                            parts[2],                       // الفئة 
                            Double.parseDouble(parts[3])    // التكلفة تبعت الوجبة
                        );
                    })
                    .collect(Collectors.toList());
        }
    }
 
    // دالة لحفظ كل عناصر المنيو دفعة وحدة (بتمسح القديم وبتكتب الجديد)
    public static void saveAllMenuItems(List<MenuItem> items) throws IOException {
        // بنفتح الملف بوضع الكتابة من الأول  يعني بنمسح القديم
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(MENU_FILE, false))) {
            items.forEach(item -> {   // Lambda: كتابة كل عنصر
                try {
                    // بنكتب بيانات كل عنصر
                    bw.write(item.getId() + "," + item.getName() + "," +
                             item.getCategory() + "," + item.getPrice());
                    bw.newLine();
                } catch (IOException e) {
                    System.out.println("Error saving menu item: " + e.getMessage());
                }
            });
        }
    }
 


    // دالة لحفظ طلب جديد في الملف
    public static void saveOrder(Order o) throws IOException {
        // بنفتح الملف بوضع الإضافة  يعني ما بنمسح اللي قبله
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ORDERS_FILE, true))) {
            // بنكتب بيانات الطلب مفصولة بفاصلة
            bw.write(o.getId() + "," + o.getTableId() + "," +
                     o.getItemName() + "," + o.getQuantity() + "," +
                     o.getStatus() + "," + o.getTotalPrice());
            // بنضيف سطر جديد بعد كل طلب
            bw.newLine();
        }
    }
 
    // دالة لتحميل الطلبات كمصفوفات نصية  
    public static List<String[]> loadOrdersRaw() throws IOException {
        // لو الملف مش موجود بنرجع قائمة فاضية
        if (!Files.exists(Paths.get(ORDERS_FILE))) return new ArrayList<>();
 
        try (BufferedReader br = new BufferedReader(new FileReader(ORDERS_FILE))) {
            return br.lines()
                    //  بنتجاهل السطور الفاضية
                    //عشان البرنامج يكون اسرع
                    .filter(line -> !line.isBlank())
                    .map(line -> line.split(","))           // Lambda: حوّل كل سطر لمصفوفة
                    .collect(Collectors.toList());
        }
    }
 
 
    // دالة لحفظ كل الطلبات دفعة وحدة بتمسح القديم وبتكتب الجديد
    public static void saveAllOrders(List<Order> orders) throws IOException {
        // بنفتح الملف بوضع الكتابة من الأول  يعني بنمسح القديم
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ORDERS_FILE, false))) {
            orders.forEach(o -> {                           // Lambda: كتابة كل طلب
                try {
                    // بنكتب بيانات كل طلب
                    bw.write(o.getId() + "," + o.getTableId() + "," +
                             o.getItemName() + "," + o.getQuantity() + "," +
                             o.getStatus() + "," + o.getTotalPrice());
                    bw.newLine();
                } catch (IOException e) {
                    System.out.println( e.getMessage());
                }
            });
        }
    }

    // دالة لتحميل الطلبات من الملف وتحويلها لـ  الاوبجت كاملة
    public static List<Order> loadOrders(List<Tables> allTables, List<MenuItem> allMenu) throws IOException {
        // قائمة فاضية بنحط فيها الطلبات
        List<Order> orders = new ArrayList<>();
        // لو الملف مش موجود بنرجع القائمة الفاضية
        if (!Files.exists(Paths.get(ORDERS_FILE))) return orders;

        //  تحميل البيانات الأساسية لو كانت القوائم فاضية
        if (allTables == null || allTables.isEmpty()) allTables = loadTables(); // لو الطاولات فاضية بنحملها من الملف
        if (allMenu == null || allMenu.isEmpty()) allMenu = loadMenuItems();    // لو المنيو فاضي بنحمله من الملف

        try (BufferedReader br = new BufferedReader(new FileReader(ORDERS_FILE))) {
            String line;
            // بنقرأ سطر سطر من الملف
            while ((line = br.readLine()) != null) {
                // بنتجاهل السطور الفاضية
                if (line.trim().isEmpty()) continue;
                
                // بنقسم السطر على الفاصلة
                String[] p = line.split(",");
                // لو سطر اقل من  خمسة بطنشه
                if (p.length < 5) continue;

                try {
                    // تنظيف البيانات من أي مسافات مخفية
                    String tableIdFromFile = p[1].trim();   // رقم الطاولة من الملف
                    String itemNameFromFile = p[2].trim();  // اسم العنصر من الملف

                   
                    Tables foundTable = null;
                    for (Tables t : allTables) {
                        // بنبحث عن الطاولة بالـ ID أو برقم الطاولة
                        if (t.getId().trim().equalsIgnoreCase(tableIdFromFile) || 
                            String.valueOf(t.getNoOfTable()).equals(tableIdFromFile)) {
                            foundTable = t; 
                            break;
                        }
                    }

                    // البحث عن الوجبة
                    MenuItem foundItem = null;
                    for (MenuItem m : allMenu) {
                        // بنبحث عن العنصر باسمه بدون حساسية للحروف الكبيرة والصغيرة
                        if (m.getName().trim().equalsIgnoreCase(itemNameFromFile)) {
                            foundItem = m; // لقينا العنصر
                            break;
                        }
                    }

                    // لو لقينا الطاولة والعنصر بنضيف الطلب للقائمة
                    if (foundTable != null && foundItem != null) {
                        orders.add(new Order(
                            Integer.parseInt(p[0].trim()), // ID الطلب
                            foundTable,                     // الطاولة
                            0,                              // ID العنصر (مش محتاجينه هون)
                            p[4].trim(),                    // حالة الطلب
                            Integer.parseInt(p[3].trim()),  // الكمية
                            foundItem                       // العنصر
                        ));
                    } else {
                        // هاي الجملة اللي بتطلعلك في الكونسول هلقيت
                        System.out.println("No Found TO The Order: Table=" + tableIdFromFile + " Item=" + itemNameFromFile);
                    }
                } catch (Exception e) {
                    System.out.println("Error parsing line: " + line);
                }
            }
        }
        // بنرجع قائمة الطلبات
        return orders;
    }
}