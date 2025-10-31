package com.example.myeightthandroid;

public class Person {
    private long id;
    private String fullName, dob, gender, address, phone, email, occupation, company, education, notes;

    public Person() {}

    public Person(long id, String fullName, String dob, String gender, String address,
                  String phone, String email, String occupation, String company, String education, String notes) {
        this.id = id;
        this.fullName = fullName;
        this.dob = dob;
        this.gender = gender;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.occupation = occupation;
        this.company = company;
        this.education = education;
        this.notes = notes;
    }

    // getters & setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getOccupation() { return occupation; }
    public void setOccupation(String occupation) { this.occupation = occupation; }
    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }
    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
