import java.util.*;

import javax.xml.crypto.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.*;

// DONE
class StudyLog
{
    private LocalDate Date;
    private String Subject;
    private double Duration;
    private String Description;

    public StudyLog(LocalDate a, String b, double c, String d)
    {
        this.Date = a;
        this.Subject = b;
        this.Duration = c;
        this.Description = d;
    }

    public LocalDate getDate()
    {
        return this.Date;
    }

    public String getSubject()
    {
        return this.Subject;
    }

    public double getDuration()
    {
        return this.Duration;
    }

    public String getDescription()
    {
        return this.Description;
    }
    
    @Override
    public String toString()
    {
        return Date+ " | "+Subject+" | "+Duration+" | "+Description;                        // all datatypes converted into string 
    }
}



class StudyTracker
{
    private  ArrayList <StudyLog>Database = new ArrayList<StudyLog>();                        // an arraylist named as database is created with Studylog instance (object of the class)

    public void InsertLog()
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("-------------------------------------------");
        System.out.println("---- Enter valid details of your study ----");
        System.out.println("-------------------------------------------");

        LocalDate Dateobj = LocalDate.now();
        
        System.out.println("Please enter the name of subject ");
        String sub = sobj.nextLine();

        System.out.println("Enter the time period of your study in hours");
        double dur = sobj.nextDouble();
        sobj.nextLine();

        System.out.println("Please provide the description of your study");
        String desc= sobj.nextLine();

        StudyLog studyobj = new StudyLog(Dateobj, sub, dur, desc);

        Database.add(studyobj);                                                                             // saved all data into arraylist

        System.out.println("Study log gets stored succesfully");
        System.out.println("-------------------------------------------");
    }

    public void DisplayLog()
    {
        System.out.println("-------------------------------------------");

        if(Database.isEmpty())
        {
            System.out.println("----------- Nothing to display ------------");
            System.out.println("-------------------------------------------");
            return;
        }

        System.out.println("-- Log report of Marvellous Study Tracker -");
        System.out.println("-------------------------------------------");

        for(StudyLog s : Database)
        {
            System.out.println(s);
        }

        System.out.println("-------------------------------------------");
    }

    public void ExportCSV()
    {
        if(Database.isEmpty())
        {
            System.out.println("-------------------------------------------");
            System.out.println("------------ Nothing to export ------------");
            System.out.println("-------------------------------------------");
            return;
        }
        
        String Filename = "StudyTracker.csv";

        try(FileWriter fwobj = new FileWriter(Filename))
        {
            fwobj.write("Date,Subject,Duration,Description\n");

            for(StudyLog s : Database)
            {
                fwobj.write(s.getDate()+","+
                            s.getSubject().replace(",", " ")+","+
                            s.getDuration()+","+
                            s.getDescription().replace(",", " ")+"\n");
            }

            System.out.println("Data gets exported in CSV : "+Filename);
        }
        catch(Exception eobj)
        {
            System.out.println("Exception occured in CSV handling");
        }
    }
    public void addToExisting(String address)
    {
        // 1. Check whether it is a .csv file
        if (address == null || !address.toLowerCase().endsWith(".csv")) 
        {
            System.out.println("Error: The provided file is not a valid CSV file.");
            return;
        }

        File file = new File(address);
        
        // Check if file actually exists before reading it
        if (!file.exists()) 
        {
            System.out.println("Error: The file does not exist at the given path.");
            return;
        }

        // 2. Check whether the columns match: "Date,Subject,Duration,Description"
        try (BufferedReader br = new BufferedReader(new FileReader(file))) 
        {
            String firstLine = br.readLine(); // Reads the header row
            
            String expectedHeader = "Date,Subject,Duration,Description";
            
            if (firstLine == null || !firstLine.trim().equalsIgnoreCase(expectedHeader)) 
            {
                System.out.println("Error: The file structure does not match our template.");
                System.out.println("Expected header: " + expectedHeader);
                return;
            }
        } 
        catch (IOException eobj) 
        {
            System.out.println("An error occurred while reading the file headers.");
            return;
        }

        InsertLog();

        // 3. File is valid! Now append the current memory data into it
        if (Database.isEmpty()) 
        {
            System.out.println("Nothing to append. Your current local log is empty.");
            return;
        }

        // Notice the 'true' parameter - this enables APPEND mode!
        try (FileWriter fwobj = new FileWriter(address, true)) 
        {
            for (StudyLog s : Database) 
            {
                fwobj.write(s.getDate() + "," +
                            s.getSubject().replace(",", " ") + "," +
                            s.getDuration() + "," +
                            s.getDescription().replace(",", " ") + "\n");
            }
            System.out.println("Data successfully appended to the existing database at: " + address);
        } 
        catch (IOException eobj) 
        {
            System.out.println("Exception occurred while appending data to the CSV file.");
        }
    }
}
    

class main
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);
        StudyTracker stobj = new StudyTracker();

        System.out.println("-------------------------------------------");
        System.out.println("--- Welcome to Marvellous Study Tracker ---");
        System.out.println("-------------------------------------------");

        int iChoice = 0;
        

        do
        {
            System.out.println("Please select appropriate option");
            System.out.println("1 : Insert new study log");
            System.out.println("2 : View all study log");
            System.out.println("3 : Export study log to CSV file");
            System.out.println("4 : Export to exixsting database");
            System.out.println("5 : Exit the application");

            
            iChoice = sobj.nextInt();

            switch(iChoice)
            {
                // Insert new study log
                case 1 : 
                    stobj.InsertLog();
                    break;

                // View all study log
                case 2:
                    stobj.DisplayLog();
                    break;

                // Export study log to CSV file
                case 3 : 
                    stobj.ExportCSV();
                    break;
                case 4 :
                    sobj.nextLine();                            //when we put our opiton and pree enter it takes the enter as an input while taking the address and as the enter is already presentin the buffer then at the timeof taking the adress as aninput the buffer gives the existing enter as the input and fails to take the afress as an input 
                    String address = null;
                    System.out.println("Enter the Address of the existing database");
                    address = sobj.nextLine().trim();
                    stobj.addToExisting(address);
                    break;

                // Exit the application
                case 5:
                    System.out.println("-------------------------------------------");
                    System.out.println("Thank you for using Marvellous Study Tracker");
                    System.out.println("-------------------------------------------");
                    break;

                default:
                    System.out.println("Please enter valid option");
                    break;
            }   
            
        }while(iChoice != 5);   // End of do while
        
    }  // End of main
}  