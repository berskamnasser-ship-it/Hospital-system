
package hospital_project;
import java.util.Scanner;
public class HospitalSystem {
  public static Scanner input = new Scanner(System.in);
    public void start(){
        fileManager.loadAll();
        
        int choice = -1;
        do { 
            System.out.println("\u001b[35m=======\u001b[1m Hospital Management System =======\u001b[0m");
            System.out.println("1. Login as Admin");
            System.out.println("2. Login as Doctor");
            System.out.println("3. Login as Patient");
            System.out.println("0. Exit");
            System.out.print("\u001b[35m=========================================\u001b[0m");
            System.out.println();
            System.out.print("\u001B[34mEnter your choice: \u001B[0m");
            try {
                String line = input.nextLine().trim();
                if(line.isEmpty()) {
                    System.out.println("\u001B[31mInput cannot be empty. Please enter a number.\u001B[0m");
                    continue;
                }
                choice = Integer.parseInt(line);
            } catch (Exception e) {
                System.out.println("\u001B[31mInvalid input. Please enter a number.\u001B[0m");
                input = new Scanner(System.in); // Clear the scanner buffer
                continue;
            } 
            switch (choice) {
                case 1:
                    loginAdmin();
                    break;
                case 2:
                    loginDoctor();
                    break;
                case 3:
                    loginPatient();
                    break;
                case 0:
                    System.out.println("\u001B[35m----------------------------------------------------------------");
                    System.out.println("\u001B[1m  Thank you for using the Hospital Management System. Goodbye!");
                    System.out.println("-------------------------------------------------------------------\u001B[0m");
                    fileManager.saveAll();
                    break;
                default:
                    System.out.println("\u001B[31mInvalid choice. Please try again.\u001B[0m");
            }


        } while (choice != 0);
    }
   
    private void doctorMenu(Doctor doc){
        int choice = -1;
        do{
            fileManager.loadAll();
            System.out.println("\n \u001b[33m======= Doctor Menu =======\u001b[0m");
            System.out.println("1. View My Profile");
            System.out.println("2. View Assigned Patients");
            System.out.println("3. View Appointments");
            System.out.println("4. Update Appointment Status");
            System.out.println("0. Logout");
                System.out.print("\u001b[33m===========================\u001b[0m");
            System.out.println();
            System.out.print("\u001B[34mEnter your choice: \u001B[0m");
            try {
                choice = Integer.parseInt(input.nextLine().trim());
            } catch (Exception e) {
                System.out.println("\u001B[31mInvalid input. Please enter a number.\u001B[0m");
                    System.out.println();
                continue;
            }
            
            doc = fileManager.getDocByID(doc.getId());
              if (doc == null) {
                System.out.println("\u001B[31mError loading doctor data. Please try again.\u001B[0m");
                return;
            }
            switch (choice){
                case 1 :
                    doc.viewDoctorInfo();
                    break;
                case 2 :
                    doc.viewPatients();
                    break;
                case 3 :
                    doc.viewAppointments();;
                    break;
                case 4 :
                    System.out.print("\u001B[34mEnter appointment ID to update: \u001B[0m");
                    String appointmentId = input.nextLine().trim();
                    System.out.println("1.Confirmed\n2.Completed\n3.Cancelled");
                    System.out.print("\u001B[34mEnter new status: \u001B[0m");
                    String statusChoice = input.nextLine().trim();
                    String newStatus = "";
                    switch (statusChoice) {
                        case "1":
                            newStatus = "Confirmed";
                            break;
                        case "2":
                            newStatus = "Completed";
                            break;
                        case "3":
                            newStatus = "Cancelled";
                            break;
                        default:
                            System.out.println("\u001B[31mInvalid status choice.\u001B[0m");
                            continue;
                    }
                    if(doc.updateAppointmentStatus(appointmentId, newStatus)){
                        fileManager.updateAppointmentStatus(appointmentId, newStatus);
                        fileManager.saveAllAppointments();
                        }
                    break;
                    case 0 :
                    System.out.println("Logging out...");
                    System.out.println("\u001B[33m----------------------------------------------------------------");
                    System.out.println("   \u001B[1mThank you for using the Hospital Management System. Goodbye!");
                    System.out.println("----------------------------------------------------------------\u001B[0m");
                    break;
                    default :
                    System.out.println("\u001B[31mInvalid choice. Please try again.\u001B[0m");
                
                    
    
            }
        }while(choice != 0);
    }
    private void patientMenu(Patient pat){
        int choice = -1;
        do{
            fileManager.loadAll();
            System.out.println("\n \u001b[1;34m======== Patient Menu =========\u001b[0m");
            System.out.println("1. View My Profile");
            System.out.println("2. View My Appointments");
            System.out.println("3. Book an Appointment");
            System.out.println("4. Cancel an Appointment");
            System.out.println("5. View Assigned Doctor");
            System.out.println("0. Logout");
            System.out.print("\u001b[1;34m=============================== \u001b[0m");
            System.out.println();
            System.out.print("\u001B[34mEnter your choice: \u001B[0m");
            try {
                choice = Integer.parseInt(input.nextLine().trim());
            } catch (Exception e) {
                System.out.println("\u001B[31mInvalid input. Please enter a number.\u001B[0m");
                continue;
                
            }
            
            pat = fileManager.getPacByID(pat.getId());
                if (pat == null) {
                    System.out.println("\u001B[31mError loading patient data. Please try again.\u001B[0m");
                    return;
                }
            switch (choice){
                case 1 :
                    pat.viewPInformations();
                    break;
                case 2 :
                    pat.viewAppointments();
                    break;
                    case 3 :
                        System.out.print("\u001B[34mEnter Appointment ID: \u001B[0m");
                        String appointmentId = input.nextLine().trim();
                        boolean idExists = false;
                        for (Appointment a : fileManager.appointmentsList) {
                            if (a.getId().equalsIgnoreCase(appointmentId)) {
                                System.out.println("\u001B[31mAppointment ID already exists. Please choose a different ID.\u001B[0m");
                                idExists = true;
                                break;
                           }
                        }
                        if (idExists) {
                          break;
                        }
                        String date = Admin.getValidDate();
                        String time = Admin.getValidTime();
                        Appointment newAppointment = pat.bookAppointment(appointmentId, date, time);
                        if (newAppointment != null) {
                            fileManager.addAppointment(newAppointment);
                        }
                        break;
                    case 4 :
                        System.out.print("\u001B[34mEnter Appointment ID to cancel: \u001B[0m");
                        String cancelId = input.nextLine().trim();
                        if(pat.cancelAppointment(cancelId)){
                            fileManager.updateAppointmentStatus(cancelId, "cancelled");
                            fileManager.saveAllAppointments();
                        }
                        break;
                        case 5 :
                            pat.viewAssignedDoctor();
                            break;
                    case 0 :
                    System.out.println("Logging out...");
                    System.out.println("\u001B[35m----------------------------------------------------------------");
                    System.out.println("   \u001B[1mThank you for using the Hospital Management System. Goodbye!");
                    System.out.println("----------------------------------------------------------------\u001B[0m");

                    System.out.println();
                    break;
                    default :
                    System.out.println("\u001B[31mInvalid choice. Please try again.\u001B[0m");   
                                        System.out.println();
 
            }
        } while(choice != 0);
    }
     private void loginAdmin(){
        System.out.print("\u001B[34mEnter admin username: \u001B[0m");
        String username = input.nextLine().trim();
        System.out.print("\u001B[34mEnter admin password: \u001B[0m");
        String password = input.nextLine().trim();
        if (username.equals("admin") && password.equals("admin123")) {
            System.out.println("\u001B[32mADMIN LOGIN SUCCESSFUL!\u001B[0m");
            Admin admin = new Admin("A001", "Admin User", "admin", "admin123");
            admin.displayMenu();
        } else {
            System.out.println("\u001B[31mInvalid admin credentials. Please try again.\u001B[0m");
        }
        
    }
    private void loginDoctor(){
        System.out.print("\u001B[34mEnter Username: \u001B[0m");
        String username = input.nextLine().trim();
        System.out.print("\u001B[34mEnter Password: \u001B[0m");
        String password = input.nextLine().trim();
       for (User u : fileManager.usersList) {
            if (u instanceof Doctor && u.getUsername().equalsIgnoreCase(username) && u.getPassword().equals(password)) {
                System.out.println("\u001B[32mWELCOME Dr. " + u.getName().toUpperCase() + "!\u001B[0m");
                Doctor doc = (Doctor) u;
                doctorMenu(doc);
                return;
            }
        }
        System.out.println("\u001B[31mInvalid doctor credentials. Please try again.\u001B[0m");
                            System.out.println();


    }
    private void loginPatient(){
        System.out.print("\u001B[34mEnter Username: \u001B[0m");
        String username = input.nextLine().trim();
        System.out.print("\u001B[34mEnter Password: \u001B[0m");
        String password = input.nextLine().trim();
       for (User u : fileManager.usersList) {
            if (u instanceof Patient && u.getUsername().equalsIgnoreCase(username) && u.getPassword().equals(password)) {
                System.out.println("\u001B[32mWELCOME " + u.getName().toUpperCase() + "!\u001B[0m");
                Patient pat = (Patient) u;
                patientMenu(pat);
                return;
            }
        }
        System.out.println("\u001B[31mInvalid patient credentials. Please try again.\u001B[0m");
                            System.out.println();

    }

}