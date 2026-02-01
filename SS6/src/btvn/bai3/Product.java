package btvn.bai3;

import java.util.Scanner;

public class Product {
    private String idProduct;
    private String nameProduct;
    private double price;

    public Product(String idProduct, String nameProduct, double price) {
        this.idProduct = idProduct;
        this.nameProduct = nameProduct;
        this.price = price;
    }

    public String getIdProduct() {
        return idProduct;
    }

    public void setIdProduct(String idProduct) {
        this.idProduct = idProduct;
    }

    public String getNameProduct() {
        return nameProduct;
    }

    public void setNameProduct(String nameProduct) {
        this.nameProduct = nameProduct;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
            System.out.println("Da cap nhat gia moi ");
        } else {
            System.out.println("Gia sp phai lon hon 0");
        }
    }

    public void display(){
        System.out.println("idProduct: "+idProduct);
        System.out.println("nameProduct: "+ nameProduct);
        System.out.println("price: "+price);
    }

    public static void main(String[] args) {
        Product p = new Product("A001","Áo",3.600);
        p.display();
    }
}
