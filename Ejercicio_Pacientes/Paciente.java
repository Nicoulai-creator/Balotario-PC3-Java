public class Paciente {
    private String codigo;
    private String nombre;
    private int edad;
    private String especialidad;
    private double temperaturaPromedio;
	private String estado;

    public Paciente() {}

    public Paciente(String codigo, String nombre, int edad, String especialidad, double temperaturaPromedio, String estado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.edad = edad;
        this.especialidad = especialidad;
        this.temperaturaPromedio = temperaturaPromedio;
        this.estado = estado;
	}

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    public double getTemperaturaPromedio() { return temperaturaPromedio; }
    public void setTemperaturaPromedio(double temperaturaPromedio) { this.temperaturaPromedio = temperaturaPromedio; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }


    public void actualizarTemperaturaPromedio(double promedio) {
        this.temperaturaPromedio = promedio;
    }
    
    public static boolean validarTemperatura(double temperatura) {
        return temperatura >= 35 && temperatura <= 42;
    }

    public static String obtenerEstado(double temperaturaPromedio) {
        if (temperaturaPromedio < 37.5) {
            return "Normal";
        } else {
            return "Observación";
        }
    }
    
    @Override
    public String toString() {
        return "Paciente: " + nombre + " (" + codigo + ") | Especialidad: " + especialidad + " | Temp. Promedio: " + temperaturaPromedio + " | Estado: " + estado;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Paciente other = (Paciente) obj;
        return this.codigo != null && this.codigo.equals(other.codigo);
    }
}
