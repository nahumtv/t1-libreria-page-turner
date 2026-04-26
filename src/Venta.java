import java.time.LocalDateTime;

public class Venta {
    private int idVenta;
    private LocalDateTime  fecha;
    private int cantidad;

    private Libro libro;
    private Cliente cliente;

    public Venta(){
        this.libro = new Libro();
        this.cliente = new Cliente();
    }
    public Venta(int _idVenta, LocalDateTime _fecha, int _cantidad ) {
        this.libro = new Libro();
        this.cliente = new Cliente();
        this.idVenta = _idVenta;
        this.fecha = _fecha;
        this.cantidad = _cantidad; 
    }

    public int getIdVenta() {
        return idVenta;
    }
    public void setIdVenta(int _idVenta) {
        this.idVenta = _idVenta;

    }
    public LocalDateTime getFecha() {
        return fecha;
    }
    public void setFecha(LocalDateTime _fecha) {
        this.fecha = _fecha;
    }
    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int _cantidad) {
        if(_cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad debe ser mayor a 0");
        }
        this.cantidad = _cantidad;
    }
    public Libro getLibro() {
        return libro;
    }
    public void setLibro(Libro _libro) {
        this.libro = _libro;
    }

    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente _cliente) {
        this.cliente = _cliente;
    }
}
