package com.ces2.TRABAJO2.models;

import java.util.ArrayDeque;
import java.util.Deque;

public class gerente {
    private String nombre;
    private categoria categoria;
    private tienda tienda;
    private Deque<producto> productos;


    public gerente(String valerie, com.ces2.TRABAJO2.models.categoria aseo, com.ces2.TRABAJO2.models.tienda olimpica, Deque<producto> dequeProductos) {
        this.productos = new ArrayDeque<>();
    }

    public gerente(String nombre, categoria categoria, tienda tienda) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.tienda = tienda;
        this.productos = new ArrayDeque<>();
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(categoria categoria) {
        this.categoria = categoria;
    }

    public tienda getTienda() {
        return tienda;
    }

    public void setTienda(tienda tienda) {
        this.tienda = tienda;
    }

    public Deque<producto> getProductos() {
        return productos;
    }

    public void setProductos(Deque<producto> productos) {
        this.productos = productos;
    }

    @Override
    public String toString() {
        return "Gerente{" +
                "nombre='" + nombre + '\'' +
                ", categoria=" + categoria +
                ", tienda=" + tienda +
                ", productos=" + productos +
                '}';
    }
}
