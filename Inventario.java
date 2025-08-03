// Archivo: Inventario.java

interface Inventario {
    void agregarProducto(Producto producto);
    void eliminarProducto(String id);
    void mostrarInventario();
    double calcularValorTotalInventario();
    Producto buscarProducto(String id);
}