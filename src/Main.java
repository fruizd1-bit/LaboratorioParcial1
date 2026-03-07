import java.util.Scanner;

public class Main {

    // Scanner global para usarlo en todo el programa
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        do {

            System.out.println("\nMENU LABORATORIO 1");
            System.out.println("1  Tabla de multiplicar");
            System.out.println("2  Numero primo o no");
            System.out.println("3  Nombre, apellido y correo");
            System.out.println("4  Nombre, apellido y usuario");
            System.out.println("0  Salir");

            System.out.print("Seleccione: ");
            opcion = sc.nextInt();

            switch(opcion){

                case 1: ejercicio1(); break;
     
                case 0: System.out.println("Sale del programa"); break;
                default: System.out.println("Opcion incorrecta");
            }

        } while(opcion != 0);

    }

    //Ejercicio 1 - n numero genera tabla de multiplicar del 1 al 10
    public static void ejercicio1(){

        System.out.print("Ingrese un numero entre 1 y 12: ");
        int n = sc.nextInt();

        if(n >= 1 && n <= 12){

            for(int i = 1; i <= 10; i++){

                System.out.println(n + " x " + i + " = " + (n * i));

            }
        }
    }
    }