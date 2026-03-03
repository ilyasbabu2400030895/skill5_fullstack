package com.klu.SKILL_5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id;
    private String name;
    private String gender;

    @Autowired
    private Certification certification;

    public Student() {
        this.id = 30641;
        this.name = "BHANU";
        this.gender = "Male";
    }

    public void displayDetails() {
        System.out.println("Student ID   : " + id);
        System.out.println("Name         : " + name);
        System.out.println("Gender       : " + gender);
        System.out.println("Certification: " + certification);
    }
}
