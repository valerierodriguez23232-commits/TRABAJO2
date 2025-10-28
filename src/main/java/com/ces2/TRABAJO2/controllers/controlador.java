package com.ces2.TRABAJO2.controllers;

import com.ces2.TRABAJO2.models.*;
import com.ces2.TRABAJO2.repositories.productos;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Controller
public class controlador {


    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    @GetMapping("/punto1")
    public String punto1(Model model) {


        Stack<producto> productosOlimpica = new Stack<>();
        for (producto p : productos.productos) {
            if (p.getTienda() == tienda.OLIMPICA) {
                productosOlimpica.push(p);
            }
        }


        gerente gerenteOlimpica = new gerente("Valerie", categoria.ASEO, tienda.OLIMPICA);


        Deque<producto> dequeProductos = new ArrayDeque<>(productosOlimpica);
        gerenteOlimpica.setProductos(dequeProductos);


        List<String> productosTexto = dequeProductos.stream()
                .map(p -> "• " + p.getNombre() + " (" + p.getTienda() + ")")
                .toList();


        model.addAttribute("titulo", " Punto 1 ");
        model.addAttribute("gerente", gerenteOlimpica.getNombre());
        model.addAttribute("tienda", gerenteOlimpica.getTienda());
        model.addAttribute("categoria", gerenteOlimpica.getCategoria());
        model.addAttribute("resultado", productosTexto);

        return "resultado";
    }




    @GetMapping("/punto2")
    public String punto2(Model model) {


        Stack<producto> pilaProductos = new Stack<>();
        pilaProductos.addAll(productos.productos);


        List<String> resultado = new ArrayList<>();
        ListIterator<producto> listIterator = pilaProductos.listIterator();

        while (listIterator.hasNext()) {
            producto p = listIterator.next();
            resultado.add(" Producto: " + p.getNombre() + " | Categoría: " + p.getCategoria() + " | Tienda: " + p.getTienda());
        }


        gerente g = new gerente("Valerie", categoria.ASEO, tienda.OLIMPICA);


        Deque<producto> dequeProductos = new ArrayDeque<>(pilaProductos);
        g.setProductos(dequeProductos);


        Iterator<producto> iterator = g.getProductos().iterator();
        resultado.add("────────────");
        resultado.add(" Productos del gerente:");

        while (iterator.hasNext()) {
            producto p = iterator.next();
            resultado.add(" " + p.getNombre() + " - " + p.getCategoria() + " (" + p.getTienda() + ")");
        }


        model.addAttribute("titulo", " Punto 2 ");
        model.addAttribute("resultado", resultado);

        return "resultado";
    }


    @GetMapping("/punto3")
    public String punto3(Model model) {


        Stack<producto> pilaProductos = new Stack<>();
        pilaProductos.addAll(productos.productos);


        Deque<producto> dequeProductos = new ArrayDeque<>(pilaProductos);


        List<String> resultado = dequeProductos.stream()
                .filter(p -> p.getTienda() == tienda.EXITO)
                .map(p -> " Producto: " + p.getNombre() + " | Tienda: " + p.getTienda())
                .collect(Collectors.toList());


        model.addAttribute("titulo", " Punto 3 ");
        model.addAttribute("resultado", resultado);

        return "resultado";
    }


    @GetMapping("/punto4")
    public String punto4(Model model) {


        Function<producto, Integer> calcularVentas = p ->
                p.getVentas().stream().mapToInt(Integer::intValue).sum();


        List<String> resultado = productos.productos.stream()
                .map(p -> " Producto: " + p.getNombre() +
                        " | Ventas Totales: " + calcularVentas.apply(p))
                .collect(Collectors.toList());


        model.addAttribute("titulo", " Punto 4 ");
        model.addAttribute("resultado", resultado);

        return "resultado";
    }


    @GetMapping("/punto5")
    public String punto5(Model model) {

        Function<producto, Integer> calcularVentas =
                p -> p.getVentas().stream().mapToInt(Integer::intValue).sum();


        producto productoEjemplo = productos.productos.get(0);


        int total = productoEjemplo.verTotalVentas(calcularVentas);


        List<String> resultado = List.of(
                " El producto '" + productoEjemplo.getNombre() +
                        "' tiene un total de " + total + " ventas."
        );

        model.addAttribute("titulo", " Punto 5 ");
        model.addAttribute("resultado", resultado);
        return "resultado";
    }

}

