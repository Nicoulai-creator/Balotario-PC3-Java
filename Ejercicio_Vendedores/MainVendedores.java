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

/*
=========================================================================================
                    PREGUNTAS DE REPASO PARA LA PC3 - BALOTARIO UTP
=========================================================================================

1. ¿Qué significa que un atributo sea private?
   Significa que solo puede ser accedido y modificado dentro de la misma clase donde 
   fue declarado. Protege los datos contra alteraciones externas no deseadas.

2. ¿Para qué sirven los getters y setters?
   Sirven para implementar el encapsulamiento. Los getters permiten leer el valor 
   de un atributo privado y los setters permiten modificarlo aplicando validaciones.

3. ¿Cuál es la diferencia entre constructor vacío y constructor completo?
   El constructor vacío crea el objeto con sus atributos en valores por defecto (null o 0), 
   mientras que el completo recibe parámetros para inicializar todos los atributos al momento de crearlo.

4. ¿Qué es un método de instancia?
   Es un método que pertenece al objeto creado. Requiere que la clase esté instanciada 
   (usando "new") para poder ser llamado y puede usar la palabra clave "this".

5. ¿Qué es un método static?
   Es un método que pertenece directamente a la clase, no a los objetos. Se puede invocar 
   sin crear una instancia utilizando el nombre de la clase (Ej: Clase.metodo()).

6. ¿Por qué un método de validación puede ser static?
   Porque evalúa un dato genérico que recibe por parámetro (como un número) y no depende 
   del estado interno o de los atributos de un objeto específico.

7. ¿Qué es un arreglo unidimensional?
   Es una estructura de datos lineal que almacena una colección de elementos del mismo tipo 
   bajo un único nombre, organizados de forma contigua mediante un índice único (0, 1, 2...).

8. ¿Qué es un arreglo bidimensional?
   Es una estructura de datos organizada en una rejilla de filas y columnas (una matriz), 
   donde cada posición requiere dos índices para ser accedida: matriz[fila][columna].

9. En una matriz double[][] notas, ¿qué representa una fila?
   Representa el conjunto completo de datos o registros pertenecientes a una entidad específica 
   (por ejemplo, todas las notas de un solo estudiante o de un solo curso).

10. En una matriz double[][] notas, ¿qué representa una columna?
    Representa una categoría o variable específica de evaluación para todas las entidades 
    (por ejemplo, la nota correspondiente a la Unidad 1 para todos los alumnos).

11. ¿Por qué usamos bucles anidados para recorrer una matriz?
    Porque el primer bucle (externo) se encarga de posicionarse y controlar las filas, 
    mientras que el segundo bucle (interno) recorre cada una de las columnas de esa fila.

12. ¿Qué ventaja tiene dividir un programa en varios métodos?
    Mejora la legibilidad, facilita la detección de errores, promueve la modularidad y 
    permite reutilizar el código sin necesidad de duplicarlo en el método main.

13. ¿Qué hace el método toString()?
    Devuelve una representación en cadena de texto (String) que describe de manera legible 
    el estado actual y los valores de los atributos de un objeto.

14. ¿Qué cambia cuando imprimimos un objeto con System.out.println(objeto)?
    Java invoca de forma automática y oculta el método toString() sobreescrito de ese objeto 
    para mostrar en la consola el texto personalizado que hayamos definido.

15. ¿Para qué sirve equals(Object obj)?
    Sirve para comparar si dos objetos son lógicamente equivalentes en función de sus atributos 
    (por ejemplo, evaluar si tienen el mismo código de registro), en lugar de comparar sus direcciones de memoria.

16. ¿Por qué equals() recibe un parámetro de tipo Object?
    Porque "Object" es la clase raíz de todas las clases en Java; al recibir un Object, el método 
    puede aceptar cualquier clase del lenguaje para ser comparada mediante un posterior casteo.

17. ¿Qué pasaría si dos objetos tienen el mismo código, pero no sobrescribimos equals()?
    Java aplicaría la comparación por defecto de la clase Object (operador ==), evaluando si apuntan 
    a la misma dirección de memoria. Daría como resultado "false", aunque tengan el mismo código.

18. ¿Por qué no se recomienda escribir toda la lógica dentro del método main?
    Porque genera código desorganizado, difícil de mantener y depurar (código espagueti), 
    violando los principios de la modularidad y de la programación orientada a objetos.

19. ¿Qué relación existe entre un arreglo de objetos y una matriz de datos?
    Existe una correspondencia directa por posición (índice i): la fila "i" de la matriz de datos 
    contiene los registros numéricos que le corresponden procesar al objeto ubicado en la posición "i" del arreglo.

20. ¿Qué significa modularidad en programación?
    Es la capacidad de dividir un problema informático grande y complejo en partes más pequeñas, 
    independientes y fáciles de manejar llamadas módulos o métodos.
=========================================================================================
*/
