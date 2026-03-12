import java.util.ArrayList;

public class Biblioteca {

    ArrayList<Usuario> usuarios = new ArrayList<>();
    ArrayList<Libro> libros = new ArrayList<>();
    ArrayList<Prestamo> prestamos = new ArrayList<>();

    public void registrarUsuario(Usuario usuario){
        usuarios.add(usuario);
    }

    public void prestarLibro(Usuario usuario, Libro libro){

        if(!libro.prestado){

            libro.prestado = true;

            Prestamo prestamo = new Prestamo(usuario, libro);
            prestamos.add(prestamo);

            System.out.println(usuario.nombre + " prestó el libro " + libro.titulo);

        } else {
            System.out.println("El libro ya está prestado");
        }

    }

    public void recibirLibro(Usuario usuario, Libro libro){

        libro.prestado = false;

        System.out.println(usuario.nombre + " devolvió el libro " + libro.titulo);

    }
}