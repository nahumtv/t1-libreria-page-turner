public class Cliente {
    private int idCliente;
    private String nombre;
    private String dni;
    private String email;

    public Cliente(){

    }

    public Cliente(int _idCliente, String _nombre, String _dni, String _email){
        this.idCliente = _idCliente;
        this.nombre = _nombre;
        this.dni = _dni;
        this.email = _email;
    }

    public int getIdCliente() {
        return idCliente;
    }
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getDni() {
        return dni;
    }
    public void setDni(String dni) {
        this.dni = dni;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}
