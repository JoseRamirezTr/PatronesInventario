package com.example.inventario;

import java.util.HashMap;
import java.util.Map;

// Clase Producto: representa un producto concreto (ej: "Samsung A54")
public class Producto implements Cloneable {
    private String nombre;
    private double precio;
    private int cantidad;
    private String categoria;
    private Map<String, String> atributos;

    // Constructor: se usa para crear nuevos objetos Producto
    public Producto(String nombre, double precio, int cantidad, String categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.categoria = categoria;
        this.atributos = new HashMap<>();
    }

    // Añadir un atributo extra (ej: "Garantía" -> "12 meses")
    public void addAtributo(String clave, String valor) {
        atributos.put(clave, valor);
    }

    public Map<String, String> getAtributos() {
        return atributos;
    }

    // Getters y setters (para leer y modificar datos)
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    // Implementación de Prototype: clone() hace una copia del objeto
    @Override
    public Producto clone() {
        try {
            Producto copia = (Producto) super.clone();
            // Hacemos copia profunda del mapa de atributos para que no compartan la misma referencia
            copia.atributos = new HashMap<>(this.atributos);
            return copia;
        } catch (CloneNotSupportedException e) {
            return null; // no debería ocurrir porque implementamos Cloneable
        }
    }

    @Override
    public String toString() {
        return String.format("Producto[nombre=%s, precio=%.2f, cantidad=%d, categoria=%s, atributos=%s]",
                nombre, precio, cantidad, categoria, atributos.toString());
    }
}