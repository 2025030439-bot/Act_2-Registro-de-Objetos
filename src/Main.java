import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Cuantas personas vas a registar?");
        int cantidad = teclado.nextInt();
        teclado.nextLine();

        Persona[] personas = new Persona[cantidad];

        int hombres = 0;
        int mujeres = 0;
        int menores = 0;
        int mayores = 0;

        for(int i=0; i<cantidad;i++){
            System.out.println("/nPersona "+(i+1));

            System.out.println("Nombre: ");
            String nombre = teclado.nextLine();

            System.out.println("Edad: ");
            int edad = teclado.nextInt();
            teclado.nextLine();

            System.out.println("Genero (Homnbre/Mujer): ");
            String genero = teclado.nextLine();

            personas[i] = new Persona(nombre,edad,genero);

            if(genero.equalsIgnoreCase("Hombre")){
                hombres++;
            } else if (genero.equalsIgnoreCase("Mujer")){
                mujeres++;
            }

            if(edad<18){
                menores++;
            } else if (edad >= 18) {
                mayores++;
            }
        }
        System.out.println("Personas Registradas");

        for (Persona persona : personas) {
            persona.mostrarDatos();
        }

        System.out.println("Resumen de datos");
        System.out.println("Total de hombres: "+hombres);
        System.out.println("Total de mujeres: "+mujeres);
        System.out.println("Total de menores: "+menores);
        System.out.println("Total de mayores: "+mayores);
        
        teclado.close();
    }
}
