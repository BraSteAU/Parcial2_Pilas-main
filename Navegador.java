import java.util.Scanner;
import java.util.Stack;

public class Navegador {
    
    Stack<PaginaWeb> paginasVisitadas = new Stack<>();
    Scanner sc = new Scanner(System.in);

    public PaginaWeb ingresar(String url,String titulo){
        PaginaWeb pagina = new PaginaWeb(url, titulo);
        paginasVisitadas.push(pagina);
        return pagina;
       
    }

    public PaginaWeb retroceder(){
        if(paginasVisitadas.isEmpty()){
            return null;
        }
        PaginaWeb eliminada = paginasVisitadas.pop();
        System.out.println("Saliendo de "+eliminada.getTitulo());
        if (!paginasVisitadas.isEmpty()) {
            return paginasVisitadas.peek();
        } else {
            return null;       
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
