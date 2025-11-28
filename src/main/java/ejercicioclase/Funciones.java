package ejercicioclase;


import java.util.Scanner;

public class Funciones {

    public static double notas() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese la cantidad de alumnos de la clase: ");
        int capacidad = sc.nextInt();
        int[] listaClase = new int[capacidad];
        int total = 0;

        for (int i = 0; i < capacidad; i++) {
            System.out.println("Ingrese la nota del alumno " + (i + 1));
            int notas= sc.nextInt();
            total +=notas;
            listaClase[i] =notas;

        }

        double media = (double) total / capacidad;

        System.out.println("La media de la clase es = "+ media);
        return media;

    }

    public static boolean primos(){
        Scanner sc= new Scanner(System.in);
        boolean resultado=true;
        System.out.println("Ingrese un numero: ");
        int n= sc.nextInt();
        if(n<=1){
            resultado= false;
        }
        if(n==2){
            resultado = true;
        }
        if(n % 2==0){
            resultado= false;
        }

        if(resultado){
            int limite=(int) Math.sqrt(n);
            for(int i=3;i< limite;i+=2){
                if(n % i==0){
                    resultado = false;
                    break;
                }
            }

        }
        System.out.println(n+" es primo? "+resultado);
        return  resultado;

    }

    static void main(String[] args) {

    }
}

