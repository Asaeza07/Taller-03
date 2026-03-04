import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.File;
public class FuncionesCliente{

    public static void FuncionCliente() throws IOException{
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el nombre del cliente a agregar: ");
        String nombre = sc.nextLine();
        System.out.println("Ingrese el email del cliente a agregar: ");
        String email = sc.nextLine();

        AgregarCliente(new Cliente(getUltimoID() + 1, nombre, email));
        
    }
    public static int getUltimoID() throws IOException{
       List<Cliente> lista = leerClientes();
       int i = lista.size();
       return i;
    }
    public static List<Cliente> leerClientes() throws IOException {
    List<Cliente> lista = new ArrayList<>();
    Scanner sc = new Scanner(new File("Clientes.csv"));

    while (sc.hasNextLine()) {
        String[] datos = sc.nextLine().split(",");
        lista.add(new Cliente(
            Integer.parseInt(datos[0]),
            datos[1],
            datos[2]));
    }
    sc.close();
    return lista;
    }
    
    public static void AgregarCliente(Cliente cliente) throws IOException{
        FileWriter fw = new FileWriter("Clientes.csv", true);
        BufferedWriter bw = new BufferedWriter(fw);
        bw.write(cliente.toString());
        bw.newLine();
        bw.close();
    }
}