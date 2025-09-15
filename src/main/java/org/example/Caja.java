package org.example;

public class Caja<T> {
    private T contenido;

    public void set(T obj) {
        this.contenido = obj;
    }

    public T get() {
        return contenido;
    }
}
