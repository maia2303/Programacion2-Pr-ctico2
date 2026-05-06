import java.util.HashSet;
import java.util.ArrayDeque;
import java.util.Deque;

public class seccion3 {
    public static void main(String[] args) throws Exception {

        //3.1: Unicidad en Sets
        HashSet<Integer> numeros = new HashSet<>();

        numeros.add(10);
        numeros.add(10);
        numeros.add(10);
        System.out.println("Elementos de la lista " + numeros);

        numeros.size();
        System.out.println("Cantidad de elementos en la lista: " + numeros.size());
        
        numeros.contains(10);
        System.out.println(numeros.contains(numeros));

        numeros.remove(10);

        numeros.add(50);
        numeros.add(20);
        System.out.println("Elementos actualizados de la lista: " + numeros + "\n");

        System.out.println("-------------------------\n");

        //3.2: Colas de doble extremo con ArrayDeque
        Deque<String> nombres = new ArrayDeque<String>();
        
        nombres.addFirst("Pedro");
        nombres.addLast("Luna");

        nombres.getFirst();
        nombres.getLast();
        System.out.println("Primer nombre de la lista: " + nombres.getFirst() + "\nUltimo nombre de la lista: " + nombres.getLast());

        nombres.removeFirst();
        nombres.removeLast();
        System.out.println("Lista actualizada: " + nombres);

    } 
}
