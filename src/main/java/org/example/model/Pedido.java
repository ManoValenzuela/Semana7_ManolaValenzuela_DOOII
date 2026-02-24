package org.example.model;

//Definición de atributos

public class Pedido {

    private int id;
    private String direccion;
    private String tipo;   // COMIDA | ENCOMIENDA | EXPRESS
    private String estado; // PENDIENTE | EN_REPARTO | ENTREGADO

    //Constructor

    public Pedido(String direccion, String tipo, String estado) {
        this.direccion = direccion;
        this.tipo = tipo;
        this.estado = estado;
    }

    public Pedido(int id, String direccion, String tipo, String estado) {
        this.id = id;
        this.direccion = direccion;
        this.tipo = tipo;
        this.estado = estado;
    }

    public int getId() { return id; }
    public String getDireccion() { return direccion; }
    public String getTipo() { return tipo; }
    public String getEstado() { return estado; }
}