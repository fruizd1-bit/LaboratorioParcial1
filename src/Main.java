import java.util.Scanner;
public class Main {
    static Scanner sc = new Scanner(System.in);
   
    public static void main(String[] args) {
        int opcion;

        do {

            System.out.println("\nMENU LABORATORIO 1");
            System.out.println("1 - Tabla de multiplicar");
            System.out.println("2 - Numero primo o no");
            System.out.println("3 - Correo generado");
            System.out.println("4 - Usuario generado");
            System.out.println("0 - Salir");

            System.out.print("Seleccione: ");
            opcion = sc.nextInt();

            switch(opcion){

                case 1: ejercicio1(); break;
                case 2: ejercicio2(); break;
                case 3: ejercicio3(); break;
                case 4: ejercicio4(); break;
                case 0: System.out.println("Sale del programa"); break;
                default: System.out.println("Opcion incorrecta");
            }

        } while(opcion != 0);

    }
    public static void ejercicio1() {

        System.out.print("Ingrese un numero entre 1 y 12: ");
        int n = sc.nextInt();

        if(n >= 1 && n <= 12){

            for(int i = 1; i <= 10; i++){

                System.out.println(n + " x " + i + " = " + (n * i));

            	}
        	}
    	}
    public static void ejercicio2() {

    	System.out.print("Ingrese un numero: ");
    	int n = sc.nextInt();

    	boolean esPrimo = true;

    	if(n <= 1){
    		esPrimo = false;
    	}else{

        for(int i = 2; i < n; i++){

            if(n % i == 0){
                esPrimo = false;
                break;
            }
        }
    }

    if(esPrimo)
        System.out.println("El numero es primo");
    else
        System.out.println("El numero no es primo");

    }
    public static void ejercicio3() {

        sc.nextLine(); 

        String nombre;
        String apellido;

        System.out.print("Ingrese el nombre: ");
        nombre = sc.nextLine();

        System.out.print("Ingrese el apellido: ");
        apellido = sc.nextLine();
 
        nombre = nombre.toLowerCase();
        apellido = apellido.toLowerCase();
       
        nombre = nombre.replace(" ", "");
        apellido = apellido.replace(" ", "");

        String correo = nombre + "." + apellido + "@miumg.edu.gt";

        System.out.println("Correo generado: " + correo);

    }
   public static void ejercicio4(){

    sc.nextLine(); 

    String nombre;
    String apellido;

    System.out.print("Ingrese nombre: ");
    nombre = sc.nextLine();

    System.out.print("Ingrese apellido: ");
    apellido = sc.nextLine();
 
    nombre = nombre.toLowerCase();
    apellido = apellido.toLowerCase();

    nombre = nombre.replace(" ", "");
    apellido = apellido.replace(" ", "");

    char inicial = nombre.charAt(0);

    String usuario = inicial + apellido;

    System.out.println("Usuario generado: " + usuario);

  }
}