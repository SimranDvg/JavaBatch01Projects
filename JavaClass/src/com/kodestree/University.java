package com.kodestree;

public class University
{
    private String universityName;
    private String universityAddress;

    public  University(String universityName, String universityAddress)
    {
        this.universityName = universityName;
        this.universityAddress = universityAddress;
    }

    //Copy Constructor
    public University(University university)
    {
        this.universityName = university.universityName;
        this.universityAddress = university.universityAddress;
    }

    public String getUniversityName() {
        return universityName;
    }

    public void setUniversityName(String universityName) {
        this.universityName = universityName;
    }

    public String getUniversityAddress() {
        return universityAddress;
    }

    public void setUniversityAddress(String universityAddress) {
        this.universityAddress = universityAddress;
    }

    @Override
    public String toString() {
        return "University{" +
                "universityName='" + universityName + '\'' +
                ", universityAddress='" + universityAddress + '\'' +
                '}';
    }
}
