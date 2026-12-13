package edu.practice.exp2;

public interface Scalable {
    void scale(double k);

    default String info() {
        return "Scalable";
    }
}