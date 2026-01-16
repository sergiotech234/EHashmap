import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Map<String, Integer> mapa = new HashMap<>();

        System.out.println("Introduce el nombre de la paginas ");

        while(true){
            String pagina = teclado.next();

            if (pagina.equals("fin")){
                break;
            }

            if(!mapa.containsKey(pagina)){
                mapa.put(pagina, 1);
            }else {
                mapa.put(pagina, mapa.get(pagina) + 1);
            }

            System.out.println("\nNúmero de visitas por página:");
            for (Map.Entry<String, Integer> entry : mapa.entrySet()) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            }
        }
        teclado.close();
    }
}