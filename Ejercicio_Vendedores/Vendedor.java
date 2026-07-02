public class Vendedor {
    private String codigo;
    private String nombre;
    private String zona;
    private double metaMensual;
    private double totalVentas;
    private String categoria;

    public Vendedor() {}

    public Vendedor(String codigo, String nombre, String zona, double metaMensual, double totalVentas, String categoria) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.zona = zona;
        this.metaMensual = metaMensual;
        this.totalVentas = totalVentas;
        this.categoria = categoria;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getTotalVentas() { return totalVentas; }
    public void setTotalVentas(double totalVentas) { this.totalVentas = totalVentas; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }


    public void actualizarTotalVentas(double total) {
        this.totalVentas = total;
    }

    public static boolean validarVenta(double venta) {
        return venta >= 0;
    }

    public static String obtenerCategoria(double totalVentas) {
        if (totalVentas >= 5000) {
            return "Excelente";
        } else if (totalVentas >= 2500) {
            return "Regular";
        } else {
            return "Bajo";
        }
    }

    @Override
    public String toString() {
        return "Vendedor: " + nombre + " (" + codigo + ") | Total Trimestre: S/. " + totalVentas + " | Rango: " + categoria;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vendedor other = (Vendedor) obj;
        return this.codigo != null && this.codigo.equals(other.codigo);
    }
}
