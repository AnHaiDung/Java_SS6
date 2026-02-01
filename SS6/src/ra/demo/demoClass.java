package ra.demo;

import java.util.Date;

public class demoClass {
    // Thuộc tính
    String studentId;
    String fullName;
    Date dateOfBirth;
    String email;
    String phoneNumber;

    // Phương thức
    // Phương thức khởi tạo: constuctor là 1 phương thức đặc biệt dùng để khởi tạo đối tượng
    public demoClass(){
        // dùng để thiết lập các giá trị ban đầu cho cắc thuộc tính
        studentId = "S001";
        fullName = "Nguyen Văn A";
        email = "a@gmail.com";
        phoneNumber = "0123456789";
        dateOfBirth = new Date();
    }

    public demoClass(String studentId, String fullNameIn, String emailIn,String phoneNumberIn){
        this.studentId = studentId;
        fullName = fullNameIn;
        email = emailIn;
        phoneNumber = phoneNumberIn;
        dateOfBirth = new Date();

    }

    void checkIn(){
        System.out.println("Student "+ fullName +" check in at "+ new Date());
    }

    void doHomework(){
        System.out.println("Student "+ fullName+ " is doing homework");
    }

}
