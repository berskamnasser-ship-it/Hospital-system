package hospital_project;
import java.util.ArrayList;
public class Doctor extends User {

private String specialization;
private String department;
private String phoneNumber;
static String RED = "\u001B[31m";
static String GREEN = "\u001B[32m";
static String YELLOW = "\u001B[33m";
static String BLUE = "\u001B[34m";
static String RESET = "\u001B[0m";


private ArrayList<Patient> patients; 
private ArrayList<Appointment> appointments;

private static int counter = 1;

public String getSpecialization() { 
    return specialization;
}
public void setSpecialization(String s) { 
    this.specialization = s; 
}

    public ArrayList<Appointment> getAppointments() {
        return appointments;
    }

    public ArrayList<Patient> getPatients() {
        return patients;
    }
    



public String getDepartment() { 
    return department; 
}
public void setDepartment(String d) { 
    this.department = d; 
}

public String getPhoneNumber() { 
    return phoneNumber; 
}
public void setPhoneNumber(String p) { 
    this.phoneNumber = p; 
}

   public Doctor(){
     super();

    this.patients = new ArrayList<>();
    this.appointments = new ArrayList<>();
   }

public Doctor(String id, String name, String username, String password, String specialization, String department, String phoneNumber) {
    super(id , name, username, password);
    setRole(2);
    this.specialization = specialization;
    this.department = department;
    this.phoneNumber = phoneNumber;
    this.patients = new ArrayList<>();
    this.appointments = new ArrayList<>();
}

   public void viewDoctorInfo(){
    System.out.println(YELLOW + "---------------------------------" + RESET);
     System.out.println("Doctor ID : "+ getId());
     System.out.println("Doctor Name : "+ getName());
     System.out.println("Specialization : "+ specialization);
     System.out.println("Department : " + department);
     System.out.println("Phone : " + phoneNumber);
     System.out.println(YELLOW + "---------------------------------" + RESET);

}

public void viewPatients() {
    if (patients.isEmpty()) {
        System.out.println(RED + "No patients assigned." + RESET);
        return;
    }
    for (Patient p : patients) {
        System.out.println(p.getId() + " - " + p.getName());
    }
}

public void viewAppointments() {
    if (appointments.isEmpty()) {
        System.out.println(RED + "No appointments." + RESET);
        return;
    }
    for (Appointment a : appointments) {
        System.out.println(a);
    }
}

public boolean updateAppointmentStatus(String appointmentId, String status) {
    if (!status.equalsIgnoreCase("Confirmed") && !status.equalsIgnoreCase("Completed") && !status.equalsIgnoreCase("Cancelled")) {
        System.out.println(RED + "Invalid status :(" + RESET);
        return false;
    }
    for (Appointment a : appointments) {
        if (a.getId().equals(appointmentId)) {
            if(a.getStatus().equalsIgnoreCase("Cancelled")){
                System.out.println(RED + "Cancelled appointments can't be changes to " + status + " :(" + RESET);
                return false;
             }
            a.setStatus(status);
            System.out.println(GREEN + "Status updated successfully :)" + RESET);
            return true;
        }
    }
   
    System.out.println(RED + "Appointment not found!" + RESET);
    return false;
}

public void addPatient(Patient p) {
    if (!patients.contains(p)) {
        patients.add(p);
    }
   }
private boolean available;
public boolean isAvailable() {
    return available;
}

public void setAvailable(boolean available) {
    this.available = available;
}}