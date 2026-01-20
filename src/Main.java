import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Map<String, Integer> mapa = new HashMap<>();
        int opcion;

        do {
            System.out.println("================MENU================");
            System.out.println("1.Introducir una pagina");
            System.out.println("2.Mostrar visita por pagina");
            System.out.println("3.Salir");
            System.out.println("Elige una opcion: ");

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("Introduce el nombre de la pagina");
                    String pagina = teclado.nextLine();

                    if(!mapa.containsKey(pagina)){
                        mapa.put(pagina, 1);
                    }else {
                        mapa.put(pagina, mapa.get(pagina) + 1);
                    }
                    break;

                    case 2:
                        System.out.println("Numero de visitas de la pagina");
                        if (mapa.isEmpty()) {
                            System.out.println("No hay paginas encontradas");
                        }else  {
                            for (Map.Entry<String, Integer> entry : mapa.entrySet()) {
                                System.out.println(entry.getKey() + " - " + entry.getValue());
                            }
                        }
                        break;

                case 3:
                    System.out.println("Salir");
                    break;

                default:
                    System.out.println("opcion no valida");
            }
        }while (opcion != 3);
        teclado.close();
    }
}