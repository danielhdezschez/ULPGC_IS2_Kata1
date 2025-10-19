package org.example;

public class Rectangulo {
    private final double largo;
    private final double altura;
    private String color;

    public Rectangulo(double largo, double altura, String color) {
        this.largo = largo;
        this.altura = altura;
        this.color = color;
    }

    public double getlargo() {
        return largo;
    }

    public double getAltura() {
        return altura;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
