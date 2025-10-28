package com.ces2.TRABAJO2.models;

import java.util.Stack;
import java.util.function.Function;

public class producto {
    private String nombre;
    private categoria categoria;
    private tienda tienda;
    private Stack<Integer> ventas = new Stack<>();

    public producto() {}

    public producto(String nombre, categoria categoria, tienda tienda) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.tienda = tienda;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public categoria getCategoria() { return categoria; }
    public void setCategoria(categoria categoria) { this.categoria = categoria; }

    public tienda getTienda() { return tienda; }
    public void setTienda(tienda tienda) { this.tienda = tienda; }

    public Stack<Integer> getVentas() { return ventas; }

    public void agregarVenta(int cantidad) {
        ventas.push(cantidad);
    }

    public int verTotalVentas(Function<producto, Integer> funcion) {
        return funcion.apply(this);
    }

    @Override
    public String toString() {
        return "Producto{" +
                "nombre='" + nombre + '\'' +
                ", categoria=" + categoria +
                ", tienda=" + tienda +
                ", ventas=" + ventas +
                '}';
    }
}

