// Archivo: Producto.java

abstract class Producto {
    protected String nombre;
    protected double precio;
    protected int cantidad;
    protected String id;

    // Constructor de la clase
    public Producto(String id, String nombre, double precio, int cantidad) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Métodos abstractos que deben ser implementados por las subclases
    /**
     * Muestra la información detallada del producto.
     */
    public abstract void mostrarDetalles();

    /**
     * Calcula el valor total del inventario de este producto.
     * @return El valor total del inventario.
     */
    public abstract double calcularValorInventario();

    // Getters
    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    // Setter para actualizar la cantidad
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}