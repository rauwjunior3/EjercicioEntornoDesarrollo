package ejercicioclase;

import java.util.Scanner;

public class FuncionesJuan {

    public static void calculadora(int a, int b) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el primer número: ");
        int num1 = sc.nextInt();
        System.out.print("Introduce un operador (+, -, *, /): ");
        char operador = sc.next().charAt(0);
        System.out.print("Introduce el segundo número: ");
        int num2 = sc.nextInt();
        int resultado;

        switch (operador) {
            case '+':
                resultado = num1 + num2;
                break;
            case '-':
                resultado = num1 - num2;
                break;
            case '*':
                resultado = num1 * num2;
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("Error: no se puede dividir entre 0.");
                    return;
                }
                resultado = num1 / num2;
                break;
            default:
                System.out.println("Operador no válido.");
                return;
        }

        System.out.println("Resultado: " + resultado);
    }


    public static double calculadoraDeAreas() {
        Scanner sc = new Scanner(System.in);

        System.out.println("¿Qué figura quieres calcular?");
        System.out.println("1. Círculo");
        System.out.println("2. Cuadrado");
        System.out.println("3. Triángulo");
        System.out.print("Elige una opción (1-3): ");

        int opcion = sc.nextInt();
        double area;

        switch (opcion) {
            case 1:
                System.out.print("Introduce el radio: ");
                double radio = sc.nextDouble();
                return Math.PI * radio * radio;

            case 2:
                System.out.print("Introduce el lado: ");
                double lado = sc.nextDouble();
                return lado * lado;

            case 3:
                System.out.print("Introduce la base: ");
                double base = sc.nextDouble();
                System.out.print("Introduce la altura: ");
                double altura = sc.nextDouble();
                return (base * altura) / 2;

            default:
                System.out.println("Opción no válida.");
                return -1;
        }
    }
}






