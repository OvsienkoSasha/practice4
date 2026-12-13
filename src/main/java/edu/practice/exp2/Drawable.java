package edu.practice.exp2;

public interface Drawable {
    void draw();

    default String info() {
        return "Drawable";
    }
}