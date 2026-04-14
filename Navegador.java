import java.util.Scanner;
import java.util.Stack;

public class Navegador {
    
    Stack<PaginaWeb> paginasVisitadas = new Stack<>();
    Scanner sc = new Scanner(System.in);

    public void ingresar(){
        boolean opcion=true;
        while (opcion) { 
            System.out.println("Ingrese la URL de la pagina a visitar: ");
            String url = sc.nextLine();
            System.out.println("Titulo de la pagina: ");
            String titulo = sc.nextLine();
            PaginaWeb pagina = new PaginaWeb(url, titulo);
            paginasVisitadas.push(pagina);
            System.out.println("Desea continuar 1) si , 2) no");
            int opt = sc.nextInt();
            if (opt == 2) {
                opcion = false;
            }
            sc.nextLine();
        }
       
    }

    public void retroceder(){
        if(paginasVisitadas.isEmpty()){
            System.out.println("No hay paginas en el historial");
            return;
        }
        PaginaWeb eliminada = paginasVisitadas.pop();
        System.out.println("Saliendo de "+eliminada.getTitulo());
        if (!paginasVisitadas.isEmpty()) {
            PaginaWeb actual = paginasVisitadas.peek();
            System.out.println("Ahora estas en: " + actual.getTitulo());
        } else {
            System.out.println("No hay mas paginas en el historial.");
        }
    }

    public void mostrar(){
        if (paginasVisitadas.isEmpty()) {
            System.out.println("No hay paginas en el historial.");
            return;
        }
        System.out.println("Historial de paginas");
        for (PaginaWeb o : paginasVisitadas) {
            System.out.println(o);
        }
        System.out.println();

    }

}
