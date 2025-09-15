package org.example;

public class Veterinaria {
    private Consultorio consultorio;

    public Veterinaria() {
        this.consultorio = new Consultorio("Principal");
    }

    public Veterinaria(Consultorio consultorio) {
        this.consultorio = consultorio;
    }

    public void atender(Animal a) {
        System.out.println("Atendiendo en " + consultorio + " al animal: " + a.getNombre());
        a.sonido(); // polimorfismo
        System.out.println("---");
    }
}

