public class MainVendedores {
    public static void main(String[] args) {
        Vendedor[] objetos = new Vendedor[3];
        double[][] ventas = {
            {1800, 2000, 2200},
            {900, 1000, 950},
            {3000, 2800, 3200}
        };

        objetos[0] = new Vendedor("V001", "Juan Perez", "Lima Norte", 4000.0, 0.0, "Indefinido");
        objetos[1] = new Vendedor("V002", "Ana Gomez", "Lima Centro", 3000.0, 0.0, "Indefinido");
        objetos[2] = new Vendedor("V003", "Luis Torres", "Lima Sur", 5000.0, 0.0, "Indefinido");

        procesarVendedores(objetos, ventas);
    }

    public static double calcularTotal(double[] ventas) {
        double total = 0;
        for (double v : ventas) {
            total += v;
        }
        return total;
    }

    public static boolean validarVentasVendedor(double[] ventas) {
        for (double v : ventas) {
            if (!Vendedor.validarVenta(v)) return false;
        }
        return true;
    }

    public static void mostrarVentasVendedor(Vendedor vendedor, double[] ventas) {
        System.out.print("Ventas mensuales de " + vendedor.getNombre() + ": ");
        for (double v : ventas) System.out.print("[S/. " + v + "] ");
        System.out.println();
    }

    public static void procesarVendedores(Vendedor[] vendedores, double[][] ventas) {
        System.out.println("=== REPORTE DE AUDITORÍA DE VENTAS ===\n");
        for (int i = 0; i < vendedores.length; i++) {
            if (vendedores[i] != null) {
                if (validarVentasVendedor(ventas[i])) {
                    double totalSuma = calcularTotal(ventas[i]);
                    vendedores[i].actualizarTotalVentas(totalSuma);
                    vendedores[i].setCategoria(Vendedor.obtenerCategoria(totalSuma));
                }
                mostrarVentasVendedor(vendedores[i], ventas[i]);
                System.out.println(vendedores[i]);
                System.out.println("------------------------------------------------");
            }
        }
    }
}
