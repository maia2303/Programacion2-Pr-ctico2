import java.util.HashMap;
import java.util.TreeMap;
import java.util.Map;

public class seccion4 {

    public static void main(String[] args) throws Exception {
        
        //4.1: Manejo de HashMap
        Map<Integer, String> nombre = new HashMap<>();

        nombre.put(12, "Zoe");
        nombre.put(31, "Paula");
        nombre.put(5, "Juan");
        nombre.put(40, "Javier");

        System.out.println("Lista de nombres: " + nombre + "\n");

        nombre.get(12);
        System.out.println("Nombre: " + nombre.get(12) + "\n");

        nombre.replace(31, "Ana");
        System.out.println("Lista actualizada de nombres:" + nombre + "\n");

        nombre.remove(5);
        System.out.println("Lista de nombres (id 5 removido): " + nombre + "\n");

        System.out.println("--------------------- \n");

        //4.2: Ordenamiento con TreeMap
        Map<Integer, String> nombres = new TreeMap<>();
        
        nombres.put(31, "Paula");
        nombres.put( 12, "Zoe");
        nombres.put(40, "Javier");
        nombres.put(5, "Juan");
        System.out.println("Nombres: " + nombres + "\n");
        
        nombres.keySet();
        for (Integer id: nombres.keySet() ) {
            System.out.println(id + " = " + nombres.get(id));
        }

    }
}