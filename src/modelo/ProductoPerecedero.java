package modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ProductoPerecedero extends Producto {
    private final LocalDate vencimiento;

    public ProductoPerecedero(String nombre, int cantidad, double precio, LocalDate vencimiento) {
        super(nombre, cantidad, precio);
        this.vencimiento = vencimiento;
    }

    public long diasParaVencer() {
        return ChronoUnit.DAYS.between(LocalDate.now(), vencimiento);
    }

    @Override
    public double precioVenta() {
        long dias = diasParaVencer();
        if (dias < 0) return 0;
        if (dias <= 7) return getPrecio() * 1.10;
        return getPrecio() * 1.30;
    }

    @Override
    public String toString() {
        return "[Perecedero] " + super.toString() + " | vence: " + vencimiento;
    }
}
