// Archivo: Electrónico.java


class Electrónico extends Producto {
    private String marca;

    public Electrónico(String id, String nombre, double precio, int cantidad, String marca) {
        super(id, nombre, precio, cantidad);
        this.marca = marca;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("--- Detalles del Producto ---");
        System.out.println("ID: " + this.id);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Marca: " + this.marca);
        System.out.println("Precio: $" + this.precio);
        System.out.println("Cantidad en stock: " + this.cantidad);
        System.out.println("Tipo: Electrónico");
    }

    @Override
    public double calcularValorInventario() {
        return this.precio * this.cantidad;
    }
}
