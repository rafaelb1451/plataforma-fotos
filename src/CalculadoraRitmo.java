package src;
import java.util.Scanner;

public class CalculadoraRitmo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a distância (km): ");
        double distancia = scanner.nextDouble();

        System.out.print("Digite o tempo (min): ");
        double tempo = scanner.nextDouble();
        
        double ritmo = calcularRitmo(distancia, tempo);
        
        if(ritmo > 5.30) {
            System.out.println("Ritmo: " + ritmo + " min/km - Ritmo Lento");
        } else if (ritmo >= 4.5 && ritmo <= 5.30) {
            System.out.println("Ritmo: " + ritmo + " min/km - Ritmo Moderado");
        } else {
            System.out.println("Ritmo: " + ritmo + " min/km - Ritmo Rápido");
        }

        scanner.close();
    
    }

    public static double calcularRitmo(double distancia, double tempo) {
        return tempo / distancia;
    }
}
