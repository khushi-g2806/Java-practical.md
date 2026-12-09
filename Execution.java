
/* Hospital Management System - Main Execution Class */

package com.first;

import java.util.Scanner;

public class Execution {

    public static int readInt(Scanner sc, String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please Enter a Valid Number!");
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Hospital h = new Hospital();
        String choice;

        while (true) {

            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Patient");
            System.out.println("2. Find Patient");
            System.out.println("3. Remove Patient");
            System.out.println("4. Edit Patient");
            System.out.println("5. Add Doctor");
            System.out.println("6. Find Doctor");
            System.out.println("7. Display Doctors");
            System.out.println("8. Book Appointment");
            System.out.println("9. Display Appointments");
            System.out.println("10. Add Patient to Waiting List");
            System.out.println("11. Display Waiting List");
            System.out.println("12. Display Departments");
            System.out.println("13. Display Activity History");
            System.out.println("14. Display Priority Queue");
            System.out.println("15. Serve Next Request");
            System.out.println("16. Display Sorted Patient IDs");
            System.out.println("17. Display All Patients");
            System.out.println("Q. Exit");

            System.out.print("\nEnter Your Choice: ");
            choice = sc.nextLine();

            if (choice.equalsIgnoreCase("q")) {
                System.out.println("Exiting Hospital Management System. Goodbye!");
                break;
            }

            switch (choice) {

                case "1":
                    int pid = readInt(sc, "Enter Patient ID: ");
                    System.out.print("Enter Patient Name: ");
                    String pname = sc.nextLine();
                    int age = readInt(sc, "Enter Age: ");
                    System.out.print("Enter Gender: ");
                    String gender = sc.nextLine();
                    System.out.print("Enter Disease: ");
                    String disease = sc.nextLine();
                    System.out.print("Enter Contact Number: ");
                    String contact = sc.nextLine();

                    Patient p = new Patient(pid, pname, age, gender, disease, contact);

                    if (h.addPatient(p)) {
                        System.out.println("Patient Added Successfully!");
                    } else {
                        System.out.println("Patient ID Already Exists!");
                    }
                    break;

                case "2":
                    int findId = readInt(sc, "Enter Patient ID: ");
                    h.findPatient(findId);
                    break;

                case "3":
                    int removeId = readInt(sc, "Enter Patient ID: ");
                    h.removePatient(removeId);
                    break;

                case "4":
                    int editId = readInt(sc, "Enter Patient ID: ");
                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();
                    int newAge = readInt(sc, "Enter New Age: ");
                    System.out.print("Enter New Gender: ");
                    String newGender = sc.nextLine();
                    System.out.print("Enter New Disease: ");
                    String newDisease = sc.nextLine();
                    System.out.print("Enter New Contact: ");
                    String newContact = sc.nextLine();

                    h.editPatient(editId, newName, newAge, newGender, newDisease, newContact);
                    break;

                case "5":
                    int did = readInt(sc, "Enter Doctor ID: ");
                    System.out.print("Enter Doctor Name: ");
                    String dname = sc.nextLine();
                    System.out.print("Enter Specialization: ");
                    String specialization = sc.nextLine();
                    int experience = readInt(sc, "Enter Experience: ");
                    System.out.print("Enter Contact Number: ");
                    String dcontact = sc.nextLine();

                    Doctor d = new Doctor(did, dname, specialization, experience, dcontact);

                    if (h.addDoctor(d)) {
                        System.out.println("Doctor Added Successfully!");
                    } else {
                        System.out.println("Doctor ID Already Exists!");
                    }
                    break;

                case "6":
                    int doctorId = readInt(sc, "Enter Doctor ID: ");
                    h.findDoctor(doctorId);
                    break;

                case "7":
                    h.displayDoctors();
                    break;

                case "8":
                    int aid = readInt(sc, "Enter Appointment ID: ");
                    int apid = readInt(sc, "Enter Patient ID: ");
                    int adid = readInt(sc, "Enter Doctor ID: ");
                    System.out.print("Enter Date: ");
                    String date = sc.nextLine();
                    System.out.print("Enter Time: ");
                    String time = sc.nextLine();

                    Appointment a = new Appointment(aid, apid, adid, date, time);

                    if (h.bookAppointment(a)) {
                        System.out.println("Appointment Booked Successfully!");
                    } else {
                        System.out.println("Appointment Could Not Be Booked!");
                    }
                    break;

                case "9":
                    h.displayAppointments();
                    break;

                case "10":
                    int waitId = readInt(sc, "Enter Patient ID: ");
                    h.addWaitingPatient(waitId);
                    break;

                case "11":
                    h.displayWaitingList();
                    break;

                case "12":
                    h.displayDepartments();
                    break;

                case "13":
                    h.displayActivities();
                    break;

                case "14":
                    h.displayPriorityQueue();
                    break;

                case "15":
                    h.serveNextRequest();
                    break;

                case "16":
                    h.displaySortedPatientIds();
                    break;

                case "17":
                    h.displayPatients();
                    break;

                default:
                    System.out.println("Invalid Choice! Please Try Again.");
            }
        }

        sc.close();
    }
}
