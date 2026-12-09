
/* Patient class - Fields, Constructor, Getter, Setter and toString */

package com.first;

public class Patient {
    private int patientId;
    private String patientName;
    private int age;
    private String gender;
    private String disease;
    private String contactNumber;

    public Patient(int patientId, String patientName, int age,
            String gender, String disease, String contactNumber) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.gender = gender;
        this.disease = disease;
        this.contactNumber = contactNumber;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    @Override
    public String toString() {
        return "\nPatient ID: " + patientId +
                "\nPatient Name: " + patientName +
                "\nAge: " + age +
                "\nGender: " + gender +
                "\nDisease: " + disease +
                "\nContact Number: " + contactNumber;
    }
}
