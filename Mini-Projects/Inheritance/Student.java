package Inheritance;

import java.time.LocalDate;

public class Student extends Person{
	private String StuID;
    private String major;
    private  int NoS = 0;

    Student(String name, int yearOfBirth, String StuID,String major, int NoS) {
        super(name, yearOfBirth);
        this.major = major;
        this.StuID = StuID;
        this.NoS = NoS;
    }
    public String getStuID() {
        return StuID;
    }

    public void setStuID(String stuID) {
        this.StuID = stuID;
    }
    
    public void setNoS(int nos) {
        this.NoS = nos;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public  int getNos() {
        return NoS;
    }

    public void printInfo() {
        super.printInfo();
        System.out.println("ID Number: " + StuID);
        System.out.println("Major: " + major);
        System.out.println("No of Student: " + NoS);
        System.out.println("Incremented number is " + ++NoS);
    }
}

