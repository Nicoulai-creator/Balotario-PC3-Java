public class MainPacientes {
    public static void main(String[] args) {
        Paciente[] objetos = new Paciente[3];
        double[][] temperaturas = {
            {36.5, 36.8, 37.0},
            {38.0, 37.8, 38.2},
            {36.0, 36.2, 36.4}
        };

        objetos[0] = new Paciente("P001", "Luis Gomez", 45, "Cardiología", 0.0, "Sin evaluar");
        objetos[1] = new Paciente("P002", "Maria Ruiz", 29, "Pediatría", 0.0, "Sin evaluar");
        objetos[2] = new Paciente("P003", "Carlos Vega", 61, "Geriatría", 0.0, "Sin evaluar");

        procesarPacientes(objetos, temperaturas);
    }

    public static double calcularPromedio(double[] temperaturas) {
        double suma = 0;
        for (double t : temperaturas) {
            suma += t;
        }
        return suma / temperaturas.length;
    }

    public static boolean validarTemperaturasPaciente(double[] temperaturas) {
        for (double t : temperaturas) {
            if (!Paciente.validarTemperatura(t)) return false;
        }
        return true;
    }

    public static void mostrarTemperaturasPaciente(Paciente paciente, double[] temperaturas) {
        System.out.print("Controles de " + paciente.getNombre() + ": ");
        for (double t : temperaturas) System.out.print("[" + t + "°C] ");
        System.out.println();
    }

    public static void procesarPacientes(Paciente[] pacientes, double[][] temperaturas) {
        System.out.println("=== SISTEMA DE MONITOREO CLÍNICO ===\n");
        for (int i = 0; i < pacientes.length; i++) {
            if (pacientes[i] != null) {
                if (validarTemperaturasPaciente(temperaturas[i])) {
                    double prom = calcularPromedio(temperaturas[i]);
                    pacientes[i].actualizarTemperaturaPromedio(prom);
                    pacientes[i].setEstado(Paciente.obtenerEstado(prom));
                }
                mostrarTemperaturasPaciente(pacientes[i], temperaturas[i]);
                System.out.println(pacientes[i]);
                System.out.println("------------------------------------------------");
            }
        }
    }
}
