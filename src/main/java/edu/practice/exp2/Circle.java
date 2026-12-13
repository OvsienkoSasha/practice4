package edu.practice.exp2;

public class Circle implements Drawable, Scalable {
    private double r;

    public Circle(double r) {
        this.r = r;
    }

    @Override
    public void draw() {
        System.out.println("Коло, радіус = " + r);
    }

    @Override
    public void scale(double k) {
        r *= k;
    }
    @Override
    public String info() {
        return Drawable.super.info() + " + " + Scalable.super.info();
    }
}