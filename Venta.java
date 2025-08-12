import java.time.LocalDate;
import java.util.ArrayList;

public class Venta {
    private Cliente cliente;
    private ArrayList<Libro> pedido;
    private LocalDate fecha;

    public Venta() {
        this.pedido = new ArrayList<>();
    }

    public Venta(Cliente cliente, LocalDate fecha) {
        this.cliente = cliente;
        this.fecha = fecha;
        this.pedido = new ArrayList<>();
    }

    public void agregarLibro(Libro libro){
        pedido.add(libro);
    }

    public double calcularTotal(){
        double total = 0;
        for (Libro libro : pedido){
            total += libro.getPrecio();
        }
        return total;
    }

    public void mostrarInfo(){
        if (cliente != null) {
            System.out.println("Cliente: " + cliente.getNombre() + " - DNI: " + cliente.getDni());
        } else {
            System.out.println("Cliente: Factura Simplificada");
        }
        System.out.println("Fecha: " + fecha);
        System.out.println(" ");
        System.out.println("Libros vendidos:");
        for (Libro libro : pedido) {
            System.out.println("Título: " + libro.getTitulo() + " | Precio: " + libro.getPrecio() + "€");
        }
        System.out.println(" ");
        System.out.println("Total: " + calcularTotal() + "€");
    }

    public Cliente getCliente() {
        return cliente;
    }

    public ArrayList<Libro> getPedido() {
        return pedido;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}
