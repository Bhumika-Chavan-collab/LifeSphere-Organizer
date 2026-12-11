/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package lifesphereorginzer;
import java.io.FileOutputStream;
import java.awt.Desktop;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Date;
import java.lang.System.Logger;
import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import oracle.jdbc.clio.annotations.Debug.Level;
/**
 *
 * @author Rakesh
 */
public class Home extends javax.swing.JFrame {
    public static String globalusername="";
     public static String password="";
    private static DefaultListModel toDoListModel= new DefaultListModel();
     DefaultTableModel healthTableModel;
    DefaultTableModel timeTableModel;
    DefaultTableModel financeTableModel;
     private static DefaultListModel NoteListModel= new DefaultListModel();
    private static DefaultListModel documentModel= new DefaultListModel();
//    private static String globalpassword="";
    /**
     * Creates new form DashBoard
     */
     public Home() {
       
        initComponents();
    }
     
    
    public Home(String username, String password) {
        
        initComponents();
        healthTableModel=(DefaultTableModel) healthTable.getModel();
        financeTableModel=(DefaultTableModel) financeTable.getModel();
         timeTableModel=(DefaultTableModel) timeTable.getModel();
        this.globalusername = username;
        this.password = password;
       
        usernameLabel.setText(globalusername);
        try{
             getTimeTableModel();
            getToDoModel();
            getHealthModel();
            getFinanceModel();
            CalculateTotalExpense();
            getNoteModel();
            getDocumentModel();
        }
        catch(SQLException e){System.out.println(e);}
        catch(ClassNotFoundException e){System.out.println(e);}
//        Home.globalpassword = password;
    }
    
    public void CalculateTotalExpense()
    {
        int rowCount = financeTable.getRowCount();
                double totalExpenses = 0.0;

                for (int i = 0; i < rowCount; i++) {
    // Get the expense value from the third column (index 2)
                Object expenseValue = financeTable.getValueAt(i, 2);
    
    // Check if the value is not null and is a number
                 if (expenseValue != null && expenseValue instanceof Number) {
                  totalExpenses += ((Number) expenseValue).doubleValue();
           } 
         }
                TotalExpense.setText(String.valueOf(totalExpenses));

    }
   
    public String getCurrentDate(){
    LocalDateTime currentDateTime = LocalDateTime.now();

        // Create a DateTimeFormatter to format the date and time
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // Format the date and time
        String formattedDateTime = currentDateTime.format(formatter);

        // Print the formatted date and time
//        System.out.println("Current Date and Time: " + formattedDateTime);
           return formattedDateTime;
    }
    
    public void getTimeTableModel() throws ClassNotFoundException, SQLException{
         Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            String sql2 = "Select time,monday,tuesday,wednesday,thursday,friday,saturday from timetable_project where username = ?";
               PreparedStatement pre2 = connection.prepareStatement(sql2);
               pre2.setString(1,globalusername);
               ResultSet rs = pre2.executeQuery();
               while(rs.next()){
                String time = rs.getString("time");
                String monday = rs.getString("monday");
                String tuesday = rs.getString("tuesday");
                String wednesday = rs.getString("wednesday");
                String thursday = rs.getString("thursday");
                String friday = rs.getString("friday");
                String saturday = rs.getString("saturday");
               
               timeTableModel.addRow(new Object[]{time,monday,tuesday,wednesday,thursday,friday,saturday});
               }
               timeTable.removeAll();
               timeTable.setModel(timeTableModel);
     }
    
    public void getToDoModel() throws ClassNotFoundException, SQLException{
   
    Class.forName("oracle.jdbc.driver.OracleDriver");  
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            String sql2 = "Select description from todo_project where username = ? order by priority";
               PreparedStatement pre2 = connection.prepareStatement(sql2);
               pre2.setString(1,globalusername);
               ResultSet rs = pre2.executeQuery();
               toDoListModel.removeAllElements();
               while(rs.next()){
              toDoListModel.addElement(rs.getString("description"));
               }
               todoList.setModel(toDoListModel);
             
    }
    
    public void getDocumentModel() throws ClassNotFoundException, SQLException{
   
    Class.forName("oracle.jdbc.driver.OracleDriver");  
            
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            String sql2 = "Select doc, docname from document_project where username = ?";
               PreparedStatement pre2 = connection.prepareStatement(sql2);
               pre2.setString(1,globalusername);
               ResultSet rs = pre2.executeQuery();
               documentModel.removeAllElements();
               while(rs.next()){
              
              documentModel.addElement(rs.getString("docname"));
               }
               documentList.setModel(documentModel);
             
    }
    
    
    
    
     public void getNoteModel() throws ClassNotFoundException, SQLException{
   
            Class.forName("oracle.jdbc.driver.OracleDriver");  
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            String sql2 = "Select description from notes_project where username = ? ";
               PreparedStatement pre2 = connection.prepareStatement(sql2);
               pre2.setString(1,globalusername);
               ResultSet rs = pre2.executeQuery();
              NoteListModel.removeAllElements();
               while(rs.next()){
              NoteListModel.addElement(rs.getString("description"));
               }
               notesList.setModel(NoteListModel);
             
    }
    
     public void getHealthModel() throws ClassNotFoundException, SQLException{
         Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            String sql2 = "Select height,weight,bloodp,bmi,remarks from health_project where username = ?";
               PreparedStatement pre2 = connection.prepareStatement(sql2);
               pre2.setString(1,globalusername);
               ResultSet rs = pre2.executeQuery();
               while(rs.next()){
               float height = rs.getFloat("height");
               float weight = rs.getFloat("weight");
               float bloodpresure = rs.getFloat("bloodp");
               float bmif = rs.getFloat("bmi");
               String remark = rs.getString("remarks");
               
               healthTableModel.addRow(new Object[]{height,weight,bloodpresure,bmif,remark});
               }
               healthTable.removeAll();
               healthTable.setModel(healthTableModel);
     }
     
     public void getFinanceModel() throws SQLException{
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            String sql2 = "Select dof,description,expenses from finance_project where username = ?";
            PreparedStatement pre2 = connection.prepareStatement(sql2);
            pre2.setString(1,globalusername);
            ResultSet rs = pre2.executeQuery();
            while(rs.next()){
               Date sqlDate = rs.getDate("dof");
               String desc = rs.getString("description");
               int expense = rs.getInt("expenses");
               financeTableModel.addRow(new Object[]{sqlDate,desc,expense});
               }
               for(int i = 0; i<financeTable.getRowCount();i++){
               financeTable.remove(i);
               }
               
               financeTable.setModel(financeTableModel);
     }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        roboto1 = new rojeru_san.efecto.Roboto();
        OuterPanel = new javax.swing.JPanel();
        leftPanel = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        UserImage = new rojerusan.RSFotoCircle();
        usernameLabel = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jButton3 = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jPanel11 = new javax.swing.JPanel();
        jButton4 = new javax.swing.JButton();
        mainPanel = new javax.swing.JPanel();
        mainTabbedpane = new javax.swing.JTabbedPane();
        DashboardPane = new javax.swing.JPanel();
        DashboardPanel = new javax.swing.JPanel();
        timetableButton = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        DashboardPanel1 = new javax.swing.JPanel();
        jButton8 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        DashboardPanel2 = new javax.swing.JPanel();
        jButton9 = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        DashboardPanel3 = new javax.swing.JPanel();
        jButton10 = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        DashboardPanel4 = new javax.swing.JPanel();
        jButton12 = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        DashboardPanel5 = new javax.swing.JPanel();
        jButton11 = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        TimeTablePane = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        timeTable = new javax.swing.JTable();
        TitlePanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        timetxt = new javax.swing.JTextField();
        mondaytxt = new javax.swing.JTextField();
        tuesdaytxt = new javax.swing.JTextField();
        wednesdaytxt = new javax.swing.JTextField();
        fridaytxt = new javax.swing.JTextField();
        thursdaytxt = new javax.swing.JTextField();
        saturdaytxt = new javax.swing.JTextField();
        addTime = new javax.swing.JButton();
        updateTime = new javax.swing.JButton();
        deleteTime = new javax.swing.JButton();
        TodPane = new javax.swing.JPanel();
        taskManagerPane = new javax.swing.JPanel();
        newTaskLabel = new javax.swing.JLabel();
        newTaskTextBox = new javax.swing.JTextField();
        priorityLabel = new javax.swing.JLabel();
        priorityTextBox = new javax.swing.JTextField();
        deleteTaskButton = new javax.swing.JButton();
        addTaskButton = new javax.swing.JButton();
        jLabel15 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        todoList = new javax.swing.JList<>();
        jPanel5 = new javax.swing.JPanel();
        titleLabel1 = new javax.swing.JLabel();
        HealthFitnessPane = new javax.swing.JPanel();
        titleLabel2 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        healthTable = new javax.swing.JTable();
        healthPanel = new javax.swing.JPanel();
        heightLabel = new javax.swing.JLabel();
        heightTextBox = new javax.swing.JTextField();
        weightLabel = new javax.swing.JLabel();
        bloodPressureTextBox = new javax.swing.JTextField();
        bloodPressureLabel = new javax.swing.JLabel();
        bmiLabel = new javax.swing.JLabel();
        remarksLabel = new javax.swing.JLabel();
        remarks = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        addRecordButton = new javax.swing.JButton();
        deleteButton = new javax.swing.JButton();
        bmi = new javax.swing.JLabel();
        weightTextBox = new javax.swing.JTextField();
        UpdateHealthRecord = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        titleLabel3 = new javax.swing.JLabel();
        FinancePane = new javax.swing.JPanel();
        titleLabel4 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        financeTable = new javax.swing.JTable();
        transactionPane = new javax.swing.JPanel();
        descLabel = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        descriptionTextField = new javax.swing.JTextField();
        dateChooser = new com.toedter.calendar.JDateChooser();
        ExpenseField = new javax.swing.JTextField();
        updateFinance = new javax.swing.JButton();
        deleteFinanaceButton = new javax.swing.JButton();
        addFinanceButton = new javax.swing.JButton();
        jLabel16 = new javax.swing.JLabel();
        TotalExpense = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        NotesPane = new javax.swing.JPanel();
        jScrollPane6 = new javax.swing.JScrollPane();
        notesTextArea = new javax.swing.JTextArea();
        jScrollPane5 = new javax.swing.JScrollPane();
        notesList = new javax.swing.JList<>();
        addNoteButton = new javax.swing.JButton();
        deleteNoteButton = new javax.swing.JButton();
        updateNoteButton = new javax.swing.JButton();
        jPanel10 = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        DocumentPane = new javax.swing.JPanel();
        titleLabel8 = new javax.swing.JLabel();
        jScrollPane7 = new javax.swing.JScrollPane();
        documentList = new javax.swing.JList<>();
        jPanel1 = new javax.swing.JPanel();
        addDocButton = new javax.swing.JButton();
        deleteDocButton = new javax.swing.JButton();
        openDocButton = new javax.swing.JButton();
        jPanel12 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        headerPanel = new javax.swing.JPanel();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1251, 650));
        setMinimumSize(new java.awt.Dimension(1251, 650));
        setUndecorated(true);

        OuterPanel.setBackground(new java.awt.Color(255, 255, 255));
        OuterPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));

        leftPanel.setBackground(new java.awt.Color(135, 82, 163));

        jPanel3.setBackground(new java.awt.Color(135, 82, 163));
        jPanel3.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));

        usernameLabel.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        usernameLabel.setForeground(new java.awt.Color(255, 255, 255));
        usernameLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        usernameLabel.setText("Username");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(usernameLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 156, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(UserImage, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(UserImage, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(usernameLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 23, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel4.setBackground(new java.awt.Color(135, 82, 163));
        jPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setPreferredSize(new java.awt.Dimension(145, 65));

        jButton3.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jButton3.setForeground(new java.awt.Color(135, 82, 163));
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Dashboard.png"))); // NOI18N
        jButton3.setText("Dashboard");
        jButton3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        jButton3.setContentAreaFilled(false);
        jButton3.setMaximumSize(new java.awt.Dimension(133, 52));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        jButton1.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(135, 82, 163));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/UserProfile.png"))); // NOI18N
        jButton1.setText("View Profile");
        jButton1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        jButton1.setContentAreaFilled(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setPreferredSize(new java.awt.Dimension(145, 65));

        jButton4.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jButton4.setForeground(new java.awt.Color(135, 82, 163));
        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Logout (2).png"))); // NOI18N
        jButton4.setText("Log Out");
        jButton4.setContentAreaFilled(false);
        jButton4.setFocusable(false);
        jButton4.setMaximumSize(new java.awt.Dimension(130, 52));
        jButton4.setMinimumSize(new java.awt.Dimension(130, 52));
        jButton4.setPreferredSize(new java.awt.Dimension(132, 52));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                .addContainerGap(7, Short.MAX_VALUE)
                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel8, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, 156, Short.MAX_VALUE)
                    .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, 156, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(195, 195, 195)
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(39, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout leftPanelLayout = new javax.swing.GroupLayout(leftPanel);
        leftPanel.setLayout(leftPanelLayout);
        leftPanelLayout.setHorizontalGroup(
            leftPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(leftPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(leftPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        leftPanelLayout.setVerticalGroup(
            leftPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(leftPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(8, Short.MAX_VALUE))
        );

        mainPanel.setBackground(new java.awt.Color(235, 244, 245));
        mainPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));

        mainTabbedpane.setBackground(new java.awt.Color(255, 255, 255));

        DashboardPane.setBackground(new java.awt.Color(255, 255, 255));

        DashboardPanel.setBackground(new java.awt.Color(255, 255, 255));
        DashboardPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));

        timetableButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/TiemTable.png"))); // NOI18N
        timetableButton.setContentAreaFilled(false);
        timetableButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                timetableButtonActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(135, 82, 163));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("TimeTable");

        javax.swing.GroupLayout DashboardPanelLayout = new javax.swing.GroupLayout(DashboardPanel);
        DashboardPanel.setLayout(DashboardPanelLayout);
        DashboardPanelLayout.setHorizontalGroup(
            DashboardPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DashboardPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(DashboardPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(timetableButton, javax.swing.GroupLayout.DEFAULT_SIZE, 186, Short.MAX_VALUE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        DashboardPanelLayout.setVerticalGroup(
            DashboardPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DashboardPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(timetableButton, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, 27, Short.MAX_VALUE)
                .addContainerGap())
        );

        DashboardPanel1.setBackground(new java.awt.Color(255, 255, 255));
        DashboardPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));

        jButton8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/To do list.png"))); // NOI18N
        jButton8.setContentAreaFilled(false);
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(135, 82, 163));
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("To-Do List");

        javax.swing.GroupLayout DashboardPanel1Layout = new javax.swing.GroupLayout(DashboardPanel1);
        DashboardPanel1.setLayout(DashboardPanel1Layout);
        DashboardPanel1Layout.setHorizontalGroup(
            DashboardPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DashboardPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(DashboardPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton8, javax.swing.GroupLayout.DEFAULT_SIZE, 186, Short.MAX_VALUE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        DashboardPanel1Layout.setVerticalGroup(
            DashboardPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DashboardPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        DashboardPanel2.setBackground(new java.awt.Color(255, 255, 255));
        DashboardPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));

        jButton9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Finance.png"))); // NOI18N
        jButton9.setContentAreaFilled(false);
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(135, 82, 163));
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("Finance");

        javax.swing.GroupLayout DashboardPanel2Layout = new javax.swing.GroupLayout(DashboardPanel2);
        DashboardPanel2.setLayout(DashboardPanel2Layout);
        DashboardPanel2Layout.setHorizontalGroup(
            DashboardPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DashboardPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(DashboardPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        DashboardPanel2Layout.setVerticalGroup(
            DashboardPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DashboardPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton9, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, 27, Short.MAX_VALUE)
                .addContainerGap())
        );

        DashboardPanel3.setBackground(new java.awt.Color(255, 255, 255));
        DashboardPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));

        jButton10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Notes Drive.png"))); // NOI18N
        jButton10.setContentAreaFilled(false);
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(135, 82, 163));
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("Notes Driver");

        javax.swing.GroupLayout DashboardPanel3Layout = new javax.swing.GroupLayout(DashboardPanel3);
        DashboardPanel3.setLayout(DashboardPanel3Layout);
        DashboardPanel3Layout.setHorizontalGroup(
            DashboardPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DashboardPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(DashboardPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton10, javax.swing.GroupLayout.DEFAULT_SIZE, 186, Short.MAX_VALUE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        DashboardPanel3Layout.setVerticalGroup(
            DashboardPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DashboardPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton10, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, 27, Short.MAX_VALUE)
                .addContainerGap())
        );

        DashboardPanel4.setBackground(new java.awt.Color(255, 255, 255));
        DashboardPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));

        jButton12.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jButton12.setForeground(new java.awt.Color(135, 82, 163));
        jButton12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Health & Fitness.png"))); // NOI18N
        jButton12.setContentAreaFilled(false);
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(135, 82, 163));
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("Health & Fitness");

        javax.swing.GroupLayout DashboardPanel4Layout = new javax.swing.GroupLayout(DashboardPanel4);
        DashboardPanel4.setLayout(DashboardPanel4Layout);
        DashboardPanel4Layout.setHorizontalGroup(
            DashboardPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DashboardPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(DashboardPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, 186, Short.MAX_VALUE))
                .addContainerGap())
        );
        DashboardPanel4Layout.setVerticalGroup(
            DashboardPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DashboardPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton12, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        DashboardPanel5.setBackground(new java.awt.Color(255, 255, 255));
        DashboardPanel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));

        jButton11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/DocumentDrive.png"))); // NOI18N
        jButton11.setContentAreaFilled(false);
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(135, 82, 163));
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setText("Document Driver");

        javax.swing.GroupLayout DashboardPanel5Layout = new javax.swing.GroupLayout(DashboardPanel5);
        DashboardPanel5.setLayout(DashboardPanel5Layout);
        DashboardPanel5Layout.setHorizontalGroup(
            DashboardPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DashboardPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(DashboardPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, 188, Short.MAX_VALUE))
                .addContainerGap())
        );
        DashboardPanel5Layout.setVerticalGroup(
            DashboardPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DashboardPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton11, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, 27, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel2.setBackground(new java.awt.Color(135, 82, 163));

        jLabel14.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel14.setText("Dashboard");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 1036, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, 44, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout DashboardPaneLayout = new javax.swing.GroupLayout(DashboardPane);
        DashboardPane.setLayout(DashboardPaneLayout);
        DashboardPaneLayout.setHorizontalGroup(
            DashboardPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DashboardPaneLayout.createSequentialGroup()
                .addGap(85, 85, 85)
                .addGroup(DashboardPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(DashboardPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(DashboardPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(DashboardPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(DashboardPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DashboardPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(131, 131, 131)
                .addGroup(DashboardPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(DashboardPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DashboardPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(98, 98, 98))
            .addGroup(DashboardPaneLayout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        DashboardPaneLayout.setVerticalGroup(
            DashboardPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DashboardPaneLayout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addGroup(DashboardPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(DashboardPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(DashboardPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(DashboardPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(52, 52, 52)
                .addGroup(DashboardPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(DashboardPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DashboardPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DashboardPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        mainTabbedpane.addTab("Dashboard", DashboardPane);

        TimeTablePane.setBackground(new java.awt.Color(255, 255, 255));

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));

        timeTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Time", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        timeTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                timeTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(timeTable);

        TitlePanel.setBackground(new java.awt.Color(135, 82, 163));

        titleLabel.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(255, 255, 255));
        titleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titleLabel.setText("Time Table");

        javax.swing.GroupLayout TitlePanelLayout = new javax.swing.GroupLayout(TitlePanel);
        TitlePanel.setLayout(TitlePanelLayout);
        TitlePanelLayout.setHorizontalGroup(
            TitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(TitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(titleLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        TitlePanelLayout.setVerticalGroup(
            TitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, TitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(titleLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));

        jLabel1.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(135, 82, 163));
        jLabel1.setText("Time");

        jLabel19.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(135, 82, 163));
        jLabel19.setText("Monday");

        jLabel20.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(135, 82, 163));
        jLabel20.setText("Tuesday");

        jLabel21.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(135, 82, 163));
        jLabel21.setText("Wednesday");

        jLabel22.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(135, 82, 163));
        jLabel22.setText("Thursday");

        jLabel23.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(135, 82, 163));
        jLabel23.setText("Friday");

        jLabel24.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(135, 82, 163));
        jLabel24.setText("Saturday");

        timetxt.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));

        mondaytxt.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));

        tuesdaytxt.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));

        wednesdaytxt.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));

        fridaytxt.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));

        thursdaytxt.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));

        saturdaytxt.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));

        addTime.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        addTime.setForeground(new java.awt.Color(135, 82, 163));
        addTime.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Add.png"))); // NOI18N
        addTime.setText("Add Record");
        addTime.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addTimeActionPerformed(evt);
            }
        });

        updateTime.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        updateTime.setForeground(new java.awt.Color(135, 82, 163));
        updateTime.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Update.png"))); // NOI18N
        updateTime.setText("Update Record");
        updateTime.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateTimeActionPerformed(evt);
            }
        });

        deleteTime.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        deleteTime.setForeground(new java.awt.Color(135, 82, 163));
        deleteTime.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Delete.png"))); // NOI18N
        deleteTime.setText("Delete Record");
        deleteTime.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteTimeActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel21))
                .addGap(38, 38, 38)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(mondaytxt, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(timetxt, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tuesdaytxt, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(wednesdaytxt, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(106, 106, 106)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(saturdaytxt, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(jPanel13Layout.createSequentialGroup()
                            .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(thursdaytxt, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel13Layout.createSequentialGroup()
                            .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(fridaytxt, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 196, Short.MAX_VALUE)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(addTime, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(updateTime, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(deleteTime, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(38, 38, 38))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel22)
                            .addComponent(thursdaytxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(14, 14, 14))
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(timetxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel1))
                            .addComponent(addTime))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, Short.MAX_VALUE)
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(mondaytxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel19))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tuesdaytxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel20))
                        .addGap(34, 34, 34)
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(wednesdaytxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel21)))
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addComponent(updateTime)
                        .addGap(30, 30, 30)
                        .addComponent(deleteTime))
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(fridaytxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel23))
                        .addGap(28, 28, 28)
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel24)
                            .addComponent(saturdaytxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(19, 19, 19))
        );

        javax.swing.GroupLayout TimeTablePaneLayout = new javax.swing.GroupLayout(TimeTablePane);
        TimeTablePane.setLayout(TimeTablePaneLayout);
        TimeTablePaneLayout.setHorizontalGroup(
            TimeTablePaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(TitlePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(TimeTablePaneLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(TimeTablePaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1)
                    .addComponent(jPanel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        TimeTablePaneLayout.setVerticalGroup(
            TimeTablePaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(TimeTablePaneLayout.createSequentialGroup()
                .addComponent(TitlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 273, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        mainTabbedpane.addTab("TimeTable", TimeTablePane);

        TodPane.setBackground(new java.awt.Color(255, 255, 255));

        taskManagerPane.setBackground(new java.awt.Color(255, 255, 255));
        taskManagerPane.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        newTaskLabel.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        newTaskLabel.setForeground(new java.awt.Color(135, 82, 163));
        newTaskLabel.setText("New Task");

        newTaskTextBox.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));
        newTaskTextBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                newTaskTextBoxActionPerformed(evt);
            }
        });

        priorityLabel.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        priorityLabel.setForeground(new java.awt.Color(135, 82, 163));
        priorityLabel.setText("Priority");

        priorityTextBox.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));
        priorityTextBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                priorityTextBoxActionPerformed(evt);
            }
        });

        deleteTaskButton.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        deleteTaskButton.setForeground(new java.awt.Color(135, 82, 163));
        deleteTaskButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Delete.png"))); // NOI18N
        deleteTaskButton.setText("Delete Task");
        deleteTaskButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteTaskButtonActionPerformed(evt);
            }
        });

        addTaskButton.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        addTaskButton.setForeground(new java.awt.Color(135, 82, 163));
        addTaskButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Add.png"))); // NOI18N
        addTaskButton.setText("Add Task");
        addTaskButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addTaskButtonActionPerformed(evt);
            }
        });

        jLabel15.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(135, 82, 163));
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setText("Task Manager");

        javax.swing.GroupLayout taskManagerPaneLayout = new javax.swing.GroupLayout(taskManagerPane);
        taskManagerPane.setLayout(taskManagerPaneLayout);
        taskManagerPaneLayout.setHorizontalGroup(
            taskManagerPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(taskManagerPaneLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(taskManagerPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(taskManagerPaneLayout.createSequentialGroup()
                        .addGroup(taskManagerPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(newTaskLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 69, Short.MAX_VALUE)
                            .addComponent(priorityLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(taskManagerPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(newTaskTextBox, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(priorityTextBox, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(taskManagerPaneLayout.createSequentialGroup()
                        .addComponent(addTaskButton, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
                        .addComponent(deleteTaskButton)
                        .addGap(23, 23, 23))))
            .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        taskManagerPaneLayout.setVerticalGroup(
            taskManagerPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(taskManagerPaneLayout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 89, Short.MAX_VALUE)
                .addGroup(taskManagerPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(newTaskLabel)
                    .addComponent(newTaskTextBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addGroup(taskManagerPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(priorityLabel)
                    .addComponent(priorityTextBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(80, 80, 80)
                .addGroup(taskManagerPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addTaskButton, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(deleteTaskButton, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(120, 120, 120))
        );

        todoList.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "To Do List", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 14), new java.awt.Color(135, 82, 163))); // NOI18N
        jScrollPane2.setViewportView(todoList);

        jPanel5.setBackground(new java.awt.Color(135, 82, 163));

        titleLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        titleLabel1.setForeground(new java.awt.Color(255, 255, 255));
        titleLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titleLabel1.setText("To Do List");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(titleLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(titleLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout TodPaneLayout = new javax.swing.GroupLayout(TodPane);
        TodPane.setLayout(TodPaneLayout);
        TodPaneLayout.setHorizontalGroup(
            TodPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(TodPaneLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(taskManagerPane, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 554, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(34, Short.MAX_VALUE))
            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        TodPaneLayout.setVerticalGroup(
            TodPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(TodPaneLayout.createSequentialGroup()
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addGroup(TodPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(taskManagerPane, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 463, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(27, Short.MAX_VALUE))
        );

        mainTabbedpane.addTab("To Do List", TodPane);

        HealthFitnessPane.setBackground(new java.awt.Color(255, 255, 255));

        titleLabel2.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        titleLabel2.setForeground(new java.awt.Color(135, 82, 163));
        titleLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titleLabel2.setText("Health Record");

        jScrollPane3.setBackground(new java.awt.Color(255, 255, 255));

        healthTable.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        healthTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "height", "weight", "bloodp", "bmi", "remark"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        healthTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                healthTableMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(healthTable);

        healthPanel.setBackground(new java.awt.Color(255, 255, 255));
        healthPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Record Health", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 14), new java.awt.Color(135, 82, 163))); // NOI18N

        heightLabel.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        heightLabel.setForeground(new java.awt.Color(135, 82, 163));
        heightLabel.setText("Height");

        heightTextBox.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));
        heightTextBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                heightTextBoxActionPerformed(evt);
            }
        });

        weightLabel.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        weightLabel.setForeground(new java.awt.Color(135, 82, 163));
        weightLabel.setText("Weight");

        bloodPressureTextBox.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));
        bloodPressureTextBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bloodPressureTextBoxActionPerformed(evt);
            }
        });

        bloodPressureLabel.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        bloodPressureLabel.setForeground(new java.awt.Color(135, 82, 163));
        bloodPressureLabel.setText("Blood Pressure");

        bmiLabel.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        bmiLabel.setForeground(new java.awt.Color(135, 82, 163));
        bmiLabel.setText("BMI");

        remarksLabel.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        remarksLabel.setForeground(new java.awt.Color(135, 82, 163));
        remarksLabel.setText("Remarks");

        remarks.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));

        jLabel3.setText("cms");

        jLabel4.setText("kg");

        jLabel5.setText("mmHg");

        addRecordButton.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        addRecordButton.setForeground(new java.awt.Color(135, 82, 163));
        addRecordButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Add.png"))); // NOI18N
        addRecordButton.setText("Add Record");
        addRecordButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addRecordButtonActionPerformed(evt);
            }
        });

        deleteButton.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        deleteButton.setForeground(new java.awt.Color(135, 82, 163));
        deleteButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Delete.png"))); // NOI18N
        deleteButton.setText("Delete Record");
        deleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteButtonActionPerformed(evt);
            }
        });

        bmi.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        bmi.setForeground(new java.awt.Color(204, 204, 204));
        bmi.setText("Enter Details To calculate");
        bmi.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));

        weightTextBox.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));
        weightTextBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                weightTextBoxActionPerformed(evt);
            }
        });

        UpdateHealthRecord.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        UpdateHealthRecord.setForeground(new java.awt.Color(135, 82, 163));
        UpdateHealthRecord.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Update.png"))); // NOI18N
        UpdateHealthRecord.setText("Update Record");
        UpdateHealthRecord.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdateHealthRecordActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout healthPanelLayout = new javax.swing.GroupLayout(healthPanel);
        healthPanel.setLayout(healthPanelLayout);
        healthPanelLayout.setHorizontalGroup(
            healthPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(healthPanelLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(healthPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(healthPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(healthPanelLayout.createSequentialGroup()
                            .addComponent(weightLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(weightTextBox, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(healthPanelLayout.createSequentialGroup()
                            .addComponent(heightLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(61, 61, 61)
                            .addComponent(heightTextBox, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(healthPanelLayout.createSequentialGroup()
                        .addComponent(bloodPressureLabel)
                        .addGap(18, 18, 18)
                        .addComponent(bloodPressureTextBox, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(healthPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(jLabel3)
                    .addComponent(jLabel5))
                .addGap(120, 120, 120)
                .addGroup(healthPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(remarksLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bmiLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(healthPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(remarks, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bmi))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 128, Short.MAX_VALUE)
                .addGroup(healthPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(UpdateHealthRecord, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(addRecordButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(deleteButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18))
        );
        healthPanelLayout.setVerticalGroup(
            healthPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(healthPanelLayout.createSequentialGroup()
                .addGroup(healthPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(healthPanelLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(healthPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(heightLabel)
                            .addComponent(heightTextBox, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)))
                    .addComponent(addRecordButton))
                .addGroup(healthPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, healthPanelLayout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addComponent(UpdateHealthRecord, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(deleteButton)
                        .addContainerGap())
                    .addGroup(healthPanelLayout.createSequentialGroup()
                        .addGroup(healthPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(bmiLabel)
                            .addComponent(bmi, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(healthPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(weightLabel)
                            .addComponent(jLabel4)
                            .addComponent(weightTextBox, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(healthPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, healthPanelLayout.createSequentialGroup()
                                .addComponent(remarks, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(55, 55, 55))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, healthPanelLayout.createSequentialGroup()
                                .addGroup(healthPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(bloodPressureLabel)
                                    .addComponent(bloodPressureTextBox, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel5))
                                .addGap(32, 32, 32))
                            .addGroup(healthPanelLayout.createSequentialGroup()
                                .addComponent(remarksLabel)
                                .addContainerGap())))))
        );

        jPanel6.setBackground(new java.awt.Color(135, 82, 163));

        titleLabel3.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        titleLabel3.setForeground(new java.awt.Color(255, 255, 255));
        titleLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titleLabel3.setText("Heath & Fitness");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(titleLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(titleLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout HealthFitnessPaneLayout = new javax.swing.GroupLayout(HealthFitnessPane);
        HealthFitnessPane.setLayout(HealthFitnessPaneLayout);
        HealthFitnessPaneLayout.setHorizontalGroup(
            HealthFitnessPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(HealthFitnessPaneLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(titleLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(851, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, HealthFitnessPaneLayout.createSequentialGroup()
                .addGap(0, 22, Short.MAX_VALUE)
                .addGroup(HealthFitnessPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane3)
                    .addComponent(healthPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(22, Short.MAX_VALUE))
            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        HealthFitnessPaneLayout.setVerticalGroup(
            HealthFitnessPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(HealthFitnessPaneLayout.createSequentialGroup()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(titleLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(healthPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        mainTabbedpane.addTab("Health and Fitness", HealthFitnessPane);

        FinancePane.setBackground(new java.awt.Color(255, 255, 255));

        titleLabel4.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        titleLabel4.setForeground(new java.awt.Color(135, 82, 163));
        titleLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titleLabel4.setText("Expense Record");

        financeTable.setAutoCreateRowSorter(true);
        financeTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Date", "Description", "Expenses"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Float.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        financeTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                financeTableMouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(financeTable);

        transactionPane.setBackground(new java.awt.Color(255, 255, 255));
        transactionPane.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Record Your Transcitions", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 14), new java.awt.Color(135, 82, 163))); // NOI18N

        descLabel.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        descLabel.setForeground(new java.awt.Color(135, 82, 163));
        descLabel.setText("Date");

        jLabel6.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(135, 82, 163));
        jLabel6.setText("Expenses");

        jLabel13.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(135, 82, 163));
        jLabel13.setText("Description");

        descriptionTextField.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));
        descriptionTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                descriptionTextFieldActionPerformed(evt);
            }
        });

        dateChooser.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));

        ExpenseField.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));

        updateFinance.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        updateFinance.setForeground(new java.awt.Color(135, 82, 163));
        updateFinance.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Update.png"))); // NOI18N
        updateFinance.setText("Update Record");
        updateFinance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateFinanceActionPerformed(evt);
            }
        });

        deleteFinanaceButton.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        deleteFinanaceButton.setForeground(new java.awt.Color(135, 82, 163));
        deleteFinanaceButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Delete.png"))); // NOI18N
        deleteFinanaceButton.setText("Delete Record");
        deleteFinanaceButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteFinanaceButtonActionPerformed(evt);
            }
        });

        addFinanceButton.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        addFinanceButton.setForeground(new java.awt.Color(135, 82, 163));
        addFinanceButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Add.png"))); // NOI18N
        addFinanceButton.setText("Add Record");
        addFinanceButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addFinanceButtonActionPerformed(evt);
            }
        });

        jLabel16.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(135, 82, 163));
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setText("Total Expenses :");

        javax.swing.GroupLayout transactionPaneLayout = new javax.swing.GroupLayout(transactionPane);
        transactionPane.setLayout(transactionPaneLayout);
        transactionPaneLayout.setHorizontalGroup(
            transactionPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(transactionPaneLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(descLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(dateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(descriptionTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ExpenseField, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, transactionPaneLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(addFinanceButton)
                .addGap(18, 18, 18)
                .addComponent(updateFinance)
                .addGap(18, 18, 18)
                .addComponent(deleteFinanaceButton)
                .addGap(263, 263, 263))
            .addGroup(transactionPaneLayout.createSequentialGroup()
                .addGap(387, 387, 387)
                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TotalExpense, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(318, 318, 318))
        );
        transactionPaneLayout.setVerticalGroup(
            transactionPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(transactionPaneLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(transactionPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(transactionPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(descriptionTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(ExpenseField, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(transactionPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(descLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(dateChooser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(52, 52, 52)
                .addGroup(transactionPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addFinanceButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(updateFinance, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(deleteFinanaceButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(transactionPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TotalExpense, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel9.setBackground(new java.awt.Color(135, 82, 163));

        jLabel17.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel17.setText("Finance Manager");

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, 38, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout FinancePaneLayout = new javax.swing.GroupLayout(FinancePane);
        FinancePane.setLayout(FinancePaneLayout);
        FinancePaneLayout.setHorizontalGroup(
            FinancePaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(FinancePaneLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(FinancePaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 1004, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(transactionPane, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(23, Short.MAX_VALUE))
            .addGroup(FinancePaneLayout.createSequentialGroup()
                .addComponent(titleLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        FinancePaneLayout.setVerticalGroup(
            FinancePaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FinancePaneLayout.createSequentialGroup()
                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(titleLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(transactionPane, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        mainTabbedpane.addTab("Finance Pane", FinancePane);

        NotesPane.setBackground(new java.awt.Color(255, 255, 255));

        jScrollPane6.setBackground(new java.awt.Color(255, 255, 255));

        notesTextArea.setColumns(20);
        notesTextArea.setRows(5);
        notesTextArea.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Note Description\n", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 14), new java.awt.Color(135, 82, 163))); // NOI18N
        jScrollPane6.setViewportView(notesTextArea);

        notesList.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "All Notes", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 14), new java.awt.Color(135, 82, 163))); // NOI18N
        notesList.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                notesListMouseClicked(evt);
            }
        });
        jScrollPane5.setViewportView(notesList);

        addNoteButton.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        addNoteButton.setForeground(new java.awt.Color(135, 82, 163));
        addNoteButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Add.png"))); // NOI18N
        addNoteButton.setText("Add Note");
        addNoteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addNoteButtonActionPerformed(evt);
            }
        });

        deleteNoteButton.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        deleteNoteButton.setForeground(new java.awt.Color(135, 82, 163));
        deleteNoteButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Delete.png"))); // NOI18N
        deleteNoteButton.setText("Delete Note");
        deleteNoteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteNoteButtonActionPerformed(evt);
            }
        });

        updateNoteButton.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        updateNoteButton.setForeground(new java.awt.Color(135, 82, 163));
        updateNoteButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Update.png"))); // NOI18N
        updateNoteButton.setText("Update Note");
        updateNoteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateNoteButtonActionPerformed(evt);
            }
        });

        jPanel10.setBackground(new java.awt.Color(135, 82, 163));

        jLabel18.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(255, 255, 255));
        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel18.setText("Take Notes");

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, 39, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout NotesPaneLayout = new javax.swing.GroupLayout(NotesPane);
        NotesPane.setLayout(NotesPaneLayout);
        NotesPaneLayout.setHorizontalGroup(
            NotesPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NotesPaneLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 368, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NotesPaneLayout.createSequentialGroup()
                .addGap(154, 154, 154)
                .addComponent(addNoteButton, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(updateNoteButton, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(deleteNoteButton, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(139, Short.MAX_VALUE))
            .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        NotesPaneLayout.setVerticalGroup(
            NotesPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(NotesPaneLayout.createSequentialGroup()
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addGroup(NotesPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 347, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 347, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addGroup(NotesPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addNoteButton)
                    .addComponent(updateNoteButton)
                    .addComponent(deleteNoteButton))
                .addContainerGap(60, Short.MAX_VALUE))
        );

        mainTabbedpane.addTab("Notes Pane", NotesPane);

        DocumentPane.setBackground(new java.awt.Color(255, 255, 255));

        titleLabel8.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        titleLabel8.setForeground(new java.awt.Color(135, 82, 163));
        titleLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titleLabel8.setText("List of Documents");

        jScrollPane7.setBackground(new java.awt.Color(255, 255, 255));

        jScrollPane7.setViewportView(documentList);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Document Editor", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 14), new java.awt.Color(135, 82, 163))); // NOI18N

        addDocButton.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        addDocButton.setForeground(new java.awt.Color(135, 82, 163));
        addDocButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Add.png"))); // NOI18N
        addDocButton.setText("Upload Document");
        addDocButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addDocButtonActionPerformed(evt);
            }
        });

        deleteDocButton.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        deleteDocButton.setForeground(new java.awt.Color(135, 82, 163));
        deleteDocButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Delete.png"))); // NOI18N
        deleteDocButton.setText("Delete Document");
        deleteDocButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteDocButtonActionPerformed(evt);
            }
        });

        openDocButton.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        openDocButton.setForeground(new java.awt.Color(135, 82, 163));
        openDocButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Open.png"))); // NOI18N
        openDocButton.setText("Open Document");
        openDocButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                openDocButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(addDocButton, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 48, Short.MAX_VALUE)
                .addComponent(deleteDocButton, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(70, 70, 70)
                .addComponent(openDocButton, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(60, 60, 60))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addDocButton)
                    .addComponent(deleteDocButton)
                    .addComponent(openDocButton))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        jPanel12.setBackground(new java.awt.Color(135, 82, 163));

        jLabel2.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Document Drive");

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 39, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout DocumentPaneLayout = new javax.swing.GroupLayout(DocumentPane);
        DocumentPane.setLayout(DocumentPaneLayout);
        DocumentPaneLayout.setHorizontalGroup(
            DocumentPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DocumentPaneLayout.createSequentialGroup()
                .addGroup(DocumentPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(DocumentPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(DocumentPaneLayout.createSequentialGroup()
                            .addGap(44, 44, 44)
                            .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 966, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(DocumentPaneLayout.createSequentialGroup()
                            .addContainerGap()
                            .addComponent(titleLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(39, Short.MAX_VALUE))
            .addComponent(jPanel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        DocumentPaneLayout.setVerticalGroup(
            DocumentPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DocumentPaneLayout.createSequentialGroup()
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(titleLabel8)
                .addGap(17, 17, 17)
                .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 291, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        mainTabbedpane.addTab("Document Pane", DocumentPane);

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainTabbedpane, javax.swing.GroupLayout.PREFERRED_SIZE, 1049, Short.MAX_VALUE)
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainTabbedpane, javax.swing.GroupLayout.PREFERRED_SIZE, 593, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        headerPanel.setBackground(new java.awt.Color(255, 255, 255));
        headerPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 82, 163)));
        headerPanel.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                headerPanelMouseDragged(evt);
            }
        });

        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/RedCross.png"))); // NOI18N
        jButton2.setContentAreaFilled(false);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout headerPanelLayout = new javax.swing.GroupLayout(headerPanel);
        headerPanel.setLayout(headerPanelLayout);
        headerPanelLayout.setHorizontalGroup(
            headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, headerPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        headerPanelLayout.setVerticalGroup(
            headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout OuterPanelLayout = new javax.swing.GroupLayout(OuterPanel);
        OuterPanel.setLayout(OuterPanelLayout);
        OuterPanelLayout.setHorizontalGroup(
            OuterPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(OuterPanelLayout.createSequentialGroup()
                .addComponent(leftPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(OuterPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(headerPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(10, Short.MAX_VALUE))
        );
        OuterPanelLayout.setVerticalGroup(
            OuterPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(OuterPanelLayout.createSequentialGroup()
                .addGroup(OuterPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(OuterPanelLayout.createSequentialGroup()
                        .addComponent(headerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(leftPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(OuterPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(OuterPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
       System.exit(0);
    }//GEN-LAST:event_jButton2ActionPerformed

    private void headerPanelMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_headerPanelMouseDragged
        int x= evt.getXOnScreen();
        int y = evt.getYOnScreen();
        setLocation(x,y);
    }//GEN-LAST:event_headerPanelMouseDragged

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        this.setVisible(false);
        SignIn sig = new SignIn();
        sig.setVisible(true);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void newTaskTextBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_newTaskTextBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_newTaskTextBoxActionPerformed

    private void priorityTextBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_priorityTextBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_priorityTextBoxActionPerformed

    private void heightTextBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_heightTextBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_heightTextBoxActionPerformed

    private void bloodPressureTextBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bloodPressureTextBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bloodPressureTextBoxActionPerformed

    private void descriptionTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_descriptionTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_descriptionTextFieldActionPerformed

    private void deleteDocButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteDocButtonActionPerformed
        // TODO add your handling code here:
           String fileName = documentList.getSelectedValue();
        try {
            String sql2 = "delete from document_project where docname = ? and username = ?";
            Class.forName("oracle.jdbc.driver.OracleDriver");  
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            
            PreparedStatement pst=connection.prepareStatement(sql2);
            pst.setString(1, fileName);
            pst.setString(2, globalusername);
            int i = pst.executeUpdate();
            if(i !=0){
                
               JOptionPane.showMessageDialog(rootPane, " Docuemt deleted Succesfully!", "Information",JOptionPane.INFORMATION_MESSAGE);
            getDocumentModel();   
            }
               else{
                   JOptionPane.showMessageDialog(rootPane, "Failed to delete Document. Please try again later.", "Error",JOptionPane.ERROR_MESSAGE);
               } 
            
            
        }
        catch (SQLException ex) {
            java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        catch(ClassNotFoundException ex){
            java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_deleteDocButtonActionPerformed

    private void openDocButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_openDocButtonActionPerformed
       String fileName = documentList.getSelectedValue(); // Assuming documentList is your JList
        
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection connection = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "system");
            if (connection != null)
                System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");

            String sql2 = "SELECT doc FROM document_project WHERE docname=? AND username=?";
            PreparedStatement pst = connection.prepareStatement(sql2);
            pst.setString(1, fileName);
            pst.setString(2, globalusername);

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                // Retrieve the BLOB data as an InputStream
                InputStream inputStream = rs.getBinaryStream("doc");

                // Write the BLOB data to a temporary file
                File tempFile = File.createTempFile("temp", ".pdf"); // Change extension as per your file type
                FileOutputStream outputStream = new FileOutputStream(tempFile);

                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    outputStream.write(buffer, 0, bytesRead);
                }

                // Close the streams
                outputStream.close();
                inputStream.close();

                // Open the file with the default application
                Desktop.getDesktop().open(tempFile);
            } else {
                System.out.println("No document found with the specified name.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } 
    }//GEN-LAST:event_openDocButtonActionPerformed

    private void weightTextBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_weightTextBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_weightTextBoxActionPerformed

    private void updateFinanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateFinanceActionPerformed
         int selectedRow = financeTable.getSelectedRow();
             
             SimpleDateFormat sdf= new SimpleDateFormat("yyyy-MM-dd");
        String dateString=sdf.format(dateChooser.getDate());
         
       
            
        try {
           Class.forName("oracle.jdbc.driver.OracleDriver");  
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            
                Date dof =  (Date) financeTable.getValueAt(selectedRow,0);
            // Convert the java.util.Date object to a java.sql.Date object
            java.sql.Date sqlDate = new java.sql.Date(dof.getTime());
                String  description = descriptionTextField.getText();
                int expense = Integer.parseInt(ExpenseField.getText());
                String delete = "Update finance_project set dof = ?,description = ?,expenses = ? where username = ?";
               PreparedStatement pre1 = connection.prepareStatement(delete);
               pre1.setDate(1,sqlDate);
               pre1.setString(2, description);
               pre1.setInt(3,expense);
               pre1.setString(4,globalusername);
               int deleted = pre1.executeUpdate();
               if(deleted !=0){
                   financeTable.setValueAt(dof,selectedRow, 0);
                     financeTable.setValueAt(description,selectedRow,1);
                       financeTable.setValueAt(expense,selectedRow, 2);
                       
               JOptionPane.showMessageDialog(rootPane, "Record Updated Succesfully!", "Information",JOptionPane.INFORMATION_MESSAGE);
                CalculateTotalExpense();
               }
               else{
                   JOptionPane.showMessageDialog(rootPane, "Failed to delete record. Please try again later.", "Error",JOptionPane.ERROR_MESSAGE);
               }
                  descriptionTextField.setText(" ");
            ExpenseField.setText(" ");
             
        } catch (ClassNotFoundException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        } catch (SQLException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        }
    }//GEN-LAST:event_updateFinanceActionPerformed

    private void deleteFinanaceButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteFinanaceButtonActionPerformed
             int selectedRow = financeTable.getSelectedRow();
             
             SimpleDateFormat sdf= new SimpleDateFormat("yyyy-MM-dd");
        String dateString=sdf.format(dateChooser.getDate());
         
       
            
        try {
           Class.forName("oracle.jdbc.driver.OracleDriver");  
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            
                Date dof =  (Date) financeTable.getValueAt(selectedRow,0);
            // Convert the java.util.Date object to a java.sql.Date object
            java.sql.Date sqlDate = new java.sql.Date(dof.getTime());
                String  description = (String) financeTable.getValueAt(selectedRow,1);           
               String delete = "Delete from finance_project where dof = ? and description = ? and username = ?";
               PreparedStatement pre1 = connection.prepareStatement(delete);
               pre1.setDate(1,sqlDate);
               pre1.setString(2, description);
               pre1.setString(3,globalusername);
               int deleted = pre1.executeUpdate();
               if(deleted !=0){
                   financeTableModel.removeRow(selectedRow);
               JOptionPane.showMessageDialog(rootPane, "Record Deleted Succesfully!", "Information",JOptionPane.INFORMATION_MESSAGE);
                CalculateTotalExpense();
               }
               else{
                   JOptionPane.showMessageDialog(rootPane, "Failed to delete record. Please try again later.", "Error",JOptionPane.ERROR_MESSAGE);
               }
                descriptionTextField.setText(" ");
            ExpenseField.setText(" ");
        } catch (ClassNotFoundException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        } catch (SQLException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        }
    }//GEN-LAST:event_deleteFinanaceButtonActionPerformed

    private void addFinanceButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addFinanceButtonActionPerformed
        // TODO add your handling code here:
        SimpleDateFormat sdf= new SimpleDateFormat("yyyy-MM-dd");
        String dateString=sdf.format(dateChooser.getDate());
         java.util.Date utilDate = null;
        try {
            utilDate = sdf.parse(dateString);
        } catch (ParseException ex) {
            java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
            // Convert the java.util.Date object to a java.sql.Date object
            java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
       
        String description = descriptionTextField.getText();
        int amount = Integer.parseInt(ExpenseField.getText());
        
try{
            Class.forName("oracle.jdbc.driver.OracleDriver");  
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            
               String insert = "insert into finance_project values(?,?,?,?)";
               PreparedStatement pre1 = connection.prepareStatement(insert);
               pre1.setDate(1, sqlDate);
               pre1.setString(2,description);
               pre1.setInt(3,amount);
                pre1.setString(4,globalusername);
               int inserted = pre1.executeUpdate();
               if(inserted !=0){
               JOptionPane.showMessageDialog(rootPane, "Record inserted Succesfully!", "Information",JOptionPane.INFORMATION_MESSAGE);
               CalculateTotalExpense();
               }
               else{
                   JOptionPane.showMessageDialog(rootPane, "Failed to insert record. Please try again later.", "Error",JOptionPane.ERROR_MESSAGE);
               }
            getFinanceModel();
            descriptionTextField.setText(" ");
            ExpenseField.setText(" ");
        } catch (ClassNotFoundException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        } catch (SQLException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        }
    }//GEN-LAST:event_addFinanceButtonActionPerformed

    private void timetableButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_timetableButtonActionPerformed
       mainTabbedpane.setSelectedIndex(1);
    }//GEN-LAST:event_timetableButtonActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
mainTabbedpane.setSelectedIndex(2);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed
mainTabbedpane.setSelectedIndex(3);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton12ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
mainTabbedpane.setSelectedIndex(4);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton9ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
mainTabbedpane.setSelectedIndex(5);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
mainTabbedpane.setSelectedIndex(6);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton11ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
       
        this.setVisible(false);
        UserProfile obj = new UserProfile();
        obj.setUserProfileInfo(globalusername, password);
        obj.setVisible(true);
        
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
      
        mainTabbedpane.setSelectedIndex(0);
    }//GEN-LAST:event_jButton3ActionPerformed

    
    private void addTaskButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addTaskButtonActionPerformed
        // TODO add your handling code here:
        String description = newTaskTextBox.getText();
        int priority = Integer.parseInt(priorityTextBox.getText());
        try {
           Class.forName("oracle.jdbc.driver.OracleDriver");  
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            
               String insert = "Insert into todo_project values(?,?,?)";
               PreparedStatement pre1 = connection.prepareStatement(insert);
               pre1.setString(1, getCurrentDate()+" : "+description);
               pre1.setInt(2,priority);
               pre1.setString(3, globalusername);
               int inserted = pre1.executeUpdate();
               if(inserted !=0){
               JOptionPane.showMessageDialog(rootPane, "Record Added Succesfully!", "Information",JOptionPane.INFORMATION_MESSAGE);
               }
               else{
                   JOptionPane.showMessageDialog(rootPane, "Failed to add record. Please try again later.", "Error",JOptionPane.ERROR_MESSAGE);
               }
               getToDoModel();
               newTaskTextBox.setText(" ");
               priorityTextBox.setText(" ");
        } catch (ClassNotFoundException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        } catch (SQLException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        }
    }//GEN-LAST:event_addTaskButtonActionPerformed

    private void deleteTaskButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteTaskButtonActionPerformed
        // TODO add your handling code here:
        String description = todoList.getSelectedValue();
        try {
           Class.forName("oracle.jdbc.driver.OracleDriver");  
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            
               String deleted = "Delete from todo_project where description = ? and username = ?";
               PreparedStatement pre1 = connection.prepareStatement(deleted);
               pre1.setString(1, description);
               pre1.setString(2, globalusername);
               int inserted = pre1.executeUpdate();
               if(inserted !=0){
               JOptionPane.showMessageDialog(rootPane, "Record Deleted Succesfully!", "Information",JOptionPane.INFORMATION_MESSAGE);
               }
               else{
                   JOptionPane.showMessageDialog(rootPane, "Failed to delete record. Please try again later.", "Error",JOptionPane.ERROR_MESSAGE);
               } getToDoModel();
        } catch (ClassNotFoundException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        } catch (SQLException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        }
        
    }//GEN-LAST:event_deleteTaskButtonActionPerformed

    private void addRecordButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addRecordButtonActionPerformed
        // TODO add your handling code here:
        Float height = Float.parseFloat(heightTextBox.getText());
        Float weight = Float.parseFloat(weightTextBox.getText());
        Float bloodpressure = Float.parseFloat(bloodPressureTextBox.getText());
        height /= 100;
        // Calculate BMI
        float bmif = weight / (height * height);
        bmi.setText(String.valueOf(bmif));
        String remark;
        if (bmif < 18.5) {
            remark ="Underweight";
        } else if (bmif >= 18.5 && bmif <= 24.9) {
            remark= "Normal weight";
        } else if (bmif >= 25.0 && bmif <= 29.9) {
            remark = "Overweight";
        } else {
            remark ="Obeese";
        }
        remarks.setText(remark);
try{
            Class.forName("oracle.jdbc.driver.OracleDriver");  
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            
               String insert = "Insert into health_project values(?,?,?,?,?,?)";
               PreparedStatement pre1 = connection.prepareStatement(insert);
               pre1.setFloat(1, height);
               pre1.setFloat(2, weight);
               pre1.setFloat(3, bloodpressure);
               pre1.setFloat(4, bmif);
               pre1.setString(5,remark);
               pre1.setString(6,globalusername);
               int inserted = pre1.executeUpdate();
               if(inserted !=0){
               JOptionPane.showMessageDialog(rootPane, "Record inserted Succesfully!", "Information",JOptionPane.INFORMATION_MESSAGE);
               }
               else{
                   JOptionPane.showMessageDialog(rootPane, "Failed to insert record. Please try again later.", "Error",JOptionPane.ERROR_MESSAGE);
               }
             getHealthModel();
             heightTextBox.setText(" ");
             weightTextBox.setText(" ");
             bloodPressureTextBox.setText(" ");
        } catch (ClassNotFoundException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        } catch (SQLException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        }
        
        
        
    }//GEN-LAST:event_addRecordButtonActionPerformed

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
       
        int deleteRows = healthTable.getSelectedRow();
        try {
           Class.forName("oracle.jdbc.driver.OracleDriver");  
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            
            float height = Float.parseFloat(healthTable.getValueAt(deleteRows,0).toString());
            float weight = Float.parseFloat(healthTable.getValueAt(deleteRows,1).toString());           
               String delete = "Delete from health_project where height = ? and weight = ? and username = ?";
               PreparedStatement pre1 = connection.prepareStatement(delete);
               pre1.setFloat(1,height);
               pre1.setFloat(2, weight);
               pre1.setString(3,globalusername);
               int deleted = pre1.executeUpdate();
               if(deleted !=0){
                   healthTableModel.removeRow(deleteRows);
               JOptionPane.showMessageDialog(rootPane, "Record Deleted Succesfully!", "Information",JOptionPane.INFORMATION_MESSAGE);
               }
               else{
                   JOptionPane.showMessageDialog(rootPane, "Failed to delete record. Please try again later.!", "Error",JOptionPane.ERROR_MESSAGE);
               }
                heightTextBox.setText(" ");
             weightTextBox.setText(" ");
             bloodPressureTextBox.setText(" ");
             
        } catch (ClassNotFoundException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        } catch (SQLException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        }
    }//GEN-LAST:event_deleteButtonActionPerformed

    private void UpdateHealthRecordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateHealthRecordActionPerformed
         int selectedRow = healthTable.getSelectedRow();
        try {
           Class.forName("oracle.jdbc.driver.OracleDriver");  
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            
                
                 
                  float height1 = Float.parseFloat(heightTextBox.getText());
                    float weight1 =Float.parseFloat(weightTextBox.getText());
                     float bloodpressure =Float.parseFloat(bloodPressureTextBox.getText());
                    float newBmi =  Float.parseFloat(bmi.getText());
                   String newRemark = remarks.getText();
        
               String update = "update health_project set height = ? , weight = ? , bloodp = ? , bmi = ? ,remarks = ? where username = ?";
               PreparedStatement pre1 = connection.prepareStatement(update);
               pre1.setFloat(1,height1);
               pre1.setFloat(2, weight1);
               pre1.setFloat(3, bloodpressure);
               pre1.setFloat(4,newBmi);
               pre1.setString(5,newRemark);
               pre1.setString(6,globalusername);
               
               int updated = pre1.executeUpdate();
               if(updated !=0){
                    healthTable.setValueAt(height1, selectedRow, 0);
                     healthTable.setValueAt(weight1, selectedRow, 1);
                     healthTable.setValueAt(bloodpressure, selectedRow, 2);
                     healthTable.setValueAt(newBmi, selectedRow, 3);
                    healthTable.setValueAt(newRemark, selectedRow, 4);
               JOptionPane.showMessageDialog(rootPane, "Record updated Succesfully!", "Information",JOptionPane.INFORMATION_MESSAGE);
               }
               else{
                   JOptionPane.showMessageDialog(rootPane, "Failed to update record. Please try again later.", "Error",JOptionPane.ERROR_MESSAGE);
               }
               heightTextBox.setText(" ");
             weightTextBox.setText(" ");
             bloodPressureTextBox.setText(" ");
             
        } catch (ClassNotFoundException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        } catch (SQLException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        }
    }//GEN-LAST:event_UpdateHealthRecordActionPerformed

    private void addNoteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addNoteButtonActionPerformed
         
        String description = notesTextArea.getText();
       
        try {
           Class.forName("oracle.jdbc.driver.OracleDriver");  
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            
               String insert = "Insert into notes_project (description,username)values(?,?)";
               PreparedStatement pre1 = connection.prepareStatement(insert);
               pre1.setString(1, getCurrentDate()+" :\n "+description);
               pre1.setString(2, globalusername);
               int inserted = pre1.executeUpdate();
               if(inserted !=0){
               JOptionPane.showMessageDialog(rootPane, "Record Added Succesfully!", "Information",JOptionPane.INFORMATION_MESSAGE);
               notesTextArea.setText("");
               }
               else{
                   JOptionPane.showMessageDialog(rootPane, "Failed to add record. Please try again later.", "Error",JOptionPane.ERROR_MESSAGE);
               }
               getNoteModel();
               notesTextArea.setText(" ");
             
        } catch (ClassNotFoundException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        } catch (SQLException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        }
    }//GEN-LAST:event_addNoteButtonActionPerformed

    private void updateNoteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateNoteButtonActionPerformed
        String note = notesTextArea.getText();
        try {
           Class.forName("oracle.jdbc.driver.OracleDriver");  
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            
                String value = notesList.getSelectedValue();
                String select = "Select note_id from notes_project where description = ? and username=?";
                PreparedStatement ups = connection.prepareStatement(select);
                ups.setString(1,value);
                ups.setString(2, globalusername);
                ResultSet rs=ups.executeQuery();
                int id;
                if(rs.next()){
                id = rs.getInt("note_id");
                }
                else{
                id = 0;
                }
                System.out.println(id);
                String insert = "update notes_project set description = ? where note_id = ? and username = ?";
               PreparedStatement pre1 = connection.prepareStatement(insert);
               pre1.setString(1, getCurrentDate()+" :\n "+note);
               pre1.setInt(2, id);
               pre1.setString(3, globalusername);
               int inserted = pre1.executeUpdate();
               if(inserted !=0){
               JOptionPane.showMessageDialog(rootPane, "Note updated Succesfully!", "Information",JOptionPane.INFORMATION_MESSAGE);
               notesTextArea.setText("");
               }
               else{
                   JOptionPane.showMessageDialog(rootPane, "Failed to update note. Please try again later.", "Error",JOptionPane.ERROR_MESSAGE);
               }
               getNoteModel();
                 notesTextArea.setText(" ");
             
        } catch (ClassNotFoundException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        } catch (SQLException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        }
        
    }//GEN-LAST:event_updateNoteButtonActionPerformed

    private void deleteNoteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteNoteButtonActionPerformed
         String description = notesList.getSelectedValue();
        try {
           Class.forName("oracle.jdbc.driver.OracleDriver");  
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            
               String delete = "Delete from notes_project where description = ? and username = ?";
               PreparedStatement pre1 = connection.prepareStatement(delete);
               pre1.setString(1, description);
               pre1.setString(2, globalusername);
               int deleted = pre1.executeUpdate();
               if(deleted !=0){
                   int selectedIndex = notesList.getSelectedIndex();
                   NoteListModel.removeElementAt(selectedIndex);
               JOptionPane.showMessageDialog(rootPane, "Record Deleted Succesfully!", "Information",JOptionPane.INFORMATION_MESSAGE);
               }
               else{
                   JOptionPane.showMessageDialog(rootPane, "Failed to delete record. Please try again later.", "Error",JOptionPane.ERROR_MESSAGE);
               } 
                 notesTextArea.setText(" ");
        } catch (ClassNotFoundException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        } catch (SQLException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        }
    }//GEN-LAST:event_deleteNoteButtonActionPerformed

    private void financeTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_financeTableMouseClicked
         int selectedIndex = financeTable.getSelectedRow();
         
           Date date =  (Date) financeTable.getValueAt(selectedIndex,0 );
              String description  =  (String) financeTable.getValueAt(selectedIndex,1 );
              int amount =(int) financeTable.getValueAt(selectedIndex,2 );
                 
                 dateChooser.setDate(date);
                 descriptionTextField.setText(description);
                 ExpenseField.setText(String.valueOf(amount));
                 
                 
    }//GEN-LAST:event_financeTableMouseClicked

    private void notesListMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_notesListMouseClicked
        // TODO add your handling code here:
        String selectedItem = notesList.getSelectedValue();
        notesTextArea.setText(selectedItem);
        
    }//GEN-LAST:event_notesListMouseClicked

    private void addDocButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addDocButtonActionPerformed
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        chooser.setAcceptAllFileFilterUsed(false);
        FileNameExtensionFilter filter = new FileNameExtensionFilter("PDF Files", "pdf");
        chooser.setFileFilter(filter);
        chooser.showOpenDialog(rootPane);
       File file =  chooser.getSelectedFile();
       String path = file.getPath();
       String fileName = file.getName();
        try {
            String sql2 = "insert into document_project values(?,?,?)";
            Class.forName("oracle.jdbc.driver.OracleDriver");  
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            FileInputStream inputFile = new FileInputStream(path);
            PreparedStatement pst=connection.prepareStatement(sql2);
            pst.setBinaryStream(1, inputFile);
              pst.setString(2,fileName);
            pst.setString(3, globalusername);
            int i = pst.executeUpdate();
            if(i !=0){
               JOptionPane.showMessageDialog(rootPane, "Upload Docuemt Succesfully!", "Information",JOptionPane.INFORMATION_MESSAGE);
            getDocumentModel();   
            }
               else{
                   JOptionPane.showMessageDialog(rootPane, "Failed to Upload Document. Please try again later.", "Error",JOptionPane.ERROR_MESSAGE);
               } 
            
            
        } catch (FileNotFoundException ex) {
            java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        catch (SQLException ex) {
            java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        catch(ClassNotFoundException ex){
            java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_addDocButtonActionPerformed

    private void healthTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_healthTableMouseClicked
      int selectedRow = healthTable.getSelectedRow();
        try {
           Class.forName("oracle.jdbc.driver.OracleDriver");  
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            
                 float height = (float) healthTable.getValueAt(selectedRow,0);
                float weight = (float) healthTable.getValueAt(selectedRow,1);
                float bloodp = (float) healthTable.getValueAt(selectedRow,2);
                float bmi1= (float) healthTable.getValueAt(selectedRow,3);
                String remark = (String) healthTable.getValueAt(selectedRow,4);
                
                
               heightTextBox.setText(String.valueOf(height));
              weightTextBox.setText(String.valueOf(weight));
             bloodPressureTextBox.setText(String.valueOf(bloodp));
                 bmi.setText(String.valueOf(bmi1));
                 remarks.setText(remark);
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }//GEN-LAST:event_healthTableMouseClicked

    private void updateTimeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateTimeActionPerformed
         int selectedRow = timeTable.getSelectedRow();
        try {
           Class.forName("oracle.jdbc.driver.OracleDriver");  
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            
                
                 
                  String time = timetxt.getText();
                  String monday = mondaytxt.getText();
                  String tuesday = tuesdaytxt.getText();
                  String wednesday = wednesdaytxt.getText();
                  String thursday = thursdaytxt.getText();
                  String friday = fridaytxt.getText();
                  String saturday = saturdaytxt.getText();
                  
                  
                  
        
               String update = "update timetable_project set time = ? , monday = ? , tuesday= ? , wednesday = ? ,thursday = ? ,friday = ? ,saturday = ? where username = ?";
               PreparedStatement pre1 = connection.prepareStatement(update);
               pre1.setString(1,time);
               pre1.setString(2, monday);
               pre1.setString(3, tuesday);
               pre1.setString(4,wednesday);
               pre1.setString(5,thursday);
               pre1.setString(6,friday);
               pre1.setString(7,saturday);
               pre1.setString(8,globalusername);
               
               int updated = pre1.executeUpdate();
               if(updated !=0){
                    timeTable.setValueAt(time, selectedRow, 0);
                    timeTable.setValueAt(monday, selectedRow, 1);
                     timeTable.setValueAt(tuesday, selectedRow, 2);
                     timeTable.setValueAt(wednesday, selectedRow, 3);
                    timeTable.setValueAt(thursday, selectedRow, 4);
                     timeTable.setValueAt(friday, selectedRow, 5);
                     timeTable.setValueAt(saturday, selectedRow, 6);
                     
               JOptionPane.showMessageDialog(rootPane, "Record updated Succesfully!", "Information",JOptionPane.INFORMATION_MESSAGE);
               }
               else{
                   JOptionPane.showMessageDialog(rootPane, "Failed to update record. Please try again later.", "Error",JOptionPane.ERROR_MESSAGE);
               }
               
               timetxt.setText(" ");
             mondaytxt.setText(" ");
           tuesdaytxt.setText(" ");
            wednesdaytxt.setText(" ");
             thursdaytxt.setText(" ");
              fridaytxt.setText(" ");
               saturdaytxt.setText(" ");
             
        } catch (ClassNotFoundException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        } catch (SQLException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        }
    }//GEN-LAST:event_updateTimeActionPerformed

    private void addTimeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addTimeActionPerformed
          String time = timetxt.getText();
           String monday = mondaytxt.getText();
            String tuesday = tuesdaytxt.getText();
             String wednesday = wednesdaytxt.getText();
              String thursday = thursdaytxt.getText();
               String friday = fridaytxt.getText();
                String saturday = saturdaytxt.getText();
                
            try{
            Class.forName("oracle.jdbc.driver.OracleDriver");  
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            
               String insert = "Insert into timetable_project values(?,?,?,?,?,?,?,?)";
               PreparedStatement pre1 = connection.prepareStatement(insert);
               pre1.setString(1, time);
               pre1.setString(2, monday);
               pre1.setString(3, tuesday);
               pre1.setString(4, wednesday);
               pre1.setString(5,thursday);
               pre1.setString(6,friday);
                pre1.setString(7,saturday);
                 pre1.setString(8,globalusername);
               int inserted = pre1.executeUpdate();
               if(inserted !=0){
               JOptionPane.showMessageDialog(rootPane, "Record added Succesfully!", "Information",JOptionPane.INFORMATION_MESSAGE);
               }
               else{
                   JOptionPane.showMessageDialog(rootPane, "Failed to add record. Please try again later.", "Error",JOptionPane.ERROR_MESSAGE);
               }
             getTimeTableModel();
             timetxt.setText(" ");
             mondaytxt.setText(" ");
           tuesdaytxt.setText(" ");
            wednesdaytxt.setText(" ");
             thursdaytxt.setText(" ");
              fridaytxt.setText(" ");
               saturdaytxt.setText(" ");
                
        } catch (ClassNotFoundException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        } catch (SQLException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        }
    }//GEN-LAST:event_addTimeActionPerformed

    private void timeTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_timeTableMouseClicked
        int selectedRow = timeTable.getSelectedRow();
        try {
           Class.forName("oracle.jdbc.driver.OracleDriver");  
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            
                 String time =  (String) timeTable.getValueAt(selectedRow,0);
                String monday =  (String) timeTable.getValueAt(selectedRow,1);
                String tuesday =  (String) timeTable.getValueAt(selectedRow,2);
                String wednesday= (String) timeTable.getValueAt(selectedRow,3);
                String thursday = (String) timeTable.getValueAt(selectedRow,4);
                String friday = (String) timeTable.getValueAt(selectedRow,5);
                String saturday = (String) timeTable.getValueAt(selectedRow,6);
                
                
               timetxt.setText(time);
               mondaytxt.setText(monday);
               tuesdaytxt.setText(tuesday);
               wednesdaytxt.setText(wednesday);
               thursdaytxt.setText(thursday);
               fridaytxt.setText(friday);
               saturdaytxt.setText(saturday);
               
              
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }//GEN-LAST:event_timeTableMouseClicked

    private void deleteTimeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteTimeActionPerformed
        int deleteRows = timeTable.getSelectedRow();
        try {
           Class.forName("oracle.jdbc.driver.OracleDriver");  
            Connection connection=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","system");
            if(connection!=null)
                 System.out.println("Connection Established");
            else
                System.err.println("Connection Failed!");
            
            String time = timeTable.getValueAt(deleteRows,0).toString();
            String monday = timeTable.getValueAt(deleteRows,1).toString();           
               String delete = "Delete from timetable_project where time = ? and monday = ? and username = ?";
               PreparedStatement pre1 = connection.prepareStatement(delete);
               pre1.setString(1,time);
               pre1.setString(2, monday);
               pre1.setString(3,globalusername);
               int deleted = pre1.executeUpdate();
               if(deleted !=0){
                   timeTableModel.removeRow(deleteRows);
               JOptionPane.showMessageDialog(rootPane, "Record Deleted Succesfully!", "Information",JOptionPane.INFORMATION_MESSAGE);
               }
               else{
                   JOptionPane.showMessageDialog(rootPane, "Failed to delete record. Please try again later.!", "Error",JOptionPane.ERROR_MESSAGE);
               }
               timetxt.setText(" ");
             mondaytxt.setText(" ");
           tuesdaytxt.setText(" ");
            wednesdaytxt.setText(" ");
             thursdaytxt.setText(" ");
              fridaytxt.setText(" ");
               saturdaytxt.setText(" ");
             
        } catch (ClassNotFoundException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        } catch (SQLException ex) {
//            Logger.getLogger(SignUp.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println(ex);
        }
    }//GEN-LAST:event_deleteTimeActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Home().setVisible(true);
                
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel DashboardPane;
    private javax.swing.JPanel DashboardPanel;
    private javax.swing.JPanel DashboardPanel1;
    private javax.swing.JPanel DashboardPanel2;
    private javax.swing.JPanel DashboardPanel3;
    private javax.swing.JPanel DashboardPanel4;
    private javax.swing.JPanel DashboardPanel5;
    private javax.swing.JPanel DocumentPane;
    private javax.swing.JTextField ExpenseField;
    private javax.swing.JPanel FinancePane;
    private javax.swing.JPanel HealthFitnessPane;
    private javax.swing.JPanel NotesPane;
    private javax.swing.JPanel OuterPanel;
    private javax.swing.JPanel TimeTablePane;
    private javax.swing.JPanel TitlePanel;
    private javax.swing.JPanel TodPane;
    private javax.swing.JLabel TotalExpense;
    private javax.swing.JButton UpdateHealthRecord;
    private rojerusan.RSFotoCircle UserImage;
    private javax.swing.JButton addDocButton;
    private javax.swing.JButton addFinanceButton;
    private javax.swing.JButton addNoteButton;
    private javax.swing.JButton addRecordButton;
    private javax.swing.JButton addTaskButton;
    private javax.swing.JButton addTime;
    private javax.swing.JLabel bloodPressureLabel;
    private javax.swing.JTextField bloodPressureTextBox;
    private javax.swing.JLabel bmi;
    private javax.swing.JLabel bmiLabel;
    private com.toedter.calendar.JDateChooser dateChooser;
    private javax.swing.JButton deleteButton;
    private javax.swing.JButton deleteDocButton;
    private javax.swing.JButton deleteFinanaceButton;
    private javax.swing.JButton deleteNoteButton;
    private javax.swing.JButton deleteTaskButton;
    private javax.swing.JButton deleteTime;
    private javax.swing.JLabel descLabel;
    private javax.swing.JTextField descriptionTextField;
    private javax.swing.JList<String> documentList;
    private javax.swing.JTable financeTable;
    private javax.swing.JTextField fridaytxt;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JPanel healthPanel;
    private javax.swing.JTable healthTable;
    private javax.swing.JLabel heightLabel;
    private javax.swing.JTextField heightTextBox;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JPanel leftPanel;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JTabbedPane mainTabbedpane;
    private javax.swing.JTextField mondaytxt;
    private javax.swing.JLabel newTaskLabel;
    private javax.swing.JTextField newTaskTextBox;
    private javax.swing.JList<String> notesList;
    private javax.swing.JTextArea notesTextArea;
    private javax.swing.JButton openDocButton;
    private javax.swing.JLabel priorityLabel;
    private javax.swing.JTextField priorityTextBox;
    private javax.swing.JLabel remarks;
    private javax.swing.JLabel remarksLabel;
    private rojeru_san.efecto.Roboto roboto1;
    private javax.swing.JTextField saturdaytxt;
    private javax.swing.JPanel taskManagerPane;
    private javax.swing.JTextField thursdaytxt;
    private javax.swing.JTable timeTable;
    private javax.swing.JButton timetableButton;
    private javax.swing.JTextField timetxt;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JLabel titleLabel1;
    private javax.swing.JLabel titleLabel2;
    private javax.swing.JLabel titleLabel3;
    private javax.swing.JLabel titleLabel4;
    private javax.swing.JLabel titleLabel8;
    private javax.swing.JList<String> todoList;
    private javax.swing.JPanel transactionPane;
    private javax.swing.JTextField tuesdaytxt;
    private javax.swing.JButton updateFinance;
    private javax.swing.JButton updateNoteButton;
    private javax.swing.JButton updateTime;
    private javax.swing.JLabel usernameLabel;
    private javax.swing.JTextField wednesdaytxt;
    private javax.swing.JLabel weightLabel;
    private javax.swing.JTextField weightTextBox;
    // End of variables declaration//GEN-END:variables
}
