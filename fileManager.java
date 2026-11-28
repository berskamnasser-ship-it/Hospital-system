package hospital_project;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
public class fileManager {
    // Reset
    public static final String RESET = "\u001B[0m";

    // Regular Text Colors
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";

    static ArrayList<Doctor>      doctorsList      = new ArrayList<>();
    static ArrayList<Patient>     patientsList     = new ArrayList<>();
    static ArrayList<Appointment> appointmentsList = new ArrayList<>();
    static ArrayList<User>        usersList        = new ArrayList<>();

    private static int counterDoc = 0;
    private static int counterPat = 0;

    // ========================== FILE CREATION ==========================

    public static void create(String fileName) {
        try {
            File newFile = new File(fileName);
            if (newFile.createNewFile()) {
                System.out.println(Admin.GREEN + "File created: " + newFile.getName()+Admin.RESET);
            }
        } catch (IOException e) {
            System.out.println(RED+"Error creating file '" + fileName + "': " + e.getMessage()+RESET);
        }
    }

    // ========================== LOAD METHODS ==========================
    //--------------------------- DOCTOR -------------------------------

    public static ArrayList<Doctor> loadDocData() {
        try (Scanner docReader  = new Scanner(new File("doctors.txt"));
             Scanner userReader = new Scanner(new File("users.txt"))) {
            ArrayList<String[]> usersData = new ArrayList<>();
            doctorsList.clear();

            while (userReader.hasNextLine()) {
                String line = userReader.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length < 5) continue;
                usersData.add(data);
            }

            while (docReader.hasNextLine()) {
                String line = docReader.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] docData = line.split(",");
                if (docData.length < 5) continue;

                String[] matchedUser = findUserById(usersData, docData[0]);

                String username;
                String password;
                if (matchedUser != null) {
                    username = matchedUser[2];
                    password = matchedUser[3];
                } else {
                    int idx = ++counterDoc;
                    username = "username" + idx;
                    password = "pass"     + idx;
                }

                Doctor doc = new Doctor(
                        docData[0], docData[1],
                        username,   password,
                        docData[2], docData[3], docData[4]);

                doctorsList.add(doc);
                usersList.add(doc);
            }

        } catch (FileNotFoundException e) {
            System.out.println(RED+"doctors.txt or users.txt not found. Creating files."+RESET);
            create("doctors.txt");
            create("users.txt");
        }
        return doctorsList;
    }
 //--------------------------- PATIENT -------------------------------
    public static ArrayList<Patient> loadPatData() {
        try (Scanner patientReader = new Scanner(new File("patients.txt"));
             Scanner userReader    = new Scanner(new File("users.txt"))) {
            ArrayList<String[]> usersData = new ArrayList<>();
            patientsList.clear();

            while (userReader.hasNextLine()) {
                String line = userReader.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length < 5) continue;
                usersData.add(data);
            }

            while (patientReader.hasNextLine()) {
                String line = patientReader.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] patientData = line.split(",");
                if (patientData.length < 6) continue;

                String[] matchedUser = findUserById(usersData, patientData[0]);

                String username;
                String password;
                if (matchedUser != null) {
                    username = matchedUser[2];
                    password = matchedUser[3];
                } else {
                    int idx = ++counterPat;
                    username = "username" + idx;
                    password = "pass"     + idx;
                }

                int age = 0;
                try {
                    age = Integer.parseInt(patientData[2].trim());
                } catch (NumberFormatException e) {
                    System.out.println(RED+"Warning: Invalid age '" + patientData[2]
                            + "' for patient " + patientData[0] + ". Defaulting to 0." + RESET);
                            updatePatient(patientData[0]);
                }

                Doctor assignedDoc = null;
                if (patientData.length >= 7 && !patientData[6].trim().isEmpty()) {
                    assignedDoc = getDocByID(patientData[6].trim());
                }

                Patient patient = new Patient(
                        patientData[0], patientData[1],
                        username,       password,
                        age,
                        patientData[3], patientData[4], patientData[5],
                        assignedDoc);

                if (assignedDoc != null && !assignedDoc.getPatients().contains(patient)) {
                    assignedDoc.getPatients().add(patient);
                }

                patientsList.add(patient);
                usersList.add(patient);
            }

        } catch (FileNotFoundException e) {
            System.out.println(RED+"patients.txt or users.txt not found. Creating files."+RESET);
            create("patients.txt");
            create("users.txt");
        }
        return patientsList;
    }
 //--------------------------- APPOINTMENTS -------------------------------
    public static ArrayList<Appointment> loadAppData() {
        try (Scanner reader = new Scanner(new File("appointments.txt"))) {
            appointmentsList.clear();

            while (reader.hasNextLine()) {
                String line = reader.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length < 6) continue;

                Appointment app = new Appointment(
                        data[0], data[1], data[2],
                        data[3], data[4], data[5]);

                appointmentsList.add(app);

                if(getPacByID(data[2]) == null){
                    if(data[5].equalsIgnoreCase("Confirmed")){
                    System.out.println(Admin.RED + "Patient " + data[2] + " doesn't exist");
                    System.out.println(Admin.RED+ "cancelling the appointment..");
                    updateAppointmentStatus(data[0], "cancelled");
                }
                }

                else if(getPacByID(data[2]).getAssignedDoctor() != getDocByID(data[1])){
                    if(data[5].equalsIgnoreCase("Confirmed")){
                    System.out.println(Admin.RED + "Patient " + data[2] + " is not assigned to doctor " + data[1]);
                    System.out.println(Admin.RED+ "cancelling the appointment..");
                    updateAppointmentStatus(data[0], "cancelled");
                    }

                }

                Doctor doc = getDocByID(data[1]);
                if (doc != null && !doc.getAppointments().contains(app)) {
                    doc.getAppointments().add(app);
                }

                Patient pat = getPacByID(data[2]);
                if (pat != null && !pat.getAppointments().contains(app)) {
                    pat.getAppointments().add(app);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println(RED+"appointments.txt not found. Creating file."+RESET);
            create("appointments.txt");
        }
        saveAllAppointments();
        return appointmentsList;
    }
 //--------------------------- USERS -------------------------------
    public static ArrayList<User> loadUsers() {
        try (Scanner reader = new Scanner(new File("users.txt"))) {

            while (reader.hasNextLine()) {
                String line = reader.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length < 5) continue;

                String role = data[4].trim().toLowerCase();

                switch (role) {
                    case "doctor":
                        Doctor doc = getDocByID(data[0]);
                        if (doc != null) {
                            doc.setUsername(data[2]);
                            doc.setPassword(data[3]);
                        }
                        break;

                    case "patient":
                        Patient pat = getPacByID(data[0]);
                        if (pat != null) {
                            pat.setUsername(data[2]);
                            pat.setPassword(data[3]);
                        }
                        break;

                    default:
                        System.out.println(RED+"Unknown role for user ID: " + data[0] + role+RESET);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println(RED+"users.txt not found. Creating file."+RESET);
            create("users.txt");
        }
        return usersList;
    }
 //--------------------------- ALL -------------------------------
    public static void loadAll() {

        usersList.clear();

        loadDocData();
        loadPatData();
        loadAppData();
        loadUsers();
        saveUsers();
    }

    // ========================== SAVE METHODS ==========================
 //--------------------------- DOCTOR -------------------------------
    public static void saveAllDoctors() {
        try (FileWriter writer = new FileWriter("doctors.txt", false)) {
            for (Doctor d : doctorsList) {
                writer.write(d.getId()             + ","
                           + d.getName()           + ","
                           + d.getSpecialization() + ","
                           + d.getDepartment()     + ","
                           + d.getPhoneNumber()    + "\n");
            }
        } catch (IOException e) {
            System.out.println(RED+"Error saving doctors: " + e.getMessage()+RESET);
        }
    }
 //--------------------------- PATIENTS -------------------------------
    public static void saveAllPatients() {
        try (FileWriter writer = new FileWriter("patients.txt", false)) {
            for (Patient p : patientsList) {
                String docId = (p.getAssignedDoctor() != null)
                        ? p.getAssignedDoctor().getId()
                        : "";
                writer.write(p.getId()                + ","
                           + p.getName()              + ","
                           + p.getAge()               + ","
                           + p.getGender()            + ","
                           + p.getPhoneNumber()       + ","
                           + p.getMedicalCondition()  + ","
                           + docId                    + "\n");
            }
        } catch (IOException e) {
            System.out.println(RED+"Error saving patients: " + e.getMessage()+RESET);
        }
    }
 //--------------------------- APPOINTMENTS -------------------------------
    public static void saveAllAppointments() {
        try (FileWriter writer = new FileWriter("appointments.txt", false)) {
            for (Appointment a : appointmentsList) {
                //if(getAppByIDs(data[1], data[2]) == null) continue;
                writer.write(a.getId()        + ","
                           + a.getDoctorId()  + ","
                           + a.getPatientId() + ","
                           + a.getDate()      + ","
                           + a.getTime()      + ","
                           + a.getStatus()    + "\n");
            }
        } catch (IOException e) {
            System.out.println(RED+"Error saving appointments: " + e.getMessage()+RESET);
        }
    }
 //--------------------------- DOCTOR -------------------------------
    public static void saveUsers() {
        try (FileWriter writer = new FileWriter("users.txt", false)) {
            for (User u : usersList) {
                writer.write(u.getId()       + ","
                           + u.getName()     + ","
                           + u.getUsername() + ","
                           + u.getPassword() + ","
                           + u.getRole()     + "\n");
            }
        } catch (IOException e) {
            System.out.println(RED+"Error saving users: " + e.getMessage()+RESET);
        }
    }
 //--------------------------- ALL -------------------------------
    public static void saveAll() {
        saveAllDoctors();
        saveAllPatients();
        saveAllAppointments();
        saveUsers();
    }

    // ======================= GET OBJECT =======================

    public static boolean isAvailable(String docID, String date, String time) {
        for (Appointment a : appointmentsList) {
            if (a.getDoctorId().equalsIgnoreCase(docID)
                    && a.getDate().equalsIgnoreCase(date)
                    && a.getTime().equalsIgnoreCase(time)
                    && !a.getStatus().equalsIgnoreCase("Cancelled")) {
                return false;
            }
        }
        return true;
    }
 //--------------------------- DOCTOR -------------------------------
    public static Doctor getDocByID(String id) {
        for (Doctor d : doctorsList) {
            if (d.getId().equalsIgnoreCase(id)) return d;
        }
        return null;
    }
 //--------------------------- PATIENT -------------------------------
    public static Patient getPacByID(String id) {
        for (Patient p : patientsList) {
            if (p.getId().equalsIgnoreCase(id)) return p;
        }
        return null;
    }
 //--------------------------- APPOINTMENT -------------------------------
    public static Appointment getappByID(String id) {
        for (Appointment a : appointmentsList) {
            if (a.getId().equalsIgnoreCase(id)) return a;
        }
        return null;
    }
    public static String getAppByIDs(String patID, String docID) {
        for (Appointment a : appointmentsList) {
            if (a.getDoctorId().equalsIgnoreCase(docID)
                    && a.getPatientId().equalsIgnoreCase(patID)) {
                return a.getId();
            }
        }
        return null;
    }

    // ========================= SEARCH ============================

    public static void viewAll(String file) {
        try (Scanner reader = new Scanner(new File(file))) {
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println(RED+"File not found: " + file+RESET);
        }
    }
 //--------------------------- DOCTOR -------------------------------
    public static void searchDoctorByID(String id) {
        Doctor d = getDocByID(id);
        if (d != null) {
            System.out.println(GREEN+"\n--- Doctor Found ---"+RESET);
            d.viewDoctorInfo();
            d.viewAppointments();
            d.viewPatients();
        } else {
            System.out.println(RED+"Doctor with ID '" + id + "' not found."+RESET);
        }
    }
 //--------------------------- PATIENT -------------------------------
    public static void searchPatientByID(String id) {
        Patient p = getPacByID(id);
        if (p != null) {
            System.out.println(GREEN+"\n--- Patient Found ---"+RESET);
            p.viewPInformations();
        } else {
            System.out.println(RED+"Patient with ID '" + id + "' not found."+RESET);
        }
    }

    // ========================= ADD METHODS ========================
 //--------------------------- DOCTOR -------------------------------
    public static void addDoctor(Doctor doctor) {
        doctorsList.add(doctor);
        usersList.add(doctor);
        saveAllDoctors();
        saveUsers();
    }
 //--------------------------- PATIENT -------------------------------
    public static void addPatient(Patient patient) {
        patientsList.add(patient);
        usersList.add(patient);
        saveAllPatients();
        saveUsers();
    }
 //--------------------------- APPOINTMENT -------------------------------
    public static void addAppointment(Appointment appointment) {
        appointmentsList.add(appointment);

        Doctor doc = getDocByID(appointment.getDoctorId());
        if (doc != null && !doc.getAppointments().contains(appointment)) {
            doc.getAppointments().add(appointment);
        }

        Patient pat = getPacByID(appointment.getPatientId());
        if (pat != null && !pat.getAppointments().contains(appointment)) {
            pat.getAppointments().add(appointment);
        }

        saveAllAppointments();
    }

    // ====================== UPDATE METHODS ========================
 //--------------------------- UPDATE APP -------------------------------
    public static boolean updateAppointmentStatus(String appID, String newStatus) {
        
        Appointment app = getappByID(appID);
        if (app == null) {
            System.out.println(RED+"Appointment ID '" + appID + "' not found."+RESET);
            return false;
        }
        if (!newStatus.equalsIgnoreCase("Confirmed")&& !newStatus.equalsIgnoreCase("Completed") && !newStatus.equalsIgnoreCase("Cancelled")) {
            System.out.println(RED+"Invalid status."+RESET);
            return false;
        }
        if (app.getStatus().equalsIgnoreCase("Cancelled") && (newStatus.equalsIgnoreCase("Completed") || newStatus.equalsIgnoreCase("Confirmed") )) {
            System.out.println(RED+"Error: A cancelled appointment cannot be marked as " + newStatus + "."+RESET);
            return false;
        }
         
        app.setStatus(newStatus);
        System.out.println(GREEN+"Appointment status updated to: " + newStatus+RESET);
        return true;
    }
 //--------------------------- ASSIGN -------------------------------
    public static void assignPatientToDoctor(Patient pat, Doctor doc) {
        if (pat.getAssignedDoctor() != null) {
            pat.getAssignedDoctor().getPatients().remove(pat);
        }
        pat.setAssignedDoctor(doc);
        doc.getPatients().add(pat);
        saveAllPatients();
        System.out.println(GREEN+"Patient " + pat.getName() + " assigned to Dr. " + doc.getName()+RESET);
    }

    // ======================== HELPERS =====================
    private static String[] findUserById(ArrayList<String[]> usersData, String id) {
        for (String[] row : usersData) {
            if (row[0].equalsIgnoreCase(id)) return row;
        }
        return null;
    }

    public static void updatePatient(String patID){
        ArrayList<String> lines = new ArrayList<>();
            try(Scanner reader = new Scanner(new File("patients.txt"))) {
                while(reader.hasNextLine()){
                    String line = reader.nextLine();
                    String l[] = line.split(",");
                    if(l[0].equalsIgnoreCase(patID)){
                        l[2] = "0";
                        line = String.join(",", l);       
                    } 
                    lines.add(line);
                }    
            }
            catch (FileNotFoundException e) {
                System.out.println(RED + "File not found."+RESET);
            }
            try(FileWriter patients = new FileWriter("patients.txt" , false)){
                for(String line : lines){
                    patients.write(line + "\n"); 
                }
            }
            catch (Exception e) {
                System.out.println(RED +"Error writing file: " + e.getMessage()+RESET);
            }
        }
    }
