import java.util.Collection;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        Collection<String> productos = new ArrayList<>();

        int opcion;

        do {
            System.out.println("\n===== TIENDA POR FAVOR ELIJA UNA OPCION =====");
            System.out.println("1. Agregar producto");
            System.out.println("2. Buscar producto");
            System.out.println("3. Eliminar producto");
            System.out.println("4. Mostrar todos");
            System.out.println("5. Salir");
            System.out.print("Seleccione opción: ");

            opcion = sc.nextInt();
            sc.nextLine();


            if(opcion == 1) {
                System.out.print("Código: ");
                String codigo = sc.nextLine();

                System.out.print("Nombre: ");
                String nombre = sc.nextLine();

                productos.add(codigo + " - " + nombre);
                System.out.println("Producto agregado correctamente");
            }


            else if(opcion == 2) {
                System.out.print("Código a buscar: ");
                String buscar = sc.nextLine();

                boolean encontrado = false;

                for(String prod : productos) {
                    if(prod.startsWith(buscar)) {
                        System.out.println("Encontrado: " + prod);
                        encontrado = true;
                    }
                }

                if(!encontrado) {
                    System.out.println("Producto no encontrado");
                }
            }


            else if(opcion == 3) {
                System.out.print("Código a eliminar: ");
                String codEliminar = sc.nextLine();

                String borrar = null;

                for(String prod : productos) {
                    if(prod.startsWith(codEliminar)) {
                        borrar = prod;
                    }
                }

                if(borrar != null) {
                    productos.remove(borrar);
                    System.out.println("Producto eliminado");
                } else {
                    System.out.println("Producto no encontrado");
                }
            }


            else if(opcion == 4) {
                System.out.println("\nProductos registrados:");
                for(String prod : productos) {
                    System.out.println(prod);
                }
            }

        } while(opcion != 5);

        System.out.println("Sistema cerrado");
    }
}
