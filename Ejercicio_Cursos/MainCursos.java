public class MainCursos {
    public static void main(String[] args) {
        Curso[] objetos = new Curso[3];
        double[][] notas = {
            {15, 16, 14},
            {11, 12, 10},
            {18, 17, 19}
        };

        objetos[0] = new Curso("UTP01", "Taller de Programación", "Ing. Ramos", 4, 0.0, "Regular");
        objetos[1] = new Curso("UTP02", "Cálculo Aplicado", "Ing. Diaz", 5, 0.0, "Regular");
        objetos[2] = new Curso("UTP03", "Principios de Algoritmos", "Ing. Silva", 3, 0.0, "Regular");

        procesarCursos(objetos, notas);
    }

    public static double calcularPromedio(double[] notas) {
        double suma = 0;
        for (double n : notas) {
            suma += n;
        }
        return suma / notas.length;
    }

    public static boolean validarNotasCurso(double[] notas) {
        for (double n : notas) {
            if (!Curso.validarNota(n)) return false;
        }
        return true;
    }

    public static void mostrarNotasCurso(Curso curso, double[] notas) {
        System.out.print("Notas por Unidad de " + curso.getNombre() + ": ");
        for (double n : notas) System.out.print("[" + n + "] ");
        System.out.println();
    }

    public static void procesarCursos(Curso[] cursos, double[][] notas) {
        System.out.println("=== CONSOLIDADO ACADÉMICO UTP ===\n");
        for (int i = 0; i < cursos.length; i++) {
            if (cursos[i] != null) {
                if (validarNotasCurso(notas[i])) {
                    double prom = calcularPromedio(notas[i]);
                    cursos[i].actualizarPromedio(prom);
                    cursos[i].setEstado(Curso.obtenerEstado(prom));
                }
                mostrarNotasCurso(cursos[i], notas[i]);
                System.out.println(cursos[i]);
                System.out.println("------------------------------------------------");
            }
        }
    }
}
