public class Curso {
    private String codigo;
    private String nombre;
    private String docente;
    private int creditos;
    private double promedioFinal;
    private String estado;

    public Curso() {}

    public Curso(String codigo, String nombre, String docente, int creditos, double promedioFinal, String estado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.docente = docente;
        this.creditos = creditos;
        this.promedioFinal = promedioFinal;
        this.estado = estado;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPromedioFinal() { return promedioFinal; }
    public void setPromedioFinal(double promedioFinal) { this.promedioFinal = promedioFinal; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }


    public void actualizarPromedio(double promedio) {
        this.promedioFinal = promedio;
    }

    public static boolean validarNota(double nota) {
        return nota >= 0 && nota <= 20;
    }

    public static String obtenerEstado(double promedio) {
        if (promedio >= 13) {
            return "Aprobado";
        } else {
            return "Desaprobado";
        }
    }

    @Override
    public String toString() {
        return "Asignatura: " + nombre + " (" + codigo + ") | Promedio: " + promedioFinal + " | Estado: " + estado;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Curso other = (Curso) obj;
        return this.codigo != null && this.codigo.equals(other.codigo);
    }
}
