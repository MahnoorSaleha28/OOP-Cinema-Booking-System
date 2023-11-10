package com.CinemaProject;

public abstract class Person implements Detailable{
    private long CNIC;
    private String name;
    private long phoneNumber;
    private String email;

    public Person(long CNIC, String name, long phoneNumber, String email) {
        this.CNIC = CNIC;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public Person() {
    }

    public void setCNIC(long CNIC) {
        this.CNIC = CNIC;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNumber(long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public long getCNIC() {
        return CNIC;
    }

    public String getName() {
        return name;
    }

    public long getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

}
