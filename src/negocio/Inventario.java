package negocio;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import modelo.Producto;
import modelo.ProductoNoPerecedero;
import modelo.ProductoPerecedero;

public class Inventario {
    private final List<Producto> productos = new ArrayList<>();
    private final int capacidad;
    private double presupuesto;

    public Inventario(int capacidad, double presupuesto) {
        this.capacidad = capacidad;
        this.presupuesto = presupuesto;
    }

    public void registrar(String tipo, String nombre, String cantidad, String precio, String fecha) {
        if (nombre.isBlank()) throw new IllegalArgumentException("El nombre es obligatorio.");
        if (cantidad.isBlank()) throw new IllegalArgumentException("La cantidad es obligatoria.");
        if (precio.isBlank()) throw new IllegalArgumentException("El precio es obligatorio.");
        int c;
        double p;
        try {
            c = Integer.parseInt(cantidad.trim());
            p = Double.parseDouble(precio.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Cantidad y precio deben ser numericos.");
        }
        if (c <= 0 || p <= 0) throw new IllegalArgumentException("Cantidad y precio deben ser mayores a 0.");
        if (unidades() + c > capacidad) throw new IllegalArgumentException("Espacio insuficiente en bodega.");
        if (c * p > presupuesto) throw new IllegalArgumentException("Presupuesto insuficiente.");

        Producto producto;
        if (tipo.equalsIgnoreCase("P")) {
            if (fecha.isBlank()) throw new IllegalArgumentException("La fecha de vencimiento es obligatoria.");
            LocalDate f;
            try {
                f = LocalDate.parse(fecha.trim());
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Fecha invalida, use AAAA-MM-DD.");
            }
            if (f.isBefore(LocalDate.now())) throw new IllegalArgumentException("El producto ya esta vencido.");
            producto = new ProductoPerecedero(nombre.trim(), c, p, f);
        } else {
            producto = new ProductoNoPerecedero(nombre.trim(), c, p);
        }
        productos.add(producto);
        presupuesto -= c * p;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public List<ProductoPerecedero> porVencer(int dias) {
        List<ProductoPerecedero> lista = new ArrayList<>();
        for (Producto p : productos) {
            if (p instanceof ProductoPerecedero pp && pp.diasParaVencer() <= dias) lista.add(pp);
        }
        return lista;
    }

    public int unidades() {
        int total = 0;
        for (Producto p : productos) total += p.getCantidad();
        return total;
    }

    public double valorTotal() {
        double total = 0;
        for (Producto p : productos) total += p.valorTotal();
        return total;
    }

    public int getCapacidad() { return capacidad; }
    public double getPresupuesto() { return presupuesto; }
}
