package com.example.inventario;

import java.util.ArrayList;
import java.util.List;

// Clase Inventario: Singleton que mantiene la lista central de productos
public class Inventario {
    private static Inventario instancia; // referencia única
    private List<Producto> productos;

    private Inventario() {
        productos = new ArrayList<>();
    }

    // getInstancia() devuelve la única instancia (crea si es null). synchronized para hilos.
    public static synchronized Inventario getInstancia() {
        if (instancia == null) {
            instancia = new Inventario();
        }
        return instancia;
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    // Clona un producto y lo añade con nuevo nombre
    public Producto clonarProducto(Producto p, String nuevoNombre) {
        Producto copia = p.clone();
        if (copia != null) {
            copia.setNombre(nuevoNombre);
            productos.add(copia);
        }
        return copia;
    }

    // Buscar producto por nombre (simple)
    public Producto buscarPorNombre(String nombre) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }

    // actualizarStock: delta puede ser positivo (entrada) o negativo (venta)
    public boolean actualizarStock(String nombre, int delta) {
        Producto p = buscarPorNombre(nombre);
        if (p == null) return false;
        int nueva = p.getCantidad() + delta;
        if (nueva < 0) return false; // no permitimos stock negativo
        p.setCantidad(nueva);
        return true;
    }

    public void mostrarInventario() {
        System.out.println("--- Inventario actual ---");
        for (Producto p : productos) {
            System.out.println(p);
        }
    }
}