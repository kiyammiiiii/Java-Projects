package Inheritance;

import java.time.LocalDate;

public class Person {
	
	private String name;
    private int YOB;
	
	public Person(String name, int yearOfBirth) {
        this.name = name;
        this.YOB = yearOfBirth;
    }

    public String getName() {
        return name;
    }

    public int getYearOfBirth() {
        return YOB;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setYearOfBirth(int yearOfBirth) {
        this.YOB = yearOfBirth;
    }
    
    public int calculateAge() {
        LocalDate today = LocalDate.now();
        int currentYear = today.getYear();
        return currentYear - YOB;
    }

    public void printInfo() {
        System.out.println("Name: " + name);
        System.out.println("Year of Birth: " + YOB);
        System.out.println("Age: " + calculateAge());
    }

  
}
	


