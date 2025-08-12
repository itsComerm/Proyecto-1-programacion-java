import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Cliente> clientes = new ArrayList<>();
        ArrayList<Libro> libros = new ArrayList<>();
        ArrayList<Venta> ventas = new ArrayList<>();

        clientes.add(new Cliente("Roger Comerma", "39394040F", "613613613", "roger@prometeo.com"));
        clientes.add(new Cliente("Ramon Sitges", "39393939E", "686868686", "rsitg@gmail.com"));

        libros.add(new Libro("Habitos Atómicos", "James Clear", 14,24.95));
        libros.add(new Libro("Invicto", "Marcos Vazquez", 8,15.99));

        boolean salir = false;

        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Bienvenido a la librería Roger!");
        while (!salir){
            mostrar_menu_principal();
            int opcion = scanner.nextInt();
            scanner.nextLine();


            switch (opcion) {
                case 1:
                    boolean cerrar = false;
                    while (!cerrar){
                        menu_gestion_clientes();
                        int accion = scanner.nextInt();
                        switch (accion){case 1:
                            System.out.println("Formulario de registro para un nuevo cliente.");
                            scanner.nextLine();

                            System.out.print("Nombre: ");
                            String nombre = scanner.nextLine();

                            String dni;
                            boolean dniValido = false;

                            do {
                                System.out.print("DNI: ");
                                dni = scanner.nextLine();

                                boolean dniExistente = false;
                                for (Cliente c : clientes) {
                                    if (c.getDni().equalsIgnoreCase(dni)) {
                                        dniExistente = true;
                                        break;
                                    }
                                }

                                if (dniExistente) {
                                    System.out.println("-----------------------------------------------------------------");
                                    System.out.println("❌ ERROR: El DNI ya está asignado a un cliente. Intente con otro.");
                                    System.out.println("-----------------------------------------------------------------");
                                } else {
                                    dniValido = true;
                                }
                            } while (!dniValido);

                            System.out.print("Teléfono: ");
                            String telefono = scanner.nextLine();

                            System.out.print("Email: ");
                            String email = scanner.nextLine();

                            Cliente nuevoCliente = new Cliente(nombre, dni, telefono, email);
                            clientes.add(nuevoCliente);

                            System.out.println(" ");
                            System.out.println("---------------------------------");
                            System.out.println("✅ Cliente añadido correctamente.");
                            System.out.println("---------------------------------");
                            System.out.println(" ");
                            break;
                            case 2:
                                System.out.println("Formulario para dar de baja a un cliente.");
                                scanner.nextLine();
                                System.out.print("Introduce el DNI del cliente: ");
                                String dniEliminar = scanner.nextLine();
                                boolean eliminado = false;

                                for (Cliente cliente : clientes){
                                    if (cliente.getDni().equals(dniEliminar)){
                                        clientes.remove(cliente);
                                        eliminado = true;
                                        System.out.println("-------------------------------------------------------------------------");
                                        System.out.println("✅ El cliente " + cliente.getNombre() + " se ha eliminado correctamente.");
                                        System.out.println("-------------------------------------------------------------------------");
                                        break;
                                    }
                                }
                                if (!eliminado) {
                                    System.out.println("--------------------------------");
                                    System.out.println("❌ ERROR: Cliente no encontrado.");
                                    System.out.println("--------------------------------");
                                    break;
                                }
                                break;
                            case 3:
                                System.out.print("Introduce el DNI del cliente a modificar: ");
                                scanner.nextLine();
                                String dniClienteModificar = scanner.nextLine();
                                boolean modificado = false;


                                for (Cliente cliente :clientes){
                                    if (cliente.getDni().equals(dniClienteModificar)){
                                        modificado = true;
                                        System.out.println("El nombre actual es: "+ cliente.getNombre() +".");
                                        System.out.print("Introduce el nuevo nombre: ");
                                        String nuevoNombre = scanner.nextLine();
                                        if (!nuevoNombre.isEmpty()){
                                            cliente.setNombre(nuevoNombre);
                                        }
                                        System.out.println("El telefono actual es: "+ cliente.getTelefono() +".");
                                        System.out.print("Introduce el nuevo telefono: ");
                                        String nuevoTelefono = scanner.nextLine();
                                        if (!nuevoTelefono.isEmpty()){
                                            cliente.setTelefono(nuevoTelefono);
                                        }
                                        System.out.println("El email actual es: "+ cliente.getEmail() +".");
                                        System.out.println("Introduce el nuevo email: ");
                                        String nuevoEmail = scanner.nextLine();
                                        if (!nuevoEmail.isEmpty()){
                                            cliente.setEmail(nuevoEmail);
                                        }
                                        System.out.println("✅ DATOS ACTUALIZADOS! ---------------------------");
                                        cliente.mostrarInfo();
                                        System.out.println("--------------------------------------------------");
                                        System.out.println(" ");
                                        break;

                                    }
                                }
                                if (!modificado) {
                                    System.out.println("--------------------------------");
                                    System.out.println("❌ ERROR: Cliente no encontrado.");
                                    System.out.println("--------------------------------");
                                    System.out.println(" ");
                                }

                                break;
                            case 4:
                                System.out.print("Introduce el DNI del cliente a buscar: ");
                                boolean encontrado = false;
                                scanner.nextLine();
                                String buscarClienteDni = scanner.nextLine();

                                for (Cliente cliente : clientes) {
                                    if (cliente.getDni().equals(buscarClienteDni)){
                                        encontrado = true;
                                        System.out.println(" ");
                                        System.out.println("Datos del cliente ------------");
                                        cliente.mostrarInfo();
                                        System.out.println("------------------------------");
                                        System.out.println(" ");
                                    }
                                }

                                if (!encontrado) {
                                    System.out.println("--------------------------------");
                                    System.out.println("❌ ERROR: Cliente no encontrado.");
                                    System.out.println("--------------------------------");
                                }


                                break;
                            case 5:
                                System.out.println("Listado de clientes: ");
                                System.out.println("--------------------------");
                                for (Cliente cliente : clientes) {
                                    cliente.mostrarInfo();
                                    System.out.println("--------------------------");

                                }

                                break;
                            case 6:
                                cerrar = true;
                        }
                    }

                    break;
                case 2:
                    System.out.println(" ");
                    boolean cerrar2 = false;
                    while (!cerrar2){
                        menu_gestion_productos();
                        int accion = scanner.nextInt();
                        switch (accion) {
                            case 1:
                                System.out.println("CATALOGO DE LIBROS");
                                for (Libro libro : libros) {
                                    System.out.println(libro);
                                }
                                break;
                            case 2:
                                scanner.nextLine();
                                System.out.println("AÑADIR NUEVO PRODUCTO");
                                System.out.print("Introduce el nombre del libro: ");
                                String nombreLibro = scanner.nextLine();
                                System.out.print("Introduce el nombre del autor: ");
                                String autorLibro = scanner.nextLine();
                                System.out.println("Cuanto stock quieres añadir?");
                                int stockLibro = scanner.nextInt();
                                System.out.println("Que precio tiene?");
                                double precioVenta = scanner.nextDouble();
                                scanner.nextLine();

                                libros.add(new Libro(nombreLibro, autorLibro, stockLibro,precioVenta));
                                System.out.println("✅ Producto creado correctamente.");

                                break;
                            case 3:
                                System.out.println("AÑADIR STOCK");
                                scanner.nextLine();
                                System.out.print("Introduce el título del libro: ");
                                String libroEditar = scanner.nextLine();

                                boolean libroEncontrado = false;

                                for (Libro libro : libros) {
                                    if (libro.getTitulo().equalsIgnoreCase(libroEditar)) {
                                        System.out.print("Que cantidad deseas añadir? La cantidad actual es de " + libro.getStock() + ". ");
                                        int cantidadAnadir = scanner.nextInt();
                                        scanner.nextLine();

                                        libro.setStock(libro.getStock() + cantidadAnadir);
                                        System.out.println(" ");
                                        System.out.println("✅ Se han añadido correctamente " + cantidadAnadir + " unidades a " + libro.getTitulo() + ".");
                                        System.out.println("El stock actual es de: " + libro.getStock() + " unidades.");
                                        libroEncontrado = true;
                                        break;
                                    }
                                }

                                if (!libroEncontrado) {
                                    System.out.println("----------------------------------------------------------");
                                    System.out.println("❌ ERROR: Libro no encontrado, por favor intenta de nuevo.");
                                    System.out.println("----------------------------------------------------------");
                                }
                                break;

                            case 4:
                                System.out.println("BUSCAR UN LIBRO POR AUTOR");
                                System.out.print("Introduce el nombre del autor: ");
                                scanner.nextLine();
                                String autorBuscar = scanner.nextLine();

                                boolean encontrado = false;
                                for (Libro libro : libros) {
                                    if (libro.getAutor().equals(autorBuscar)){
                                        System.out.println(libro);
                                        encontrado = true;
                                        break;
                                    }
                                    if (!encontrado) {
                                        System.out.println("No se encontraron libros de este autor");
                                    }
                                    break;
                                }
                                break;
                            case 5:
                                cerrar2 = true;
                        }
                    }
                break;



                case 3:
                    System.out.println("Gestión de ventas");
                    boolean cerrar3 = false;
                    while (!cerrar3){
                        menu_gestion_ventas();
                        int accion = scanner.nextInt();
                        scanner.nextLine();

                        switch (accion) {
                            case 1:
                                System.out.println("REGISTRAR UNA VENTA");
                                System.out.print("- Introduce el nombre del cliente (deja vacío para factura simplificada): ");
                                String clienteVenta = scanner.nextLine();

                                Cliente clienteObj = null;
                                if (!clienteVenta.isEmpty()) {
                                    for (Cliente c : clientes) {
                                        if (c.getNombre().equalsIgnoreCase(clienteVenta)) {
                                            clienteObj = c;
                                            break;
                                        }
                                    }
                                    if (clienteObj == null) {
                                        System.out.println("--------------------------------");
                                        System.out.println("❌ ERROR: Cliente no encontrado.");
                                        System.out.println("--------------------------------");
                                        break;
                                    }
                                }

                                Venta nuevaVenta = new Venta();
                                nuevaVenta.setCliente(clienteObj);
                                nuevaVenta.setFecha(LocalDate.now());

                                while (true) {
                                    System.out.print("- Introduce el nombre del libro vendido o (FIN) para salir: ");
                                    String libroNombre = scanner.nextLine();

                                    if (libroNombre.equalsIgnoreCase("FIN")) {
                                        break;
                                    }

                                    Libro libroObj = null;
                                    for (Libro l : libros) {
                                        if (l.getTitulo().equalsIgnoreCase(libroNombre)) {
                                            libroObj = l;
                                            break;
                                        }
                                    }

                                    if (libroObj != null) {
                                        if (libroObj.getStock() > 0) {
                                            nuevaVenta.agregarLibro(libroObj);
                                            libroObj.setStock(libroObj.getStock() - 1);
                                            System.out.println("Libro añadido a la venta.");
                                        } else {
                                            System.out.println("No hay stock disponible de ese libro.");
                                        }
                                    } else {
                                        System.out.println("-------------------------------");
                                        System.out.println("❌ ERROR: Libro no encontrado.");
                                        System.out.println("-------------------------------");
                                    }
                                }

                                if (nuevaVenta.calcularTotal() > 0) {
                                    ventas.add(nuevaVenta);
                                    System.out.println("----------------------------------");
                                    System.out.println("✅ Venta registrada correctamente.");
                                    System.out.println("----------------------------------");
                                    System.out.println(" ");
                                    System.out.println("Detalles de la venta: ");
                                    nuevaVenta.mostrarInfo();
                                } else {
                                    System.out.println("----------------------------------------------------------------");
                                    System.out.println("❌ ERROR: No se registró ninguna venta (no se añadieron libros).");
                                    System.out.println("----------------------------------------------------------------");
                                }
                                break;

                            case 2:
                                System.out.println("HISTORIAL DE VENTAS");
                                if (ventas.isEmpty()) {
                                    System.out.println("------------------------------------------------------");
                                    System.out.println("❌ ERROR: Actualmente no hay ninguna venta registrada.");
                                    System.out.println("------------------------------------------------------");
                                    System.out.println(" ");
                                    break;
                                }

                                for (Venta venta : ventas) {
                                    System.out.println("------------------------------------");
                                    venta.mostrarInfo();
                                    System.out.println("------------------------------------");
                                }
                                break;

                            case 3:
                                System.out.println("HISTORIAL DE VENTAS POR CLIENTE.");

                                if (ventas.isEmpty()) {
                                    System.out.println("------------------------------------------------------");
                                    System.out.println("❌ ERROR: Actualmente no hay ninguna venta registrada.");
                                    System.out.println("------------------------------------------------------");
                                    System.out.println(" ");
                                    break;
                                }

                                System.out.print("Introduce el nombre del cliente: ");
                                String nombreClienteBuscar = scanner.nextLine();

                                boolean encontrado = false;

                                for (Venta venta : ventas) {
                                    if (venta.getCliente() != null &&
                                            venta.getCliente().getNombre().equalsIgnoreCase(nombreClienteBuscar)) {
                                        System.out.println(" ");
                                        System.out.println("Estas son las ventas del cliente " + nombreClienteBuscar + ": ");
                                        venta.mostrarInfo();
                                        encontrado = true;
                                    }
                                }

                                if (!encontrado) {
                                    System.out.println("-------------------------------------------------------------------------------");
                                    System.out.println("❌ ERROR: No se encontraron ventas para el cliente: " + nombreClienteBuscar);
                                    System.out.println("-------------------------------------------------------------------------------");
                                }
                                break;


                            case 4:
                                System.out.println("IMPORTE VENTAS -----------------------------");
                                if (ventas.isEmpty()) {
                                    System.out.println("------------------------------------------------------");
                                    System.out.println("❌ ERROR: Actualmente no hay ninguna venta registrada.");
                                    System.out.println("------------------------------------------------------");
                                    System.out.println(" ");
                                    break;
                                }
                                for (Venta venta : ventas) {
                                    System.out.println("Cliente: " + (venta.getCliente() != null ? venta.getCliente().getNombre() : "Factura Simplificada") +
                                            " - Total: " + venta.calcularTotal() + "€");
                                }
                                break;

                            case 5:
                                cerrar3 = true;
                                break;
                        }
                    }
                    break;


                case 4:
                    System.out.println("------------------------------");
                    System.out.println("Cerrando sesión...");
                    int counter = 4;
                    for (int i = 1; i < 4; i++){
                        System.out.println(counter - i);
                    }
                    System.out.println("SESIÓN CERRADA CON ÉXITO.");
                    System.out.println("------------------------------");
                    salir = true;
            }
        }
    }

    public static void mostrar_menu_principal() {
        System.out.println(" ");
        System.out.println("------------------------");
        System.out.println("    MENÚ PRINCIPAL");
        System.out.println("------------------------");
        System.out.println("1. Gestión de clientes");
        System.out.println("2. Gestión de productos");
        System.out.println("3. Gestión de ventas");
        System.out.println("4. Salir");
        System.out.println("------------------------");
        System.out.println(" ");
        System.out.print("Que acción quieres realizar? ");
    }

    public static void menu_gestion_clientes() {
        System.out.println(" ");
        System.out.println("--------------------------------");
        System.out.println("   MENÚ DE GESTIÓN DE CLIENTES ");
        System.out.println("--------------------------------");
        System.out.println("1- Alta nuevo cliente");
        System.out.println("2- Baja de cliente");
        System.out.println("3- Modificacar cliente");
        System.out.println("4- Buscar cliente por DNI");
        System.out.println("5- Mostrar listado de clientes");
        System.out.println("6- Volver al menú principal");
        System.out.println("--------------------------------");
        System.out.println(" ");
        System.out.print("Que gestión deseas realizar? ");
    }

    public static void menu_gestion_productos(){
        System.out.println(" ");
        System.out.println("-----------------------------");
        System.out.println("MENÚ DE GESTIÓN DE PRODUCTOS");
        System.out.println("-----------------------------");
        System.out.println("1- Mostrar catálogo de libros");
        System.out.println("2- Añadir nuevo libro");
        System.out.println("3- Añadir stock al inventario");
        System.out.println("4- Buscar libros por autor");
        System.out.println("5- Volver al menú principal");
        System.out.println("-----------------------------");
        System.out.println(" ");
        System.out.print("Que gestión deseas realizar? ");

    }

    public static void menu_gestion_ventas() {
        System.out.println(" ");
        System.out.println("---------------------------------------");
        System.out.println("      MENÚ DE GESTIÓN DE VENTAS");
        System.out.println("---------------------------------------");
        System.out.println("1- Nueva venta");
        System.out.println("2- Mostrar historial de ventas");
        System.out.println("3- Mostrar ventas por cliente");
        System.out.println("4- Mostrar importe total de cada venta");
        System.out.println("5- Volver al menu principal");
        System.out.println("---------------------------------------");
        System.out.println(" ");
        System.out.print("Que gestión deseas realizar? ");

    }
}
