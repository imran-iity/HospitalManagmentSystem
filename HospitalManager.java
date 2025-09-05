import java.util.*;

class HospitalManager {
    private List<Patient> patients;
    private List<Doctor> doctors;
    private List<Appointment> appointments;

    public HospitalManager() {
        patients = FileHandler.loadData("patients.dat");
        doctors = FileHandler.loadData("doctors.dat");
        appointments = FileHandler.loadData("appointments.dat");
    }

    // Patient Operations
    public void addPatient(Patient p) { patients.add(p); saveAll(); }
    public void updatePatient(int id, String name, int age) {
        for (Patient p : patients) {
            if (p.getId() == id) {
                p.setName(name);
                p.setAge(age);
            }
        }
        saveAll();
    }
    public void deletePatient(int id) { patients.removeIf(p -> p.getId() == id); saveAll(); }
    public List<Patient> getPatients() { return patients; }

    // Doctor Operations
    public void addDoctor(Doctor d) { doctors.add(d); saveAll(); }
    public void updateDoctor(int id, String name, String spec) {
        for (Doctor d : doctors) {
            if (d.getId() == id) {
                d.setName(name);
                d.setSpecialization(spec);
            }
        }
        saveAll();
    }
    public void deleteDoctor(int id) { doctors.removeIf(d -> d.getId() == id); saveAll(); }
    public List<Doctor> getDoctors() { return doctors; }

    // Appointment Operations
    public void addAppointment(Appointment a) { appointments.add(a); saveAll(); }
    public void updateAppointment(int id, String date) {
        for (Appointment a : appointments) {
            if (a.getId() == id) a.setDate(date);
        }
        saveAll();
    }
    public void deleteAppointment(int id) { appointments.removeIf(a -> a.getId() == id); saveAll(); }
    public List<Appointment> getAppointments() { return appointments; }

    private void saveAll() {
        FileHandler.saveData(patients, "patients.dat");
        FileHandler.saveData(doctors, "doctors.dat");
        FileHandler.saveData(appointments, "appointments.dat");
    }
}