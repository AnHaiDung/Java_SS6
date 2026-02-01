package ra.demo;

import java.util.Date;

public class demo {
    public static void main(String[] args) {
//        Khởi tạo đối tượng
        demoClass student = new demoClass();
        student.studentId = "S001";
        student.fullName = "NguyenVanA";
        student.email = "a@gmail.com";
        student.phoneNumber = "0123456789";
        student.dateOfBirth = new Date();
        student.checkIn();
        student.doHomework();
//        Object và Isntance
//        ra.demo.demoClass s2 = student;
        demoClass s2 = new demoClass("S002","Tran Thi B","b@gmail.com","0123456788");

        System.out.println(s2.fullName);
    }
}
