package com.example.inventario;

public class Main {
    public static void main(String[] args) {
        // Obtenemos la única instancia del inventario
        Inventario inv = Inventario.getInstancia();

        // Crear un producto (nuevo objeto)
        Producto celular = new Producto("Samsung A54", 1200.0, 10, "Electrónica");
        celular.addAtributo("Garantía", "12 meses");
        celular.addAtributo("Voltaje", "110V");

        inv.agregarProducto(celular);

        // Clonar el producto (Prototype)
        Producto clon = inv.clonarProducto(celular, "Samsung A54 (Clonado)");
        if (clon != null) {
            clon.setPrecio(1150.0); // ejemplo de modificación local en el clon
        }

        // Actualizar stock: venta de 2 unidades del original
        boolean ok1 = inv.actualizarStock("Samsung A54", -2);
        // Entrada de 5 unidades en el clon
        boolean ok2 = inv.actualizarStock("Samsung A54 (Clonado)", 5);

        System.out.println("Resultados de actualización: " + ok1 + " , " + ok2);

        // Mostrar inventario final
        inv.mostrarInventario();
    }
}