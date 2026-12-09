
/* Doctor class - Fields, Constructor, Getter, Setter and toString */

package com.first;

public class Doctor {
    private int doctorId;
    private String doctorName;
    private String specialization;
    private int experience;
    private String contactNumber;
    public Doctor(int doctorId, String doctorName, String specialization,
            int experience, String contactNumber) {
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.specialization = specialization;
        this.experience = experience;
        this.contactNumber = contactNumber;
    }
    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }
    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public String getContactNumber() {
        return contactNumber;
    }
    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    @Override
    public String toString() {
        return "\nDoctor ID: " + doctorId +
                "\nDoctor Name: " + doctorName +
                "\nSpecialization: " + specialization +
                "\nExperience: " + experience + " years" +
                "\nContact Number: " + contactNumber;
    }
}
