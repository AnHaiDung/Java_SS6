package btvn.bai2;

import java.util.Scanner;

public class Account {
    private String username;
    private String password;
    private String email;

    public Account(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }

    public boolean changePassword(String oldPassword, String newPassword) {
        if (this.password.equals(oldPassword)) {
            this.password = newPassword;
            System.out.println("Doi thanh cong");
            return true;
        } else {
            System.out.println("Mat khau khong dung");
            return false;
        }
    }

    public void display(){
        System.out.println("username: "+username);
        System.out.println("password: "+ "*".repeat(password.length()));
        System.out.println("email: "+email);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Account acc = new Account("dung123","dung67","dung@gmail.com");
        acc.display();
        System.out.print("Nhập mật khẩu cũ: ");
        String oldPass = input.nextLine();

        System.out.print("Nhập mật khẩu mới: ");
        String newPass = input.nextLine();
        acc.changePassword(oldPass, newPass);
        acc.display();
    }
}
