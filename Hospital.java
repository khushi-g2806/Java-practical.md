
/* Hospital class - Management operations using Collection Framework */

package com.first;

import java.util.*;

public class Hospital {

    // List and ArrayList
    private List<Patient> patients = new ArrayList<>();
    private Collection<Patient> patientCollection = patients;

    // LinkedList
    private LinkedList<Patient> waitingPatients = new LinkedList<>();

    // Vector
    private Vector<Doctor> doctors = new Vector<>();

    // Stack
    private Stack<String> activities = new Stack<>();

    // PriorityQueue and Queue
    private PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
    private Queue<Integer> appointmentQueue = priorityQueue;

    // ArrayDeque and Deque
    private ArrayDeque<String> deskArray = new ArrayDeque<>();
    private Deque<String> serviceDesk = deskArray;

    // HashSet
    private Set<Integer> patientIds = new HashSet<>();

    // LinkedHashSet
    private LinkedHashSet<String> departments = new LinkedHashSet<>();

    // TreeSet and SortedSet
    private TreeSet<Integer> sortedIds = new TreeSet<>();
    private SortedSet<Integer> sortedPatientIds = sortedIds;

    // TreeMap, Map, SortedMap and NavigableMap
    private TreeMap<Integer, Patient> patientTreeMap = new TreeMap<>();
    private Map<Integer, Patient> patientMap = patientTreeMap;
    private SortedMap<Integer, Patient> sortedPatientMap = patientTreeMap;
    private NavigableMap<Integer, Patient> navigablePatientMap = patientTreeMap;

    // Appointments
    private List<Appointment> appointments = new ArrayList<>();

    // Add Patient
    public boolean addPatient(Patient p) {
        if (patientIds.contains(p.getPatientId())) {
            return false;
        }

        patients.add(p);
        patientIds.add(p.getPatientId());
        sortedPatientIds.add(p.getPatientId());
        patientMap.put(p.getPatientId(), p);

        activities.push("Patient Added: " + p.getPatientName());
        return true;
    }

    // Find Patient
    public void findPatient(int id) {
        Patient p = patientMap.get(id);

        if (p != null) {
            System.out.println(p);
        } else {
            System.out.println("Patient Not Found!");
        }
    }

    // Remove Patient
    public void removePatient(int id) {
        Patient p = patientMap.remove(id);

        if (p != null) {
            patients.remove(p);
            patientIds.remove(id);
            sortedPatientIds.remove(id);
            waitingPatients.remove(p);
            System.out.println("Patient Removed Successfully!");
            activities.push("Patient Removed: " + id);
        } else {
            System.out.println("Patient Not Found!");
        }
    }

    // Edit Patient
    public void editPatient(int id, String name, int age,
            String gender, String disease, String contact) {

        Patient p = patientMap.get(id);

        if (p != null) {
            p.setPatientName(name);
            p.setAge(age);
            p.setGender(gender);
            p.setDisease(disease);
            p.setContactNumber(contact);

            System.out.println("Patient Updated Successfully!");
            activities.push("Patient Updated: " + id);
        } else {
            System.out.println("Patient Not Found!");
        }
    }

    // Iterable and Collection
    public void displayPatients() {
        if (patientCollection.isEmpty()) {
            System.out.println("No Patients Available!");
            return;
        }

        System.out.println("Total Patients: " + patientCollection.size());
        displayRecords(patientCollection);
    }

    // Iterable
    public void displayRecords(Iterable<Patient> records) {
        for (Patient p : records) {
            System.out.println(p);
        }
    }

    // Add Doctor
    public boolean addDoctor(Doctor d) {
        for (Doctor doc : doctors) {
            if (doc.getDoctorId() == d.getDoctorId()) {
                return false;
            }
        }

        doctors.add(d);
        departments.add(d.getSpecialization());

        activities.push("Doctor Added: " + d.getDoctorName());
        return true;
    }

    // Find Doctor
    public void findDoctor(int id) {
        for (Doctor d : doctors) {
            if (d.getDoctorId() == id) {
                System.out.println(d);
                return;
            }
        }

        System.out.println("Doctor Not Found!");
    }

    // Display Doctors
    public void displayDoctors() {
        if (doctors.isEmpty()) {
            System.out.println("No Doctors Available!");
            return;
        }

        for (Doctor d : doctors) {
            System.out.println(d);
        }
    }

    // Book Appointment
    public boolean bookAppointment(Appointment a) {
        for (Appointment ap : appointments) {
            if (ap.getAppointmentId() == a.getAppointmentId()) {
                return false;
            }
        }

        if (!patientMap.containsKey(a.getPatientId())) {
            System.out.println("Patient ID Not Found!");
            return false;
        }

        boolean doctorFound = false;

        for (Doctor d : doctors) {
            if (d.getDoctorId() == a.getDoctorId()) {
                doctorFound = true;
                break;
            }
        }

        if (!doctorFound) {
            System.out.println("Doctor ID Not Found!");
            return false;
        }

        appointments.add(a);
        appointmentQueue.add(a.getAppointmentId());
        serviceDesk.addLast("Appointment: " + a.getAppointmentId());

        activities.push("Appointment Booked: " + a.getAppointmentId());
        return true;
    }

    // Display Appointments
    public void displayAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No Appointments Available!");
            return;
        }

        for (Appointment a : appointments) {
            System.out.println(a);
        }
    }

    // Add Patient to Waiting List
    public void addWaitingPatient(int id) {
        Patient p = patientMap.get(id);

        if (p != null) {
            waitingPatients.addLast(p);
            System.out.println("Patient Added to Waiting List!");
        } else {
            System.out.println("Patient Not Found!");
        }
    }

    // Display Waiting List
    public void displayWaitingList() {
        if (waitingPatients.isEmpty()) {
            System.out.println("Waiting List is Empty!");
            return;
        }

        displayRecords(waitingPatients);
    }

    // Display Departments
    public void displayDepartments() {
        System.out.println("Hospital Departments:");

        for (String d : departments) {
            System.out.println(d);
        }
    }

    // Display Activity History
    public void displayActivities() {
        if (activities.isEmpty()) {
            System.out.println("No Activities Available!");
            return;
        }

        System.out.println(activities);
    }

    // Display Priority Queue
    public void displayPriorityQueue() {
        System.out.println("Appointment Priority Queue: " + appointmentQueue);
    }

    // Serve Next Request
    public void serveNextRequest() {
        if (serviceDesk.isEmpty()) {
            System.out.println("No Pending Requests!");
        } else {
            System.out.println("Serving: " + serviceDesk.pollFirst());
        }
    }

    // SortedSet and NavigableMap
    public void displaySortedPatientIds() {
        if (sortedPatientIds.isEmpty()) {
            System.out.println("No Patient IDs Available!");
            return;
        }

        System.out.println("Sorted Patient IDs: " + sortedPatientIds);
        System.out.println("Map Sorted IDs: " + sortedPatientMap.keySet());
        System.out.println("Descending IDs: " + navigablePatientMap.descendingKeySet());
        System.out.println("First Patient ID: " + navigablePatientMap.firstKey());
        System.out.println("Last Patient ID: " + navigablePatientMap.lastKey());
    }
}
