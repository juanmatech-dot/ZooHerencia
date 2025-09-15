package org.example;

public class Consultorio {
    private String ubicacion;

    public Consultorio(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    @Override
    public String toString() {
        return "Consultorio: " + ubicacion;
    }
}
