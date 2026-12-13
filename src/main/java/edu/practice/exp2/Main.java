package edu.practice.exp2;

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(2);
        Drawable d = circle;
        Scalable s = circle;


        d.draw();
        s.scale(2);
        d.draw();
        System.out.println(circle.info());
    }

}