package btvn.bai1;

import java.util.Date;
import java.util.Scanner;

public class Student {
    private String studentId;
    private String name;
    private Date dateOfbirth;
    private double totalAverage;

    public Student(String studentId, String name, Date dateOfbirth, double totalAverage) {
        this.studentId = studentId;
        this.name = name;
        this.dateOfbirth = dateOfbirth;
        this.totalAverage = totalAverage;
    }

    public void display(){
        System.out.println("MSV: "+studentId);
        System.out.println("Ho va Ten: "+name);
        System.out.println("Nam sinh: "+dateOfbirth);
        System.out.println("diem trung binh: "+totalAverage);
    }

    public static void main(String[] args) {
        Student s = new Student("A001","Hai Dung",new Date(),7.5);
        s.display();
    }
}
