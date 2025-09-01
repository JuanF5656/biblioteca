import bibltc.Autor;
import bibltc.Libro;
import bibltc.LibroUsuario;
import bibltc.Usuario;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Autor autor = new Autor("aa", "noruega");
        Libro libro = new Libro("1L", "titulo", "gen", 2020, false, autor);
        Libro libro2 = new Libro("2L", "titulo2", "gen2", 2021, true, autor);
        Libro libro3 = new Libro("3L", "titulo3", "gen3", 2022, true, autor);
        Autor autor2 = new Autor("zz","siruega");
        Libro orbil = new Libro("L1", "olutit", "neg", 202, true, autor2);
        Libro orbil2 = new Libro("2L", "2olutit", "2neg", 1202, true, autor2);
        for (int i = 0; i<autor.getLibros().size(); i++) {
            System.out.println(autor.getLibros().get(i).getTitulo());
            System.out.println(autor.getLibros().get(i).getAutor().getNombre());
            System.out.println(autor.getLibros().get(i).getGenero());
            System.out.println(autor.getLibros().get(i).isDisponibilidad()+"\n");

        }
        ArrayList<Libro> libros = new ArrayList<>();
        libros.add(libro);
        libros.add(libro2);
        libros.add(orbil);
        libros.add(orbil2);
        Usuario jp= new  Usuario("JP", "JP@jp.com.jp", "8540928408");
        System.out.println(libro2.isDisponibilidad());
        LibroUsuario w = new LibroUsuario(111, "25/25/25", libro2, jp);
        System.out.println(libro2.isDisponibilidad());

        //mostrar libros disponibles, mostrar autores y sus libros, mostrar historial de prestamos
        //mostrar prestamos hechos por jp



    }
}