import java.util.Scanner;


public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Navegador navegador = new Navegador();
        System.out.println("Navegador ");
        System.out.println("1) Visitar pagina: \n2)Retroceder\n3)Mostrar\n4)Salir");
        int opcion=sc.nextInt();
        sc.nextLine();
        while (opcion!=4) {
            switch (opcion) {
                case 1:
                    boolean condicion = true;
                    while (condicion) {
                        System.out.println("Ingrese la URL de la pagina a visitar: ");
                        String url = sc.nextLine();
                        System.out.println("Titulo de la pagina: ");
                        String titulo = sc.nextLine();
                        navegador.ingresar(url, titulo);
                        System.out.println("Desea continuar 1) si , 2) no");
                        int opt = sc.nextInt();
                        sc.nextLine();
                        if (opt == 2) {
                            condicion = false;
                        }
                    }
                    break;

                case 2:
                    PaginaWeb actual = navegador.retroceder();
                    if (actual != null) {
                        System.out.println("Ahora estas en: " + actual.getTitulo());
                    } else {
                        System.out.println("No hay paginas en el historial.");
                    }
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
