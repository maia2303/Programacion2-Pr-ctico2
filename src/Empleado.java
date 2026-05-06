import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

//5.1: Orden natural con Comparable
public class Empleado implements Comparable<Empleado>{
    private String nombre;
    private int edad;

    public Empleado(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    @Override
    public int compareTo(Empleado otro){
        int edadComparada = Integer.compare(this.edad, otro.edad);
        return edadComparada;
    }
    @Override
    public String toString() {
        return "-Empleado: nombre ='" + nombre + "', edad =" + edad + "\n";
    }
    public static void main(String[] args) {
        List<Empleado> empleados = new ArrayList<>();
        empleados.add(new Empleado("Daniela", 24));
        empleados.add(new Empleado("Carlos", 30));
        empleados.add(new Empleado("Ana", 20));

        Collections.sort(empleados);
        System.out.println("Empleados ordenados por edad: " + empleados + "\n");

        //5.2
        Collections.sort(empleados, new NombreComparator());
        System.out.println("Empleados ordenados por nombre: " + empleados);
    }
}
