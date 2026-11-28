
package hospital_project;

public class Appointment {
    private String id;
    private String doctorid;
    private String patientid;
    private String date;
    private String time;
    private String status;

    public Appointment(String id, String doctorid, String patientid, String date, String time, String status) {
        if (date == null || date.isEmpty() || time == null || time.isEmpty()) {
            throw new IllegalArgumentException("Date and time cannot be null or empty");
        }
       
        this.id = id;
        this.doctorid = doctorid;
        this.patientid = patientid;
       
        this.date = date;
        this.time = time;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getDoctorId() {
        return doctorid;
    }

    public String getPatientId() {
        return patientid;
    }

  

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getStatus() {
        return status;
    }

    public void setDoctorId(String doctorid) {
        this.doctorid = doctorid;
    }

    public void setPatientId(String patientid) {
        this.patientid = patientid;
    }

    

    public void setDate(String date) {
        this.date = date;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setStatus(String newstatus) {
        if (this.status.equalsIgnoreCase("Cancelled") && (newstatus.equalsIgnoreCase("Completed") || newstatus.equalsIgnoreCase("Confirmed") )) {
            System.out.println("Error: A cancelled appointment cannot be marked as " + newstatus + ".");
            return;
        }
        this.status = newstatus;
    }
    public String toString(){
        return  id +","+doctorid+","+patientid+","+date+","+time+","+status;
    }

}
