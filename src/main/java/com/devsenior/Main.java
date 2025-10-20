package com.devsenior;

public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();

        inventario.agregarProducto(new Producto("Laptop", 10));
        inventario.agregarProducto(new Producto("Smartphone", 20));
        inventario.agregarProducto(new Producto("Tablet", 15));
        inventario.agregarProducto(new Producto("Monitor", 5));
        inventario.agregarProducto(new Producto("Teclado", 25));
        inventario.agregarProducto(new Producto("Raton", 30));

        try {
            inventario.procesarPoducto("Laptop", 2);
            inventario.procesarPoducto("Smartphone", 5);
            inventario.procesarPoducto("Tablet", 1);
            inventario.procesarPoducto("Monitor", 3);
            inventario.procesarPoducto("Teclado", 10);
            inventario.procesarPoducto("Raton", 15);
            inventario.procesarPoducto("Camara", 1);
        } catch (ProductoNoEncontradoException | StockInsuficienteException e) {
            System.out.println(e.getMessage());
        }
    }
}