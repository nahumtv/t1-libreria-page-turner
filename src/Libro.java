public class Libro {
    private int idLibro;
    private String titulo;
    private String nombre;
    private String isbn;
    private double precio;
    private int stock;

    public Libro() {

    }
    public Libro(int _idLibro, String _titutlo, String _nombre, String _isbn, double _precio, int _stock){
        this.idLibro = _idLibro;
        this.titulo = _titutlo;
        this.nombre = _nombre;
        this.isbn = _isbn;
        this.precio = _precio;
        this.aumentarStock(_stock);

    }

    public int getIdLibro() {
        return idLibro;
    }
    public void setIdLibro(int _idLibro) {
        this.idLibro = _idLibro;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String _titulo) {
        this.titulo = _titulo;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String _nombre) {
        this.nombre = _nombre;
    }
    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String _isbn) {
        this.isbn = _isbn;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double _precio) {
        this.precio = _precio;
    }
    public int getStock() {
        return stock;
    }
    public void aumentarStock(int _cantidad) {
        if(_cantidad <= 0) {
           throw new IllegalArgumentException("La cantidad debe ser mayo a 0");
        }
        this.stock += _cantidad;
    }
    public void reducirStock(int _cantidad) {
        if(_cantidad <= 0) {
           throw new IllegalArgumentException("La cantidad debe ser mayo a 0");
        }

        if(_cantidad > this.stock) {
           throw new IllegalArgumentException("No hay stock suficiente");
        }

        this.stock -= _cantidad;
    }
    
}
