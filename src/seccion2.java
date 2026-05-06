import java.util.ArrayList;
import java.util.List;


public class seccion2 {
    public static void main(String[] args) throws Exception {
        
        //2.1- CRUD
        ArrayList<String> strings = new ArrayList<>();

        strings.add("Juan");
        strings.add("Nuria");
        strings.add("Daniel");

        strings.set(1, "Nadia");

        String primero = strings.get(0);
        System.out.println("Primer elemento: " + primero);
        
        strings.remove(strings.size() - 1);
        System.out.println("Lista nueva: " + strings);
        System.out.println("------------------\n");

        //2.2: Listas Inmutables vs LinkedList
        List<String> listaInmutable = List.of("Hola", "es", "miercoles");
        
        try {
            listaInmutable.add(1,"hoy");
        } catch (UnsupportedOperationException e) {
            System.out.println("No se puede agregar elementos a la lista" + e.getMessage());
        }

        //pasar a linkedList
        List<String> linkedList = new java.util.LinkedList<>(listaInmutable);

        linkedList.add(1,"hoy");

        System.out.println("Linked list final: " + linkedList);

    }
    
}
