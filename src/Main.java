import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="Icons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner scanner = new Scanner(System.in);
        System.out.println("       SISTEMA ÁRBOL B+");
        System.out.print("Ingrese el orden del árbol (mínimo 3): ");
        int orden = scanner.nextInt();

        ArbolBMas arbol = new ArbolBMas(orden);
        int opcion;
        do {
            System.out.println("\n========== MENÚ PRINCIPAL ==========");
            System.out.println("1. Insertar llave");
            System.out.println("2. Buscar llave");
            System.out.println("3. Eliminar llave");
            System.out.println("4. Mostrar árbol completo");
            System.out.println("5. Mostrar rango de llaves");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la llave a insertar: ");
                    int llaveInsertar = scanner.nextInt();
                    arbol.insertar(llaveInsertar);
                    System.out.println(" Llave " + llaveInsertar + " insertada correctamente.");
                    break;

                case 2:
                    System.out.print("Ingrese la llave a buscar: ");
                    int llaveBuscar = scanner.nextInt();
                    boolean encontrada = arbol.buscar(llaveBuscar);
                    if (encontrada)
                        System.out.println("La llave " + llaveBuscar + " SÍ existe en el árbol.");
                    else
                        System.out.println(" La llave " + llaveBuscar + " NO se encuentra en el árbol.");
                    break;

                case 3:
                    System.out.print("Ingrese la llave a eliminar: ");
                    int llaveEliminar = scanner.nextInt();
                    arbol.eliminar(llaveEliminar);
                    System.out.println("Llave " + llaveEliminar + " eliminada (si existía).");
                    break;

                case 4:
                    System.out.println("\n Estructura del árbol B+:");
                    arbol.imprimirArbol();
                    break;

                case 5:
                    System.out.print("Ingrese el límite inferior del rango: ");
                    int inicio = scanner.nextInt();
                    System.out.print("Ingrese el límite superior del rango: ");
                    int fin = scanner.nextInt();
                    arbol.mostrarRango(inicio, fin);
                    break;

                case 6:
                    System.out.println("\n Gracias por usar el programa.!");
                    break;

                default:
                    System.out.println("⚠ Opción inválida. Intente nuevamente.");
                    break;
            }

        } while (opcion != 6);

        scanner.close();
    }
    }
