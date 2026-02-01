package btvn.bai5;

import java.util.Scanner;

public class Book {
    private String title;
    private String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public void display(){
        System.out.println("Tên sách: "+ title);
        System.out.println("Tác giả: "+author);
    }

    public static void main(String[] args) {
        Book b = new Book("HoLoan","HoanLo");
        b.display();
    }
}
