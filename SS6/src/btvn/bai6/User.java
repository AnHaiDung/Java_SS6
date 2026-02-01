package btvn.bai6;

import java.util.Scanner;

public class User {
    private String id;
    private String userName;
    private String password;
    private String email;

    public User(String id, String userName, String password, String email) {
        this.id = id;
        this.userName = userName;
        setPassword(password);
        setEmail(email);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if(password.trim().isEmpty()){
            System.out.println("Mật khẩu không được rỗng");
        }else{
            this.password = password;
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email.contains("@gmail")) {
            this.email = email;
        } else {
            System.out.println("email không đúng phải có @gmail");
        }
    }

    public void display() {
        System.out.println("ID       : " + id);
        System.out.println("Username : " + userName);
        System.out.println("Email    : " + email);
    }

    public static void main(String[] args) {
        User u1 = new User("U001", "haidung", "123", "dung@gmail.com");
        u1.display();

        System.out.println("");
        User u2 = new User("U002", "nguyenvana", "123456", "");
        u2.display();

        System.out.println("");
        User u3 = new User("U003", "nguyenvanb", "  ", "");
        u3.display();
    }
}
