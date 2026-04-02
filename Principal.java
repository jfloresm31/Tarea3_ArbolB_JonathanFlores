import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        System.out.print("Defina el grado (t) del Árbol B: ");
        int t = entrada.nextInt();
        ArbolB arbol = new ArbolB(t);

        int opcion;
        do {
            System.out.println("\n--- MENÚ ÁRBOL B ---");
            System.out.println("1. Insertar clave");
            System.out.println("2. Buscar clave");
            System.out.println("3. Eliminar clave");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Ingrese el valor a insertar: ");
                    arbol.insertar(entrada.nextInt());
                }
                case 2 -> {
                    System.out.print("Ingrese el valor a buscar: ");
                    int k = entrada.nextInt();
                    if (arbol.buscar(k) != null) System.out.println("¡Clave encontrada!");
                    else System.out.println("Clave no encontrada.");
                }
                case 3 -> {
                    System.out.print("Ingrese el valor a eliminar: ");
                    arbol.eliminar(entrada.nextInt());
                }
            }
        } while (opcion != 4);
        
        entrada.close();
    }
}