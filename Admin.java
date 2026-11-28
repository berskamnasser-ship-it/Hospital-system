
package hospital_project;

import java.util.Scanner;
import java.util.ArrayList;
public class Admin extends User {

    // Reset
    public static final String RESET = "\u001B[0m";

    // Regular Text Colors
    public static final String BLACK = "\u001B[30m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";

    // Background Color
   public static final String BG_BLUE = "\u001B[44m";
    
   
    public static Scanner input = new Scanner(System.in);
    public Admin(String id, String name, String username, String password) {
        super(id, name, username, password);
    }
    // ===============================admaim menu============================================
        private void Menu() { // method to print menu 
        System.out.println(PURPLE+"================ Admin Menu ================"+RESET);    
        System.out.println("1. Add Doctor");
        System.out.println("2. Register Patient");
        System.out.println("3. Assign Patient to Doctor");
        System.out.println("4. Create Appointment");
        System.out.println("5. View All Doctors");
        System.out.println("6. View All Patients");
        System.out.println("7. View All Appointments");
        System.out.println("8. Search Patient by ID");
        System.out.println("9. Search Doctor by ID");
        System.out.println("10. Generate Reports");
        System.out.println("11. Save Data");
        System.out.println("12. Logout");
            System.out.println(PURPLE+"========================================="+RESET);
    }
    //========================================display menu=============================================
    public void displayMenu() {
    int choice;
    
    do {
        Menu();// اول حاجه بنعرض المينيو 
       try {
           System.out.println(BG_BLUE+"Enter your Choice : "+RESET);
          choice = Integer.parseInt(input.nextLine().trim());// ask user to input his choice
          // nextLine مش بتخلي ف ال  بفرر سطر فاضي عشان لو في ان بوت بعده هياخد السطر الفاضي دا
          //trim : remove white space
          // Integer.parseInt : convert string to integer
              } catch (NumberFormatException e) { // exeption if user input string  
          System.out.println(BG_BLUE+"Please enter a number!"+RESET);
              choice = 0; // ( while choice != 12 print menu and take from user input again )
            }
       fileManager.loadAll();
            switch (choice) {
                case 1:  addDoctor();            
                           break;
                
                case 2:  registerPatient();       
                            break;
               
                case 3:  assignPatientToDoctor(); 
                            break;
                case 4:  createAppointment();     
                            break;
                
                case 5:  viewAllDoctors();        
                            break;
                
                case 6:  viewAllPatients();       
                            break;
                
                case 7:  viewAllAppointments();   
                            break;
                
                case 8:
                    System.out.print(BG_BLUE+"Enter Patient ID: "+RESET);
                    searchPatientByID(input.nextLine().trim());
                            break;
               
                case 9:
                    System.out.print(BG_BLUE+"Enter Doctor ID: "+RESET);
                    searchDoctorByID(input.nextLine().trim());
                           break;
               
                case 10:
                    ArrayList<Doctor> docList = fileManager.loadDocData();
                    ArrayList<Patient> patList = fileManager.loadPatData();
                    ArrayList<Appointment> appList = fileManager.loadAppData();
                    generateReport(docList,patList,appList);
                      break;
               
               case 11: saveData();       
                          break;
               
               case 12: System.out.println(GREEN +"Logged out successfully."+RESET);
                         break;
               
               default: System.out.println(RED+"Invalid choice. Try again."+RESET);
                 }

        } while (choice != 12);
    }

    //================================= Add Doctor ======================================
    public void addDoctor() {
        System.out.print(BG_BLUE+"Enter Doctor ID: "+RESET);
        String id = input.nextLine().trim();
        if (id.isEmpty()){
            System.out.println(RED+"ID cannot be empty!"+RESET);
            return;
        }
        if (fileManager.getDocByID(id) != null) {
           System.out.println(YELLOW+"Doctor with ID " + id + " already exists!"+RESET);
                 return;
         }
        System.out.print(BG_BLUE+"Enter Name: "+RESET);
        String name = input.nextLine().trim();
        if (name.isEmpty()){
            System.out.println(RED+"name cannot be empty!"+RESET);
            return;
        }

        System.out.print(BG_BLUE+"Enter Username: "+RESET);
        String username = input.nextLine().trim();
            if (username.isEmpty()){
            System.out.println(RED+"user name cannot be empty!"+RESET);
            return;
        }
        System.out.print(BG_BLUE+"Enter Password: "+RESET);
        String password = input.nextLine().trim();
        if (password.isEmpty()){
            System.out.println(RED+"password cannot be empty!"+RESET);
            return;
        }

        System.out.print(BG_BLUE+"Enter Specialization: "+RESET);
        String spec = input.nextLine().trim();
        if (spec.isEmpty()){
            System.out.println(RED+"specialization cannot be empty!"+RESET);
            return;
        }

        System.out.print(BG_BLUE+"Enter Department: "+RESET);
        String dept = input.nextLine().trim();
        if (dept.isEmpty()){
            System.out.println(RED+"department cannot be empty!"+RESET);
            return;
        }

        System.out.print(BG_BLUE+"Enter Phone: "+RESET);
        String phone = input.nextLine().trim();
        if (phone.isEmpty()){
            System.out.println(RED+"phone cannot be empty!"+RESET);
            return;
        }

        Doctor doctor = new Doctor(id,name, username, password,spec, dept, phone);
        fileManager.addDoctor(doctor);
        System.out.println(GREEN +"Doctor added successfully!"+RESET);
    }
//================================= View All Doctors ================================
    public void viewAllDoctors(){
        fileManager.viewAll("doctors.txt");
    }
//================================== view All Patients ==============================
    public void viewAllPatients(){
        fileManager.viewAll("patients.txt");
    }
// ================================= view All Appointments ==========================
    public void viewAllAppointments(){
        fileManager.viewAll("appointments.txt");
    }
//================================== search Doctor By ID =============================
    public void searchDoctorByID(String ID){
        fileManager.searchDoctorByID(ID);
    }
// ================================= searchPatientByID ===============================
    public void searchPatientByID(String ID){
        fileManager.searchPatientByID(ID);
    }
// ================================  save All Data ===================================  
    public void saveData() {
        fileManager.saveAll();
  System.out.println(GREEN +"Data saved successfully!"+RESET);

  }
 // =============================== get validate date =================================
    // use this method in create appointment
    public static String getValidDate() {
     String date;

     while (true) {
        System.out.print(BG_BLUE+"Enter Date (Day/Month/Year): "+RESET);
        date = input.nextLine().trim();

        if (date.isEmpty()) {
            System.out.println(RED+"Date cannot be empty!"+RESET);
            continue;
        }

        if (!date.contains("/")) {
            if (date.length() != 8) {
                System.out.println(RED+"Invalid format!"+RESET);
                continue;
            }
            date = date.substring(0, 2) + "/" +
                   date.substring(2, 4) + "/" +
                   date.substring(4, 8);
            System.out.println(BLUE+"Formatted Date: " + date+RESET);
           }

        String[] parts = date.split("/");
        
        if (parts.length != 3) {
            System.out.println(RED+"Invalid format!"+RESET);
            continue;
        }

        try {
            int day = Integer.parseInt(parts[0]);
            int month = Integer.parseInt(parts[1]);
            int year = Integer.parseInt(parts[2]);

            if (day < 1 || day > 31) {
                System.out.println(RED+"Invalid day!"+RESET);
                continue;
            }
            if (month < 1 || month > 12) {
                System.out.println(RED+"Invalid month!"+RESET);
                continue;
            }
            if (year < 2026) {
                System.out.println(RED+"Invalid year!"+RESET);
                continue;
            }

            return date; 

        } catch (NumberFormatException e) {
            System.out.println(RED+"Date must contain numbers only!"+RESET);
           }
       }
   }
 // ========================Get Validate Time ==========================
        // use this method in create appointment
     public static String getValidTime() {
      String time;

      while (true) {
        System.out.print(BG_BLUE+"Enter Time (HHMM or HH:MM): "+RESET);
        time = input.nextLine().trim();

        if (time.isEmpty()) {
            System.out.println(RED+"Time cannot be empty!"+RESET);
            continue;
        }

        if (!time.contains(":")) {
            if (time.length() != 4) {
                System.out.println(RED+"Invalid time!"+RESET);
                continue;
            }
            
            time = time.substring(0, 2) + ":" + time.substring(2, 4);
        }

        String[] parts = time.split(":");
        if (parts.length != 2) {
            System.out.println(RED+"Invalid time!"+RESET);
            continue;
        }

        try {
            int hour = Integer.parseInt(parts[0]);
            int minute = Integer.parseInt(parts[1]);

            if (hour < 0 || hour > 23) {
                System.out.println(RED+"Invalid hour!"+RESET);
                continue;
            }
            
            if (minute < 0 || minute > 59) {
                System.out.println(RED+"Invalid minute!"+RESET);
                continue;
            }

            return time; 

        } catch (NumberFormatException e) {
            System.out.println(RED+"Time must contain numbers only!"+RESET);
           }
         }
       }
 // ===================== getNonEmptyInput =============================
         // use this method in create appointment
     public String getNonEmptyInput(String message) {// ميثود تجبر اليوزر ميدخلش empty value
         
        while (true) { // this loop works until user input non empty value
        System.out.print(message);
        String inputValue = input.nextLine().trim();

        if (!inputValue.isEmpty()) {
            return inputValue;
        }

        System.out.println(RED+"This field cannot be empty!"+RESET);
    }
        
}
//===========================create Appointment =========================      
    public void createAppointment() {
 
      // make sure ids are not empty and put them in variables 
      String appId = getNonEmptyInput(BG_BLUE+"Enter Appointment ID: "+RESET);
        for (Appointment a : fileManager.appointmentsList) { // to avoid repeat same appointment 
          if (a.getId().equalsIgnoreCase(appId)) {
            System.out.println(YELLOW+"Appointment ID already exists!"+RESET);
                     return;
           }
        }
      
        String patientId = getNonEmptyInput(BG_BLUE+"Enter Patient ID: "+RESET);
        String doctorId = getNonEmptyInput(BG_BLUE+"Enter Doctor ID: "+RESET);
        String date = getValidDate();
        String time = getValidTime();

        Patient patient = fileManager.getPacByID(patientId);
        Doctor doctor = fileManager.getDocByID(doctorId);

        if (patient == null) {
          System.out.println(RED+"Patient not found!"+RESET);
                  return;
        }

        if (doctor == null) {
         System.out.println(RED+"Doctor not found!"+RESET);
               return;
        }

        if (patient.getDoctorID() == null ||!patient.getDoctorID().equals(doctorId)) {
            System.out.println(RED+"Patient is not assigned to this doctor!"+RESET);
                        return;
       }

       if (!fileManager.isAvailable(doctorId, date, time)) {
            System.out.println(YELLOW+"Doctor already has an appointment at this time!"+RESET);
                    return;
        }

        Appointment app = new Appointment(appId, doctorId, patientId, date, time, "confirmed");
        fileManager.addAppointment(app);
        fileManager.saveAllAppointments();
    
        System.out.println(GREEN +"Appointment created successfully!"+RESET);
   }
// ========================== handle Cancelled Appointment =============================
public void handleCancelledAppointment(Appointment app) {
    if (app == null || !"cancelled".equalsIgnoreCase(app.getStatus())) return;

    Doctor doctor = fileManager.getDocByID(app.getDoctorId());
    if (doctor != null) {
        doctor.getAppointments().remove(app);
        doctor.setAvailable(true);
    }

    fileManager.appointmentsList.remove(app);
    fileManager.saveAllAppointments();
}
// ============================ count Appointment Status ================================= 
    // this method used in generateReport
    public int[] countAppointmentStatus(ArrayList<Appointment> appointments) {

      int confirmed = 0;
      int completed = 0;
      int cancelled = 0;
      
   ArrayList<Appointment> toRemove = new ArrayList<>();
      for (Appointment app : appointments) {
        if (app == null || app.getStatus() == null || app.getStatus().trim().toLowerCase().isEmpty()) {
            continue;
        }
        String status = app.getStatus().trim().toLowerCase();
        switch (status) {
            case "confirmed":
                confirmed++;
                break;
            case "completed":
                completed++;
                break;
            case "cancelled":
                cancelled++;
                toRemove.add(app);
                break;
        }
    }

    return new int[]{confirmed, completed, cancelled};//ارجع تلت ارقام ف اراي واحده 
   }
// ============================== sort Doctors By Appointments =========================
        // this method used in generateReport

   public ArrayList<Doctor> sortDoctorsByAppointments(ArrayList<Doctor> doctors) {

       ArrayList<Doctor> sorted = new ArrayList<>(doctors);

          for (int i = 0; i < sorted.size() - 1; i++) {
             for (int j = i + 1; j < sorted.size(); j++) {

              if (sorted.get(i) == null || sorted.get(j) == null) {
                        continue;
               }

            if (sorted.get(j).getAppointments().size() > sorted.get(i).getAppointments().size()) {
                Doctor temp = sorted.get(i);
                sorted.set(i, sorted.get(j));
                sorted.set(j, temp);
            }
        }
    }

              return sorted;
    }
//========================== print Top Doctors ================================   
       // this method used in generateReport

   public void printTopDoctors(ArrayList<Doctor> sortedDoctors) {

     if (sortedDoctors.isEmpty()) {
        System.out.println(RED+"No doctors available."+RESET);
        return;
     }

     int limit = Math.min(3, sortedDoctors.size());

     for (int i = 0; i < limit; i++) {

        Doctor d = sortedDoctors.get(i);

        if (d == null) 
            continue;

        System.out.println(
                (i + 1) + ". Doctor Name: " + d.getName()
                        + " | ID: " + d.getId()
                        + " | Appointments: " + d.getAppointments().size()
        );
    }
}
// ============================= Generate Report ===============================
    public void generateReport(ArrayList<Doctor> doctors,
                           ArrayList<Patient> patients,
                           ArrayList<Appointment> appointments) {

      try {

        if (doctors == null || patients == null || appointments == null) {
            throw new IllegalArgumentException(RED+"Lists cannot be null!"+RESET);
        }

        if (doctors.isEmpty() && patients.isEmpty() && appointments.isEmpty()) {
            System.out.println(RED+"No data available to generate report."+RESET);
            return;
        }

        int totalDoctors = doctors.size();
        int totalPatients = patients.size();

        int[] stats = countAppointmentStatus(appointments);

        ArrayList<Doctor> sortedDoctors = sortDoctorsByAppointments(doctors);

        System.out.println(BLUE+"\n========== HOSPITAL REPORT =========="+RESET);

        System.out.println("\nTotal Doctors: " + totalDoctors);
        System.out.println("Total Patients: " + totalPatients);

        System.out.println("\nAppointments Statistics:");
        System.out.println(GREEN+"Confirmed: " + stats[0]+RESET);
        System.out.println(YELLOW+"Completed: " + stats[1]+RESET);
        System.out.println(RED+"Cancelled: " + stats[2]+RESET);
        System.out.println(BLUE+"=============== Top 3 Doctors =============="+RESET);
        printTopDoctors(sortedDoctors);

        System.out.println(BLUE+"\n========== END OF REPORT =========="+RESET);

     } catch (IllegalArgumentException e) {
        System.out.println(RED+"Validation Error: "+  e.getMessage()+RESET);
     } catch (Exception e) {
        System.out.println(RED+"Unexpected Error: " + e.getMessage()+RESET);
       }
    }
// ========================== assignPatientToDoctor ===============================
public void assignPatientToDoctor() {
        System.out.print(BG_BLUE +"Enter Patient ID: "+RESET);
        String patientID = input.nextLine().trim();

        System.out.print(BG_BLUE +"Enter Doctor ID: "+RESET);
      String doctorID = input.nextLine().trim();

        Patient patient = fileManager.getPacByID(patientID);
        Doctor doctor = fileManager.getDocByID(doctorID );

        if (patient == null) { 
            System.out.println(RED+"Patient not found!"+RESET); 
                       return; 
        }
        if (doctor == null)  { 
            System.out.println(RED+"Doctor not found!"+RESET);  
            return; 
        }

        if(patient.getDoctorID() == null){
            fileManager.assignPatientToDoctor(patient, doctor);
            System.out.println(GREEN+"Patient assigned to doctor successfully!"+RESET);
            return;
        }


         System.out.println(YELLOW+"Patient already assigned to doctor: " + patient.getDoctorID()+RESET);
         System.out.print("Override? (yes/no): ");
         String confirm = input.nextLine().trim();
          
        if (!confirm.equalsIgnoreCase("yes"))
               return;
        if(fileManager.getAppByIDs(patientID, patient.getDoctorID()) == null){
            fileManager.assignPatientToDoctor(patient, doctor);
            System.out.println(GREEN+"Patient assigned to doctor successfully!"+RESET);
            return;
        }
        else if(!(fileManager.getAppByIDs(patientID, patient.getDoctorID())).equalsIgnoreCase("completed")){
            fileManager.updateAppointmentStatus(fileManager.getAppByIDs(patientID, patient.getDoctorID()), "cancelled");
           fileManager.saveAllAppointments();
        }
        fileManager.assignPatientToDoctor(patient, doctor);
        System.out.println(GREEN+"Patient assigned to doctor successfully!"+RESET);
    }
  //====================================== register Patient=============================
   public void registerPatient() {
     System.out.print(BG_BLUE+"Enter Patient ID: "+RESET);
     String id = input.nextLine().trim();
        if (id.isEmpty()) { 
            System.out.println(RED+"ID cannot be empty!"+RESET);
               return; 
      }
        id = id.toUpperCase();
    
     if (fileManager.getPacByID(id) != null) {
        System.out.println(YELLOW+"Patient with ID " + id + " already exists!"+RESET);
        return;
     }

     System.out.print(BG_BLUE+"Enter Name: "+RESET);
     String name = input.nextLine().trim();
     if (name.isEmpty()) { System.out.println(RED+"Name cannot be empty!"+RESET); 
                  return; 
     }

     System.out.print(BG_BLUE+"Enter Username: "+RESET);
     String username = input.nextLine().trim();
    if (username.isEmpty()) {
        System.out.println(RED+"Username cannot be empty!"+RESET);
                    return; 
         }

    System.out.print(BG_BLUE+ "Enter Password: "+RESET);
    String password = input.nextLine().trim();
    if (password.isEmpty()) {
        System.out.println(RED+"Password cannot be empty!"+RESET);
                return; 
    }

    System.out.print(BG_BLUE+ "Enter Age: " +RESET);
    int age;
    try {
        age = Integer.parseInt(input.nextLine().trim());
        if (age < 0 || age > 150) { System.out.println(RED+"Invalid age!"+RESET); 
             return; 
        }
     }catch (NumberFormatException e) {
        System.out.println( RED+ "Age must be a number!"+ RESET);
        return;
      }

     System.out.print(BG_BLUE+ "Enter Gender: "+RESET);
     String gender = input.nextLine().trim();

    if (gender.isEmpty()) {
    System.out.println(RED+"Gender cannot be empty!"+RESET);
         return;
     }

    if (!gender.equalsIgnoreCase("male") &&!gender.equalsIgnoreCase("female")) {
           System.out.println(RED+"Gender must be Male or Female!"+RESET);
                    return;
    }

    System.out.print(BG_BLUE+"Enter Phone: "+RESET);
    String phone = input.nextLine().trim();
    if (phone.isEmpty()) {
        System.out.println( RED+"Phone cannot be empty!"+RESET); 
          return; 
      }

    System.out.print(BG_BLUE+"Enter Medical Condition: "+RESET);
    String medicalCondition = input.nextLine().trim();
    if (medicalCondition.isEmpty()) { 
        System.out.println( RED +"Medical condition cannot be empty!"+RESET);
              return; 
      }

    Patient patient = new Patient(id, name, username, password, age, gender, phone, medicalCondition);
    fileManager.addPatient(patient);
    System.out.println(GREEN +"Patient registered successfully!" +RESET);
     }
   }
