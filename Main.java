import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do{
            System.out.println("---------- Animal ----------");
            System.out.println("1. Gato");
            System.out.println("2. Perro");
            System.out.println("3. Salir");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("---------- Gato ----------");
                    System.out.println("");
                    break;

                case 2:
                    System.out.println("---------- Perro ----------");
                    break;

                default:
                    System.out.println(".... Saliendo ....");
                    break;
            }
        }while(opcion != 3);
        scanner.close();

        Animal gato = new Gato("miaau");
        Animal perro = new Perro("Guau");

        System.out.println("el gato hace " + gato.hacerSonido());
        System.out.println("el perro hace " + perro.hacerSonido());
    }
}
