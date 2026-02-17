import java.util.Scanner;

public class CalculadoraRefactorizada {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            mostrarMenu();
            opcion = sc.nextInt();

            if (opcion >= 1 && opcion <= 4) {
                double num1 = leerNumero(sc, "Introduce el primer número: ");
                double num2 = leerNumero(sc, "Introduce el segundo número: ");
                procesarOperacion(opcion, num1, num2);
            } else if (opcion != 5) {
                System.out.println("Opción no válida.");
            }

        } while (opcion != 5);

        System.out.println("Saliendo de la calculadora...");
        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n--- Calculadora Básica ---");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.println("5. Salir");
        System.out.print("Elige una opción: ");
    }

    private static double leerNumero(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        return sc.nextDouble();
    }

    private static void procesarOperacion(int opcion, double a, double b) {
        switch (opcion) {
            case 1 -> System.out.println("Resultado: " + (a + b));
            case 2 -> System.out.println("Resultado: " + (a - b));
            case 3 -> System.out.println("Resultado: " + (a * b));
            case 4 -> {
                if (b == 0) {
                    System.out.println("Error: no se puede dividir entre cero.");
                } else {
                    System.out.println("Resultado: " + (a / b));
                }
            }
        }
    }
}
