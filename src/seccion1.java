import java.util.Arrays;

public class seccion1 {

    public static void main(String[] args) throws Exception {

        //1.1: Creación, actualización y recuperación
        int[] numEnteros = new int[5];

        numEnteros[0] = 1;
        numEnteros[1] = 4;
        numEnteros[2] = 10;
        numEnteros[3] = 12;
        numEnteros[4] = 3;

        //actualización 3er elemento
        numEnteros[2] = 15;

        //recuperación del ultimo elemento
        int ultimoElemento = numEnteros[numEnteros.length -1];

        System.out.println("Ultimo elemento: " + ultimoElemento);
        System.out.println("----------------------\n");

        //1.2: Ordenamiento y Búsqueda

        String[] nombres = new String[]{"Paola", "Alejandra", "Juan", "Aitana", "Thiago"};

        for(String nombre: nombres){
            System.out.println("Nombres desordenados:" + nombre);
        }

        //ordenamiento
        Arrays.sort(nombres);

        for(String nombresOrdenados: nombres) {
            System.out.println("Nombres ordenados: " + nombresOrdenados);
        }

        //búsqueda
        int posicion = Arrays.binarySearch(nombres, "Juan");

        if (posicion < 0) {
            System.out.println("El nombre buscado no esta en el array");
        } else {
            System.out.println("Juan esta en la posicion" + posicion);
        }

    }
}