package interfaz;

import java.util.Scanner;
import negocio.Inventario;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Inventario inv = new Inventario(500, 1000);
        String op = "";
        while (!op.equals("0")) {
            System.out.println("\n1. Registrar producto\n2. Listar productos\n3. Por vencer (7 dias)\n4. Resumen\n0. Salir");
            System.out.print("Opcion: ");
            if (!sc.hasNextLine()) break;
            op = sc.nextLine().trim();
            switch (op) {
                case "1" -> {
                    System.out.print("Tipo (P = perecedero, N = no perecedero): ");
                    String tipo = sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Cantidad: ");
                    String cantidad = sc.nextLine();
                    System.out.print("Precio: ");
                    String precio = sc.nextLine();
                    String fecha = "";
                    if (tipo.equalsIgnoreCase("P")) {
                        System.out.print("Vencimiento (AAAA-MM-DD): ");
                        fecha = sc.nextLine();
                    }
                    try {
                        inv.registrar(tipo, nombre, cantidad, precio, fecha);
                        System.out.println("Producto registrado.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
                case "2" -> inv.getProductos().forEach(System.out::println);
                case "3" -> inv.porVencer(7).forEach(System.out::println);
                case "4" -> System.out.printf("Unidades: %d/%d | Presupuesto: %.2f | Valor de venta: %.2f%n",
                        inv.unidades(), inv.getCapacidad(), inv.getPresupuesto(), inv.valorTotal());
                case "0" -> System.out.println("Fin.");
                default -> System.out.println("Opcion invalida.");
            }
        }
    }
}
