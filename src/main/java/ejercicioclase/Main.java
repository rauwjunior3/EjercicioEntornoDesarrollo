package ejercicioclase;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Práctica de Git: ejercicio 2");
        int opcion = 0;
        Scanner sc = new Scanner(System.in);
        Funciones funciones=new Funciones();

        do {
            System.out.println("\nInserte una opción:");
            System.out.println("\t1 - CALCULADORA NUMEROS" +
                    "\n\t2 - NUMEROS PRIMOS" +
                    "\n\t3 - CALCULADORA FIGURAS" +
                    "\n\t4 - CALCULADORA DE NOTAS" +
                    "\n\t0 - EXIT\n");

                opcion = sc.nextInt();
                switch (opcion) {
                    case 1:
                        FuncionesJuan.calculadora(0, 0);
                        break;
                    case 2:
                        Funciones.primos();
                        break;
                    case 3:
                        double resultado = FuncionesJuan.calculadoraDeAreas();
                        break;
                    case 4:
                        Funciones.notas();

                        break;
                    case 0:
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.err.println("ERROR: Opción no reconocida.");
                }
            } while (opcion != 0);
        }
    }
