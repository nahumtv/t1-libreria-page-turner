import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

public class Reserva {
    private int idReserva;
    private  LocalDateTime fecha;

    private List<Cliente> clientes;


    public Reserva(){
        this.clientes = new ArrayList<>();
    }

    public Reserva(int _idReserva, LocalDateTime _fecha) {
        this.clientes = new ArrayList<>();
        this.idReserva = _idReserva;
        this.fecha = _fecha;
    }
    public int getIdReserva() {
        return idReserva;
    }
    public void setIdReserva(int _idReserva) {
        this.idReserva = _idReserva;
    }
    public LocalDateTime getFecha() {
        return fecha;
    }
    public void setFecha(LocalDateTime _fecha) {
        this.fecha = _fecha;
    }
    public List<Cliente> getClientes() {
        return clientes;
    }

    public void agregarCliente(Cliente _cliente) {
        this.clientes.add(_cliente);
    }
    
}
