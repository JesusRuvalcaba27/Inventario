// Archivo: Main.java

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main implements Inventario {
    private List<Producto> listaProductos = new ArrayList<>();

    // Implementación de los métodos de la interfaz Inventario
    @Override
    public void agregarProducto(Producto producto) {
        listaProductos.add(producto);
        System.out.println("Producto '" + producto.getNombre() + "' agregado al inventario.");
    }

    @Override
    public void eliminarProducto(String id) {
        Producto productoAEliminar = buscarProducto(id);
        if (productoAEliminar != null) {
            listaProductos.remove(productoAEliminar);
            System.out.println("Producto con ID '" + id + "' eliminado.");
        } else {
            System.out.println("Producto con ID '" + id + "' no encontrado.");
        }
    }

    @Override
    public void mostrarInventario() {
        System.out.println("\n===== Inventario Actual =====");
        if (listaProductos.isEmpty()) {
            System.out.println("El inventario está vacío.");
        } else {
            for (Producto p : listaProductos) {
                // Aquí se demuestra el polimorfismo: se llama al método
                // mostrarDetalles() que se comporta de manera diferente
                // según el tipo de objeto (Electrónico, Alimento, Ropa).
                p.mostrarDetalles();
                System.out.println("-----------------------------");
            }
        }
    }

    @Override
    public double calcularValorTotalInventario() {
        double valorTotal = 0;
        for (Producto p : listaProductos) {
            // El polimorfismo también se aplica aquí: cada subclase
            // calcula su valor de manera específica.
            valorTotal += p.calcularValorInventario();
        }
        return valorTotal;
    }

    @Override
    public Producto buscarProducto(String id) {
        for (Producto p : listaProductos) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Main gestorInventario = new Main();
        Scanner scanner = new Scanner(System.in);

        // Instanciación de diferentes tipos de productos
        // Se usan las subclases Electrónico, Alimento y Ropa.
        Producto laptop = new Electrónico("EL-001", "Laptop", 1200.50, 10, "Dell");
        Producto manzana = new Alimento("AL-002", "Manzana", 1.25, 50, LocalDate.of(2025, 8, 15));
        Producto camiseta = new Ropa("RO-003", "Camiseta", 25.00, 30, "M");

        gestorInventario.agregarProducto(laptop);
        gestorInventario.agregarProducto(manzana);
        gestorInventario.agregarProducto(camiseta);

        // Mostrar el inventario completo
        gestorInventario.mostrarInventario();

        // Demostración de otras funcionalidades
        System.out.println("\nValor total del inventario: $" + gestorInventario.calcularValorTotalInventario());

        // Ejemplo de eliminar un producto
        System.out.print("\nIntroduce el ID del producto que quieres eliminar (por ejemplo, 'AL-002'): ");
        String idEliminar = scanner.nextLine();
        gestorInventario.eliminarProducto(idEliminar);
        gestorInventario.mostrarInventario();

        scanner.close();
    }
}
