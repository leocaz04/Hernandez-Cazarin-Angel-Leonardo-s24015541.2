import java.util.Scanner;
public class Potencias {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa el número base: ");
        int base = sc.nextInt();
        System.out.print("Ingresa el exponente: ");
        int exponente = sc.nextInt();
        double resultado = Math.pow(base, exponente);
        System.out.println(base + " elevado a la potencia " + exponente + " es: " + resultado);
        sc.close();
    }
}
