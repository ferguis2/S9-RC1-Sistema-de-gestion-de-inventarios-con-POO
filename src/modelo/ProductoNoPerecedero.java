package modelo;

public class ProductoNoPerecedero extends Producto {

    public ProductoNoPerecedero(String nombre, int cantidad, double precio) {
        super(nombre, cantidad, precio);
    }

    @Override
    public double precioVenta() {
        return getPrecio() * 1.30;
    }

    @Override
    public String toString() {
        return "[No perecedero] " + super.toString();
    }
}
