package edu.practice.exp1;

public class Main {
    public static void main(String[] args) {
        Shape c = new Circle(2);
        Shape r = new Rectangle(3, 4);
        System.out.println(c.describe());
        System.out.println(r.describe());
    }
}