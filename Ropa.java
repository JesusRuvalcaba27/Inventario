// Archivo: Ropa.java


class Ropa extends Producto {
    private String talla;

    public Ropa(String id, String nombre, double precio, int cantidad, String talla) {
        super(id, nombre, precio, cantidad);
        this.talla = talla;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("--- Detalles del Producto ---");
        System.out.println("ID: " + this.id);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Precio: $" + this.precio);
        System.out.println("Cantidad en stock: " + this.cantidad);
        System.out.println("Talla: " + this.talla);
        System.out.println("Tipo: Ropa");
    }

    @Override
    public double calcularValorInventario() {
        return this.precio * this.cantidad;
    }
}
