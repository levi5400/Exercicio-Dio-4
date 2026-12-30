import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digita aí um número: ");
        var sc = scanner.nextInt();

            System.out.println("Digita outro: ");
            var sc2 = scanner.nextInt();

            while (sc2 % sc == 0 || sc2 < sc) {
                if (sc2 < sc) {
                    System.out.println("Pode não. Tem que ser maior que o primeiro: ");
                } else if (sc2 % sc == 0) {
                    System.out.println("Continue vá: ");
                }
                sc2 = scanner.nextInt();
            }
        System.out.println("Deu certo aqui. Cabô.");
    }
}
