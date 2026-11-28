
package hospital_project;

import java.util.ArrayList;
public class Patient extends  User {
    private int    age;
    private String gender;
    private String phoneNumber;
    private Doctor assignedDoctor;
    private String medicalCondition;
    static String RED = "\u001B[31m";
    static String GREEN = "\u001B[32m";
    static String YELLOW = "\u001B[33m";
    static String BLUE = "\u001B[34m";
    static String RESET = "\u001B[0m";

    private ArrayList<Appointment> appointments;
    
       public Patient(){
       } 
        public Patient(String id, String name, String username, String password, int age, String gender, String phoneNumber,String medicalCondition) {
        super(id, name, username, password);
        this.age              = age;
        this.gender           = gender;
        this.phoneNumber      = phoneNumber;
        this.medicalCondition = medicalCondition;
        this.assignedDoctor   = null;
        this.appointments     = new ArrayList<>();
        setRole(3);
    }

         public Patient(String id, String name, String username, String password, int age, String gender, String phoneNumber,String medicalCondition,Doctor assignedDoctor) {
        super(id, name, username, password);
        this.age              = age;
        this.gender           = gender;
        this.phoneNumber      = phoneNumber;
        this.medicalCondition = medicalCondition;
        this.assignedDoctor   = assignedDoctor;
        this.appointments     = new ArrayList<>();
        setRole(3);
    }
               
        public int    getAge() {
               return age; 
        }   
        public String getGender(){
            return gender; 
        }
        public String getPhoneNumber(){
            return phoneNumber;
        }
        public Doctor getAssignedDoctor(){ 
            return assignedDoctor; 
        }
        public ArrayList<Appointment> getAppointments() {
            return appointments; 
        }
        public String getMedicalCondition(){
            return medicalCondition;
        }

         public void setAge(int age){
             this.age = age;
         }
         public void setGender(String gender) {
             this.gender = gender;
         }
         public void setPhoneNumber(String phoneNumber){ 
             this.phoneNumber = phoneNumber; 
         }
         public void setAssignedDoctor(Doctor doctor){ 
             this.assignedDoctor = doctor; 
         }
         
         public void addAppointment(Appointment appointment) {
           appointments.add(appointment);
    }

        public void removeAppointment(Appointment appointment) {
          appointments.remove(appointment);
    }
     
        
           public void viewPInformations() {
        System.out.println("\n" + BLUE + "------------ Patient Informations -------------" + RESET);
        System.out.println("ID       : " + getId());
        System.out.println("Name     : " + getName());
        System.out.println("Username : " + getUsername());
        System.out.println("Age      : " + age);
        System.out.println("Gender   : " + gender);
        System.out.println("Phone    : " + phoneNumber);
        System.out.println("Condition: " + medicalCondition);
        if (assignedDoctor != null) {
            System.out.println("Doctor   : "+ assignedDoctor.getName());
        } else {
            System.out.println("Doctor   : " + RED + "Not assigned yet" + RESET);
        }
         System.out.println(BLUE + "------------------------------------------------" + RESET);
}
     public void viewAssignedDoctor() {
        System.out.println("\n" + BLUE + "------------- Assigned Doctor -----------------" + RESET);
        if (assignedDoctor == null) {
            System.out.println(RED + "YOU HAVE NOT BEEN ASSIGNED TO A DOCTOR YET." + RESET);
        } else {
            System.out.println("Doctor ID       : " + assignedDoctor.getId());
            System.out.println("Name            : " + assignedDoctor.getName());
            System.out.println("Specialization  : " + assignedDoctor.getSpecialization());
            System.out.println("Department      : " + assignedDoctor.getDepartment());
            System.out.println("Phone           : " + assignedDoctor.getPhoneNumber());
        }
        System.out.println(BLUE + "-------------------------------------------------" + RESET);
    }
     
     
     public void viewAppointments() {
        System.out.println("\n" + BLUE + "-------------- My Appointments ----------------" + RESET);
        if (appointments.isEmpty()) {
            System.out.println(RED + "No appointments found." + RESET);
        } else {
            for (Appointment a : appointments) {
                System.out.println("ID: "     + a.getId()
                        + "  Date: "  + a.getDate()
                        + "  Time: "  + a.getTime()
                        + "  Doctor: "+ a.getDoctorId()
                        + "  Status: "+ a.getStatus());
            }
        }
        System.out.println(BLUE + "-------------------------------------------------" + RESET);
    }
     
     
     public Appointment bookAppointment(String appointmentId, String date, String time) {
        if (assignedDoctor == null) {
            System.out.println(RED + "Error: You must be assigned to a doctor before booking." + RESET);
            return null;
        }
        if (date == null || date.equals("")) {
            System.out.println(RED + "Error: Appointment date cannot be empty." + RESET);
            return null;
        }
        if (time == null || time.equals("")) {
            System.out.println(RED + "Error: Appointment time cannot be empty." + RESET);
            return null;
        }
        for (Appointment existing : assignedDoctor.getAppointments()) {
            if (existing.getDate().equals(date) && existing.getTime().equals(time)) {
                System.out.println(RED + "Error: Dr. " + assignedDoctor.getName()
                        + " already has an appointment on " + date + " at " + time + "." + RESET);
                return null;
            }
        }
 
        Appointment newAppointment = new Appointment(
                appointmentId, assignedDoctor.getId(), getId(),
                date, time, "Confirmed"
        );
 
        this.addAppointment(newAppointment);
        assignedDoctor.getAppointments().add(newAppointment);
 
        System.out.println(GREEN + "Appointment booked successfully! ID: " + appointmentId + RESET);
        return newAppointment;
    }
     
     
        public boolean cancelAppointment(String appointmentId) {
        Appointment target = null;
        for (Appointment a : appointments) {
            if (a.getId().equalsIgnoreCase(appointmentId)) {
                target = a;
                break;
            }
        }
        if (target == null) {
            System.out.println(RED + "Error: Appointment " + appointmentId + " not found in your records." + RESET);
            return false;
        }
        if (target.getStatus().equalsIgnoreCase("Completed")) {
            System.out.println(RED + "Error: Cannot cancel a completed appointment." + RESET);
            return false;
        }
        if (target.getStatus().equalsIgnoreCase("Cancelled")) {
            System.out.println(YELLOW + "This appointment is already cancelled." + RESET);
            return false;
        }
        target.setStatus("Cancelled");
        System.out.println(GREEN + "Appointment " + appointmentId + " has been cancelled." + RESET);
        return true;
    }
    public String getDoctorID() {
    if (this.assignedDoctor == null) return null;
    return this.assignedDoctor.getId();
}

    public void setMedicalCondition(String medicalCondition) {
        this.medicalCondition = medicalCondition;
    }

}