a.util.*;
import java.lang.Math;
import java.util.Scanner;

public class CalculadoraRaiz {
    public static void main(String[] args) {
        // Creamos un objeto Scanner para leer la entrada del usuario
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce un número para calcular su raíz cuadrada: ");
        
        try {
            double numero = teclado.nextDouble();

            // Verificamos si el número es negativo
            if (numero < 0) {
                System.out.println("Error: No se puede calcular la raíz cuadrada de un número negativo en el campo de los reales.");
            } else {
                // Calculamos la raíz cuadrada usando Math.sqrt()
                double resultado = Math.sqrt(numero);
                
                System.out.println("La raíz cuadrada de " + numero + " es: " + resultado);
            }
        } catch (Exception e) {
            System.out.println("Error: Por favor, introduce un número válido.");
        } finally {
            teclado.close();
        }
    }
}
