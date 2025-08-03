// Archivo: Alimento.java

import java.time.LocalDate;

class Alimento extends Producto {
    private LocalDate fechaCaducidad;

    public Alimento(String id, String nombre, double precio, int cantidad, LocalDate fechaCaducidad) {
        super(id, nombre, precio, cantidad);
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("--- Detalles del Producto ---");
        System.out.println("ID: " + this.id);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Precio: $" + this.precio);
        System.out.println("Cantidad en stock: " + this.cantidad);
        System.out.println("Fecha de caducidad: " + this.fechaCaducidad);
        System.out.println("Tipo: Alimento");
    }

    @Override
    public double calcularValorInventario() {
        return this.precio * this.cantidad;
    }
}
