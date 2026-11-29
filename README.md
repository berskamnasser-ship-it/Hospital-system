# Hospital Appointment Management System

A console-based hospital system written in **Java** that manages appointments between patients and doctors. It enforces two core booking rules:

1. **A patient can only book with the doctor they are assigned to.** A patient registered with one doctor cannot book with another.
2. **A doctor cannot be double-booked.** A time slot that is already taken cannot be booked again.

Data is stored in plain text files, so no database or external library is needed.

---

## Features

### Admin
- Add doctors and register patients
- Assign a patient to a doctor (with an override confirmation when the patient already has a doctor)
- Create appointments on behalf of a patient
- View all doctors, patients and appointments
- Search a patient or doctor by ID
- Generate a hospital report: totals, appointment counts by status, and the top 3 busiest doctors
- Save data manually

### Doctor
- View their profile
- View their assigned patients
- View their appointments
- Update an appointment status (`Confirmed`, `Completed`, `Cancelled`)

### Patient
- View their profile and assigned doctor
- View their appointments
- Book an appointment with their assigned doctor
- Cancel an appointment

### General
- Role-based login (Admin / Doctor / Patient)
- Input validation for dates, times, ages, genders and empty fields
- Flexible input: dates like `01062026` or `1/6/2026`, times like `1000` or `10:00`
- Colored console output
- Data is loaded from and saved to text files automatically

---

## Business Rules

| Rule | Behavior |
|------|----------|
| Patient must have a doctor | A patient with no assigned doctor cannot book. |
| Patient can only book their own doctor | Patients cannot choose a doctor. Bookings always go to the assigned doctor. The admin flow rejects any other doctor with `Patient is not assigned to this doctor!`. |
| No double booking | A doctor cannot have two appointments at the same date and time. |
| Status transitions | A `Cancelled` appointment cannot be changed back to `Confirmed` or `Completed`. A `Completed` appointment cannot be cancelled by the patient. |
| Re-assigning a patient | Changing a patient's doctor cancels their existing appointment with the previous doctor. |
| Validation | Year must be 2026 or later. Hour is 0-23 and minute is 0-59. Age is 0-150. Gender is Male or Female. Appointment IDs must be unique. |

---

## Project Structure

```
.
├── Main.java            # Entry point
├── HospitalSystem.java  # Main menu, login, doctor and patient menus
├── User.java            # Abstract base class (id, name, username, password, role)
├── Admin.java           # Admin menu and admin operations
├── Doctor.java          # Doctor model and doctor actions
├── Patient.java         # Patient model, booking and cancelling logic
├── Appointment.java     # Appointment model and status handling
├── fileManager.java     # Loading, saving and lookups for all data files
├── doctors.txt          # Doctor records
├── patients.txt         # Patient records
├── appointments.txt     # Appointment records
└── users.txt            # Login credentials and roles
```

### Class overview

```
User (abstract)
├── Admin
├── Doctor    ── has many Patients and Appointments
└── Patient   ── has one assigned Doctor and many Appointments

Appointment ── links one Doctor and one Patient
fileManager ── static storage layer shared by every class
```

---

## Data Files

All files are comma-separated, one record per line.

| File | Format |
|------|--------|
| `doctors.txt` | `id,name,specialization,department,phone` |
| `patients.txt` | `id,name,age,gender,phone,medicalCondition,doctorId` (`doctorId` is empty if unassigned) |
| `appointments.txt` | `id,doctorId,patientId,date,time,status` |
| `users.txt` | `id,name,username,password,role` |

Example:

```
A001,D001,P001,1/6/2026,10:00,Confirmed
```

> Avoid commas inside field values, since the files are split on `,`.

---

## Getting Started

### Requirements
- Java JDK 8 or later (developed and tested with JDK 21)

### Compile and run

The `.txt` data files are read from the **current working directory**, so run the program from the folder that contains them.

```bash
# 1. Compile (from the project folder)
javac -d out *.java

# 2. Run (from the same folder, so the .txt files are found)
java -cp out hospital_project.Main
```

If the data files are missing, the program creates empty ones on first run.

### Using an IDE
Create a package named `hospital_project`, put all `.java` files in it, place the `.txt` files in the project root, and run `Main`.

---

## Usage

### Main menu

```
======= Hospital Management System =======
1. Login as Admin
2. Login as Doctor
3. Login as Patient
0. Exit
```

### Demo accounts

These come from the included sample data and are for demonstration only.

| Role | Username | Password |
|------|----------|----------|
| Admin | `admin` | `admin123` |
| Doctor (Ahmed Hassan, D001) | `Ahmed` | `pass1` |
| Doctor (Sara Mohamed, D002) | `sara` | `sara12` |
| Patient (Omar Samir, P001, assigned to D001) | `om` | `omar13` |
| Patient (Lina Hassan, P004, no doctor) | `username3` | `pass3` |

### Example session

A patient with an assigned doctor books a slot that is already taken, then a free one:

```
Enter your choice: 3
Enter Appointment ID: A100
Enter Date (Day/Month/Year): 1/6/2026
Enter Time (HHMM or HH:MM): 10:00
Error: Dr. Ahmed Hassan already has an appointment on 1/6/2026 at 10:00.

Enter your choice: 3
Enter Appointment ID: A101
Enter Date (Day/Month/Year): 10/6/2026
Enter Time (HHMM or HH:MM): 09:00
Appointment booked successfully! ID: A101
```

A patient without a doctor tries to book:

```
Error: You must be assigned to a doctor before booking.
```

The admin tries to create an appointment with a doctor who is not the patient's doctor:

```
Patient is not assigned to this doctor!
```

---

## Testing Notes

The rules were checked by running the compiled program against the sample data:

| Scenario | Result |
|----------|--------|
| Unassigned patient tries to book | Rejected |
| Patient books a slot the doctor already has | Rejected |
| Patient books a free slot with their doctor | Booked and saved to `appointments.txt` |
| Admin creates an appointment with a non-assigned doctor | Rejected |
| Admin double-books an occupied slot | Rejected |
| Doctor marks an appointment `Completed` | Updated and saved |

---

## Known Limitations

These were found while testing and are worth fixing:

- **Date format can bypass the double-booking check.** Slots are compared as plain text, so `01/06/2026` and `1/6/2026` are treated as different dates, and the same slot can be booked twice. The same applies to `9:00` vs `09:00`. Normalizing dates and times before comparing would fix this.
- **Inconsistent handling of cancelled slots.** The admin flow frees a slot once its appointment is cancelled, but the patient booking flow still treats a cancelled appointment as occupying the slot.
- **Re-assigning a patient can cancel a completed appointment.** The check in `Admin.assignPatientToDoctor` compares an appointment ID to the text `"completed"` instead of its status, so completed appointments are cancelled too.
- **Status text is inconsistent** (`cancelled` vs `Cancelled`, `confirmed` vs `Confirmed`) across different code paths. Comparisons ignore case, so behavior is fine, but the saved files are mixed.
- **Security:** passwords are stored in plain text and the admin credentials are hard-coded. This is acceptable for a learning project, not for real use.

---

## Possible Improvements

- Use `LocalDate` and `LocalTime` for dates and times
- Let patients view the doctor's free slots before booking
- Hash passwords
- Replace text files with a database (SQLite or MySQL)
- Add unit tests for the booking rules
- Add a simple GUI (JavaFX or Swing)

---

## Tech Stack

- Java (OOP: inheritance, abstraction, encapsulation)
- Collections (`ArrayList`)
- File I/O (`Scanner`, `FileWriter`)
- ANSI escape codes for colored output

## Team
Built as a Team Project with: Basmalah, Jana Mohamed , jana Adel , Alaa

## My Contrbution
Berskam Nasser: Hospital-System class
