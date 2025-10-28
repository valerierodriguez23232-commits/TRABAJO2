package com.ces2.TRABAJO2.repositories;

import com.ces2.TRABAJO2.models.*;
import java.util.List;

public class productos {

    public static final List<producto> productos;

    static {
        producto p1 = new producto("Jabón Rey", categoria.ASEO, tienda.OLIMPICA);
        p1.agregarVenta(10);
        p1.agregarVenta(15);
        p1.agregarVenta(12);
        p1.agregarVenta(20);
        p1.agregarVenta(18);

        producto p2 = new producto("Detergente Ariel", categoria.ASEO, tienda.OLIMPICA);
        p2.agregarVenta(25);
        p2.agregarVenta(22);
        p2.agregarVenta(19);
        p2.agregarVenta(30);
        p2.agregarVenta(27);

        producto p3 = new producto("Suavitel", categoria.ASEO, tienda.OLIMPICA);
        p3.agregarVenta(8);
        p3.agregarVenta(12);
        p3.agregarVenta(10);
        p3.agregarVenta(9);
        p3.agregarVenta(11);

        producto p4 = new producto("Limpido Clorox", categoria.ASEO, tienda.OLIMPICA);
        p4.agregarVenta(18);
        p4.agregarVenta(20);
        p4.agregarVenta(16);
        p4.agregarVenta(14);
        p4.agregarVenta(19);

        producto p5 = new producto("Ambientador Glade", categoria.ASEO, tienda.OLIMPICA);
        p5.agregarVenta(12);
        p5.agregarVenta(15);
        p5.agregarVenta(13);
        p5.agregarVenta(14);
        p5.agregarVenta(17);


        producto p6 = new producto("Leche Alquería", categoria.ALIMENTOS, tienda.EXITO);
        p6.agregarVenta(40);
        p6.agregarVenta(35);
        p6.agregarVenta(42);
        p6.agregarVenta(50);
        p6.agregarVenta(38);

        producto p7= new producto("Coca-Cola", categoria.BEBIDAS, tienda.JUMBO);
        p7.agregarVenta(30);
        p7.agregarVenta(33);
        p7.agregarVenta(28);
        p7.agregarVenta(36);
        p7.agregarVenta(25);

        producto p8 = new producto("Queso Alpina", categoria.ALIMENTOS, tienda.CARULLA);
        p8.agregarVenta(22);
        p8.agregarVenta(27);
        p8.agregarVenta(30);
        p8.agregarVenta(25);
        p8.agregarVenta(24);

        producto p9 = new producto("Televisor", categoria.HOGAR, tienda.EXITO);
        p9.agregarVenta(2);
        p9.agregarVenta(5);
        p9.agregarVenta(10);
        p9.agregarVenta(15);
        p9.agregarVenta(25);

        productos = List.of(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }
}
