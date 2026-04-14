import java.util.Scanner;


public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Navegador navegador = new Navegador();
        System.out.println("Navegador ");
        System.out.println("1) Visitar pagina: \n2)Retroceder\n3)Mostrar\n4)Salir");
        int opcion=sc.nextInt();
        while (opcion!=4) {
            switch (opcion) {
                case 1:
                    navegador.ingresar();
                    break;

                case 2:
                    navegador.retroceder();
                    break;
                
                case 3:
                    navegador.mostrar();
                    break;
                case 4:
                    System.out.println("Saliendo");
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
            System.out.println("1) Visitar pagina: \n2)Retroceder\n3)Mostrar\n4)Salir");
            opcion=sc.nextInt();
            
        }
        sc.close();;
    }
}
