package modelo;

public abstract class Producto {
    private final String nombre;
    private final int cantidad;
    private final double precio;

    public Producto(String nombre, int cantidad, double precio) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public String getNombre() { return nombre; }
    public int getCantidad() { return cantidad; }
    public double getPrecio() { return precio; }

    public abstract double precioVenta();

    public double valorTotal() {
        return cantidad * precioVenta();
    }

    @Override
    public String toString() {
        return String.format("%s | cant: %d | costo: %.2f | venta: %.2f", nombre, cantidad, precio, precioVenta());
    }
}
