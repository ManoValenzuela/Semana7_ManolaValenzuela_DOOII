package org.example.model;

public class Repartidor {
    private int id;
    private String nombre;

    public Repartidor(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }

    @Override
    public String toString() {
        // Para que el JComboBox muestre el nombre ordenado
        return id + " - " + nombre;
    }
}