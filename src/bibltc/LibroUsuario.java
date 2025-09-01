package bibltc;

public class LibroUsuario {
    private long codigo;
    private String fecha;
    private Libro libro;
    private Usuario usuario;

    public LibroUsuario() {}

    public LibroUsuario(long codigo, String fecha, Libro libro, Usuario usuario) {
        this.codigo = codigo;
        this.fecha = fecha;
        this.libro = libro;
        this.usuario = usuario;
        this.libro.librou.add(this);
        this.libro.setDisponibilidad(false);
        this.usuario.librosu.add(this);

    }




}
