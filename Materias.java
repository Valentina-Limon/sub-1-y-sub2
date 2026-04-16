
import java.util.Scanner;

public class Materias {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float matematicas, espanol, quimica, fisica, literatura;
        System.out.print("Calificacion de Matematicas: ");
        matematicas = sc.nextFloat();
        System.out.print("Calificacion de Espanol: ");
        espanol = sc.nextFloat();
        System.out.print("Calificacion de Quimica: ");
        quimica = sc.nextFloat();
        System.out.print("Calificacion de Fisica: ");
        fisica = sc.nextFloat();
        System.out.print("Calificacion de Literatura: ");
        literatura = sc.nextFloat();
        float promedio = (matematicas + espanol + quimica + fisica + literatura) / 5;
        System.out.println("El promedio general es: " + promedio);
    }
}