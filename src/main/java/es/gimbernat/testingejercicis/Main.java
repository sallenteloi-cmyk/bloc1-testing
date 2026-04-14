package es.gimbernat.testingejercicis;

public class Main {
    public static void main(String[] args) {
        Empleado e = new Empleado("Eloi");

        System.out.println(e.ficharEntrada()); // true
        System.out.println(e.ficharEntrada()); // false

        System.out.println(e.ficharSalida());  // true
        System.out.println(e.ficharSalida());  // false

        e.getHistorial().forEach(System.out::println);
    }
}
