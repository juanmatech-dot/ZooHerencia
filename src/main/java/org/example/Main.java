package org.example;

public class Main {
    public static void main(String[] args) {
        Veterinaria vet = new Veterinaria(new Consultorio("001 - Centro"));

        Perro perro = new Perro("Firu", new Collar("rojo"));
        Gato gato = new Gato("Misu");

        vet.atender(perro);
        vet.atender(gato);

        Animal a = new Perro("Rocky", new Collar("azul"));

        if (a instanceof Perro) {
            Perro p = (Perro) a;
            p.saludar();
            System.out.println("Color del collar: " + p.getCollar().getColor());
        }

        Caja<Animal> caja = new Caja<>();
        caja.set(gato);
        Animal guardado = caja.get();
        vet.atender(guardado);
    }
}
