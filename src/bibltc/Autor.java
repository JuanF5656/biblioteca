package bibltc;

import java.util.ArrayList;

public class Autor {
    private static long contador = 0;
    private long id;
    private String nombre;
    private String nacionalidad;
    private ArrayList<Libro> libros = new ArrayList<>();


    public Autor() {
        id = ++contador;
    }

    public Autor(String nombre, String nacionalidad) {
        this.id = ++contador;
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }

    public long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public  void addLibro(Libro libro){
        this.libros.add(libro);
    }
    public ArrayList<Libro> getLibros() {
        return this.libros;
    }



}
