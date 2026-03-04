import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FuncionProductos {

    public static List<Producto> Productos() throws IOException {
        List<Producto> lista = new ArrayList<>();
        Scanner sc = new Scanner(new File("Productos.csv"));

        while (sc.hasNextLine()) {
            String[] datos = sc.nextLine().split(",");
            lista.add(new Producto(
                Integer.parseInt(datos[0]),
                datos[1],
                datos[2],
                Integer.parseInt(datos[3]),
                Integer.parseInt(datos[4])
            ));
        }
        sc.close();
        return lista;
    }

    public static List<Producto> OrganizarProductos() throws IOException {
        List<Producto> lista = Productos();
        for (int i = 0; i < lista.size() - 1; i++) {
            for (int j = 0; j < lista.size() - i - 1; j++) {
                if (lista.get(j).getPrecio() > lista.get(j + 1).getPrecio()) {
                    Producto temp = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, temp);
                }
            }
        }
        return lista;
    }

    public static void MostrarProductos() throws IOException {
        List<Producto> lista = OrganizarProductos();
        for (Producto producto : lista) {
            System.out.println("ID: " + producto.getId() + ", Nombre: " + producto.getNombre() + ", Categoría: " + producto.getCategoria() + ", Precio: " + producto.getPrecio() + ", Stock: " + producto.getStock());
        }
    }
}