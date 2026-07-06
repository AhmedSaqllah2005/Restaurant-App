package controllers;

import activeone.Alerts;
import activeone.DachBord;
import activeone.MenuItem;
import activeone.Order;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.TextArea;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class ReportsController implements Initializable {

    @FXML
    private ComboBox<String> reportTypeComboBox;
    @FXML
    private Button GenerateReportButtoun;
    @FXML
    private Button CancelReportButtoun;
    @FXML
    private ProgressIndicator reportProgressIndicator;
    @FXML
    private Label reportStatusLabel;
    @FXML
    private TextArea reportOutputArea;
    @FXML
    private Button ReportBackButtoun;

    private Alerts con;
    private DachBord dash;
    private EntityManagerFactory ef = Persistence.createEntityManagerFactory("Ass2PU");
    private Task currentTask;//عرفت العناصر

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        con = new Alerts();
        dash = new DachBord();

        reportTypeComboBox.getItems().addAll(
            "Active Orders Report",
            "Served Orders Report",
            "Menu Item Sales Summary",
            "Daily Revenue Summary" // حطبت قيم ل ربيورت الكومبو بوكس
        );
        reportProgressIndicator.setVisible(false);//شاشة التحميل
    }

    @FXML
    private void handleGenerateReport(ActionEvent event) {
        String reportType = reportTypeComboBox.getValue();//خزنت القيمة

        if (reportType == null) {
            con.Erro_Massege("Error", "Please select a report type first");
            return;
        }

        Task<String> task = new Task<>() { // هاي اساسة جدا في الثريد ومهمتها في العمليات الثقيلة  وبتفصلها عن الخلفية  عشان الشاشة
            @Override
            protected String call() throws Exception {//محرك الثريدز
                updateMessage("Generating report...");
                EntityManager em = ef.createEntityManager();
                try {
                    String result = "";
                    if (reportType.equals("Active Orders Report")) { // هلقيت بقرا شو اختار الانبت ومباشرة بنتقل عليه 
                        result = generateActiveOrdersReport(em);
                    } else if (reportType.equals("Served Orders Report")) {
                        result = generateServedOrdersReport(em);
                    } else if (reportType.equals("Menu Item Sales Summary")) {
                        result = generateMenuSalesSummary(em);
                    } else if (reportType.equals("Daily Revenue Summary")) {
                        result = generateDailyRevenueSummary(em);
                    }
                    return result;
                } finally {
                    em.close();
                }
            }

            private String generateActiveOrdersReport(EntityManager em) {
                List<Order> orders = em.createNamedQuery("Order.findActiveOrders").getResultList();//استخدم اسم الي بتعبر عن امر الداتا بيز 
                if (orders.isEmpty()) {
                    return "No data found for the selected report.";
                }

                StringBuilder sb = new StringBuilder();//يجمع نصوصو جاهزة
                sb.append("Active Orders Report\n");//طباعة هي الجملة
                int n = orders.size();//تخزين عدد الطلبات

                for (int i = 0; i < n; i++) {
                    if (isCancelled()) {
                        break;
                    }//بلف الدوران لو ضغط كانسيل يوقف مباشرة

                    Order o = orders.get(i);//بطبع على حسب الدورة الي ضلت وصلتلها

                    String tableNo = "";
                    if (o.getTable() != null) {
                        tableNo = String.valueOf(o.getTable().getNoOfTable());
                    } else {
                        tableNo = "-1";
                    }

                    String itemName = "";
                    if (o.getItem() != null) {
                        itemName = o.getItem().getName();
                    } else {
                        itemName = "-1";
                    }

                    sb.append("Table ").append(tableNo).append(" -- ")
                            .append(itemName).append(" x").append(o.getQuantity())
                            .append(" -- ").append(o.getStatus()).append("\n");
                    //ضفت العناصر يشمل مرتب حطيت اسم الطاولة ثم عدد الطاولة  ثم اسم الوجبة ثم عددها

                    updateProgress(i + 1, n);//هادي علامة التحميل الي رح تظهر وبدي اياها تزيدة واحد واحد للمستخدم
                    updateMessage("Processed " + (i + 1) + "/" + n);//عشان تظر التحميل لليوزر وتحدث رسالة اول بأول
                }

                sb.append("\nTotal Active Orders: ").append(orders.size());//بطبع التوتل
                return sb.toString();
            }

            private String generateServedOrdersReport(EntityManager em) {
                List<Order> orders = em.createNamedQuery("Order.findByStatus")//استعلام لداتا بيز على حسب الستيت
                        .setParameter("status", "Served").getResultList();

                if (orders.isEmpty()) {
                    return "No data found for the selected report";
                }

                StringBuilder sb = new StringBuilder();//اضفل من سترنق العادية  بتجمع نصوص ضخمة وجاهزة
                sb.append(" Served Orders Report \n");
                int n = orders.size();//عدد  الاورجرز

                for (int i = 0; i < n; i++) {
                    if (isCancelled()) {
                        break;
                    }

                    Order o = orders.get(i);

                    String tableNo = "";
                    if (o.getTable() != null) {
                        tableNo = String.valueOf(o.getTable().getNoOfTable());
                    } else {
                        tableNo = "—";
                    }

                    String itemName = "";
                    if (o.getItem() != null) {
                        itemName = o.getItem().getName();
                    } else {
                        itemName = "-1";
                    }

                    String priceText = String.format("%.2f", o.getTotalPrice());//بعد رقمين يحط فاصلة
        

                    sb.append("Table ").append(tableNo).append(" -- ")
                            .append(itemName).append(" x").append(o.getQuantity())
                            .append("  $").append(priceText).append("\n");

                    updateProgress(i + 1, n);
                    updateMessage("Processed " + (i + 1) + "/" + n);
                }

                sb.append("\nTotal Served Orders: ").append(orders.size());
                return sb.toString();
            }

            private String generateMenuSalesSummary(EntityManager em) {
                List<Order> orders = em.createNamedQuery("Order_AllIteams", Order.class).getResultList();//جلب كل الاوردز
                if (orders.isEmpty()) {
                    return "No data found for the selected report.";
                }
                Map<String, Long> salesCount = orders.stream()
                        .filter(o -> o.getItem() != null)//اي وجبة مش فاضية لو فاضية بطنشها
                        .collect(Collectors.groupingBy(o -> o.getItem().getName(), Collectors.summingLong(Order::getQuantity)));
                //برتيب حسب كل وجبة  ثم بضع مجموعهم عن طريق الميثود الي عملناه في كلاس الاوردر
                // الي تجيب عدد الاور مع الوجبات
                StringBuilder sb = new StringBuilder();
                sb.append(" Menu Item Sales Summary \n\n");

                int i = 0;
                int n = salesCount.size();

                //  اللوب على حسب عدد الكي المخزنة في الماب ًلف على أسماء الوجبات 
                for (String itemName : salesCount.keySet()) {
                    // لو المستخدم كبس إلغاء بنص العملية، بنوقف
                    if (isCancelled()) {
                        break;
                    }

                    // جلب المجموع المبيوع لهي الوجبة من الـ Map باستخدام اسمها
                    Long totalSold = salesCount.get(itemName);

                    // إضافة السطر للتقرير
                    sb.append(itemName).append(": ").append(totalSold).append(" sold\n");

                    // تحديث شريط التحميل والرسالة لايف
                    i++;
                    updateProgress(i, n);
                    updateMessage("Processed " + i + "/" + n);
                }

                // 5. إرجاع نص التقرير النهائي
                return sb.toString();
            }

            private String generateDailyRevenueSummary(EntityManager em) {
                List<Order> orders = em.createNamedQuery("Order_AllIteams").getResultList();//بجيب كل الاوردر
                if (orders.isEmpty()) {
                    return "No data found for the selected report.";
                }
                double totalRevenue = 0;
                long servedCount = 0;
                long activeCount = 0;
                StringBuilder sb = new StringBuilder();
                sb.append("Daily Revenue Summary\n");
                int n = orders.size();
                for (int i = 0; i < n; i++) {
                    if (isCancelled()) break;
                    try {
                        Thread.sleep(500);// بعد نص ثانية  بعمل الزيادة الي رح يشوفها المستخدم في الواحهة
                    } catch (InterruptedException ex) {
                        Logger.getLogger(ReportsController.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    Order o = orders.get(i);
                    totalRevenue += o.getTotalPrice();
                    if ("Served".equals(o.getStatus())) servedCount++;
                    else activeCount++;
                    updateProgress(i + 1, n);
                    updateMessage("Processed " + (i + 1) + "/" + n);
                }
                sb.append("Total Orders: ").append(orders.size()).append("\n");
                sb.append("Served Orders: ").append(servedCount).append("\n");
                sb.append("Active Orders: ").append(activeCount).append("\n");
                sb.append("Total Revenue: $").append(String.format("%.2f", totalRevenue)).append("\n");
                return sb.toString();
            }
        };

        currentTask = task; // بخزن التاسك الحالية وبسوي شوية عمليات
        reportProgressIndicator.setVisible(true);//ببين علامة التحميل
        reportProgressIndicator.progressProperty().bind(task.progressProperty());//ربط التحميل بانجاز التاسك
        reportStatusLabel.textProperty().bind(task.messageProperty());//برضه ربطنا الليبل
        GenerateReportButtoun.disableProperty().bind(task.runningProperty());//running : لغيه طالما عملية التحيل شغالة

        task.setOnSucceeded(e -> {
            reportOutputArea.setText(task.getValue());
            reportProgressIndicator.setVisible(false);
            reportStatusLabel.textProperty().unbind();
            reportStatusLabel.setText("");
            //تمت العملية خلص بخفي علامة التحميل والليبل بل 
        });
        task.setOnFailed(e -> {
            con.Erro_Massege("Error", "Failed to generate report: ");
            reportProgressIndicator.setVisible(false);
            reportStatusLabel.textProperty().unbind();
            reportStatusLabel.setText("");
            //مشكلة ببعت رسالة خطا 
        });
        task.setOnCancelled(e -> {
            reportProgressIndicator.setVisible(false);
            reportStatusLabel.textProperty().unbind();
            reportStatusLabel.setText("Cancelled");
            
        });

        new Thread(task, "reportTask").start();//بخزن الثريد ثن بفذه   بدون ما يأثر على الشاشة الرئيسية
    }

    @FXML
    private void handleCancelReport(ActionEvent event) {
        if (currentTask != null && currentTask.isRunning()) {
            currentTask.cancel(); // اذا ضغط وكان التقرير شغال على سريع بلغية
        }
    }

    @FXML
    private void handleBack(ActionEvent event) {
        dash.addDach("Dashboard.fxml", event, "Dashboard");
        //بوديني على الداش بورد
    }
}
