package org.example;

public class rectangulo {
    private final double largo;
    private final double altura;
    private String color;

    public rectangulo(double largo, double altura, String color) {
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

    @Override
    public String toString() {
        return "Rectangulo{" +
                "largo=" + largo +
                ", altura=" + altura +
                ", color='" + color + '\'' +
                '}';
    }
}
