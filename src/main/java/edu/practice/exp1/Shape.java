package edu.practice.exp1;

public abstract class Shape {
    public abstract double area();

    public String describe() {
        return getClass().getSimpleName() + ", площа = " + String.format("%.2f", area());
    }
}