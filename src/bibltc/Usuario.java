package bibltc;

import java.util.ArrayList;

public class Usuario {
    private static long contador = 0;
    private long id;
    private String nombre;
    private String email;
    private String telefono;
    public ArrayList<LibroUsuario> librosu = new ArrayList<>();

    public Usuario() {
        id = ++contador;
    }

    public Usuario(String nombre, String email, String telefono) {
        this.id = ++contador;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
