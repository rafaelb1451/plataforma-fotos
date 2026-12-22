
public class calculadorRitmo {
    public static void main(String[] args) {
        int distancia = 10; 
        double tempo = 50;
        double ritmo = calcularRitmo(distancia, tempo);
        System.out.println("O ritmo é: " + ritmo + " min/km");
    
    }

    public static double calcularRitmo(int distancia, double tempo) {
        return tempo / distancia;
    }
}
