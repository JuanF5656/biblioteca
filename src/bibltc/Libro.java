package bibltc;

import java.util.ArrayList;

public class Libro {
    private String id;
    private String titulo;
    private String genero;
    private int anyoPublicacion;
    private boolean disponibilidad;
    private Autor autor;
    public ArrayList<LibroUsuario> librou = new ArrayList();
    public Libro() {

    }

    public Libro(String id, String titulo, String genero, int anyoPublicacion, boolean disponibilidad, Autor autor) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.anyoPublicacion = anyoPublicacion;
        this.disponibilidad = disponibilidad;
        this.autor = autor;
        this.autor.addLibro(this);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getAnyoPublicacion() {
        return anyoPublicacion;
    }

    public void setAnyoPublicacion(int anyoPublicacion) {
        this.anyoPublicacion = anyoPublicacion;
    }

    public boolean isDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }
}
