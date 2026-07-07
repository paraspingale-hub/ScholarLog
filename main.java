import java.io.*;
import java.sql.*;
import java.time.LocalDate; // Added for SQL connectivity
import java.util.*;

// StudyLog class remains unchanged
class StudyLog {
    private LocalDate Date;
    private String Subject;
    private double Duration;
    private String Description;

    public StudyLog(LocalDate a, String b, double c, String d) {
        this.Date = a;
        this.Subject = b;
        this.Duration = c;
        this.Description = d;
    }

    public LocalDate getDate() { return this.Date; }
    public String getSubject() { return this.Subject; }
    public double getDuration() { return this.Duration; }
    public String getDescription() { return this.Description; }
    
    @Override
    public String toString() {
        return Date + " | " + Subject + " | " + Duration + " | " + Description;
    }
}

class StudyTracker {
    // Database credentials
    private static final String DB_URL = "jdbc:mysql://localhost:3306/StudyTrackerDB";
    private static final String USER = "root";      
    private static final String PASS = "password";  

    // Method to get an active database connection
    private Connection getConnection() throws SQLException {
        try {
        // Explicitly load the MySQL driver class
        Class.forName("com.mysql.cj.jdbc.Driver");
    } catch (ClassNotFoundException e) {
        System.out.println("MySQL Driver not found in classpath: " + e.getMessage());
    }
        return DriverManager.getConnection(DB_URL, USER, PASS);
    }

    public void InsertLog() {
        Scanner sobj = new Scanner(System.in);

        System.out.println("-------------------------------------------");
        System.out.println("---- Enter valid details of your study ----");
        System.out.println("-------------------------------------------");

        LocalDate Dateobj = LocalDate.now();
        
        System.out.println("Please enter the name of subject: ");
        String sub = sobj.nextLine();

        System.out.println("Enter the time period of your study in hours: ");
        double dur = sobj.nextDouble();
        sobj.nextLine();

        System.out.println("Please provide the description of your study: ");
        String desc = sobj.nextLine();

        // SQL Insert Query using PreparedStatement to prevent SQL injection
        String sql = "INSERT INTO StudyLogs (log_date, subject, duration, description) VALUES (?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDate(1, java.sql.Date.valueOf(Dateobj)); // Convert java.time.LocalDate to java.sql.Date
            pstmt.setString(2, sub);
            pstmt.setDouble(3, dur);
            pstmt.setString(4, desc);
            
            pstmt.executeUpdate();
            System.out.println("Study log stored successfully in the Database!");
            
        } catch (SQLException e) {
            System.out.println("Database error occurred while inserting: " + e.getMessage());
        }
        System.out.println("-------------------------------------------");
    }

    public void DisplayLog() {
        System.out.println("-------------------------------------------");
        System.out.println("-- Log report of Marvellous Study Tracker -");
        System.out.println("-------------------------------------------");

        String sql = "SELECT * FROM StudyLogs";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            boolean hasData = false;
            
            while (rs.next()) {
                hasData = true;
                LocalDate date = rs.getDate("log_date").toLocalDate();
                String subject = rs.getString("subject");
                double duration = rs.getDouble("duration");
                String description = rs.getString("description");
                
                StudyLog log = new StudyLog(date, subject, duration, description);
                System.out.println(log);
            }
            
            if (!hasData) {
                System.out.println("----------- Nothing to display ------------");
            }
            
        } catch (SQLException e) {
            System.out.println("Database error occurred while fetching logs: " + e.getMessage());
        }
        System.out.println("-------------------------------------------");
    }

    // You can also update ExportCSV to pull directly from the database!
    public void ExportCSV() {
        String Filename = "StudyTracker_FromDB.csv";
        String sql = "SELECT * FROM StudyLogs";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql);
             FileWriter fwobj = new FileWriter(Filename)) {
            
            fwobj.write("Date,Subject,Duration,Description\n");
            
            while (rs.next()) {
                fwobj.write(rs.getDate("log_date") + "," +
                            rs.getString("subject").replace(",", " ") + "," +
                            rs.getDouble("duration") + "," +
                            rs.getString("description").replace(",", " ") + "\n");
            }
            
            System.out.println("Database successfully exported to CSV : " + Filename);
            
        } catch (Exception e) {
            System.out.println("Exception occurred in DB/CSV handling: " + e.getMessage());
        }
    }
}

// Main class remains mostly the same
class Main {
    public static void main(String A[]) {
        Scanner sobj = new Scanner(System.in);
        StudyTracker stobj = new StudyTracker();

        System.out.println("-------------------------------------------");
        System.out.println("--- Welcome to Marvellous Study Tracker ---");
        System.out.println("-------------------------------------------");

        int iChoice = 0;

        do {
            System.out.println("Please select appropriate option");
            System.out.println("1 : Insert new study log");
            System.out.println("2 : View all study log");
            System.out.println("3 : Export Database to CSV");
            System.out.println("4 : Exit the application"); // Simplified for DB focus
            
            iChoice = sobj.nextInt();

            switch(iChoice) {
                case 1 : stobj.InsertLog(); break;
                case 2 : stobj.DisplayLog(); break;
                case 3 : stobj.ExportCSV(); break;
                case 4 : 
                    System.out.println("Thank you for using Marvellous Study Tracker");
                    break;
                default: System.out.println("Please enter valid option"); break;
            }   
        } while(iChoice != 4);   
    }  
}