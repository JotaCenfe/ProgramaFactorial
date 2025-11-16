// ------------------------------------------------------------
// Nombre: Jorge Claudio
// Trabajo Autonomo 1: Cálculo del factorial de los números del 1 al 13
// ------------------------------------------------------------

// CLASE PRINCIPAL: Inicio del programa
public class ProgramaFactorial {

    // Método main: Punto de entrada del programa.
    public static void main(String[] args) {

        // Crear un objeto de la clase secundaria (FactorialCalculator)
        CalculadorFactorial calculadora = new CalculadorFactorial();

        // Mensaje inicial que verá el usuario
        System.out.println("Cálculo del factorial de los números del 1 al 13:");
        System.out.println("--------------------------------------------------");

        // Bucle para calcular y mostrar los factoriales del 1 al 13
        for (int numero = 1; numero <= 13; numero++) {

            // Llamamos al método factorial de la clase secundaria
            long resultado = calculadora.factorial(numero);

            // Mostramos el resultado en pantalla
            System.out.println("El factorial de " + numero + " es: " + resultado);
        }

        // Mensaje final
        System.out.println("--------------------------------------------------");
        System.out.println("Fin del programa. Todos los factoriales han sido calculados.");
    }
}

// ------------------------------------------------------------
// CLASE SECUNDARIA: Contiene el método factorial
// ------------------------------------------------------------
class CalculadorFactorial {

    //Función: Calcula el factorial de un número.
    //Recibe: Un número (1–13)
    //Devuelve: El factorial de ese número

    public long factorial(int numero) {

        // Usamos long porque el resultado puede ser grande.
        long resultado = 1;

        // Recorremos desde 1 hasta 'numero' indicado en la clase principal y vamos multiplicando.
        for (int i = 1; i <= numero; i++) {
            resultado = resultado * i;
        }

        // Devolvemos el resultado final.
        return resultado;
    }
}
