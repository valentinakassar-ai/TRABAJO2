public class Main {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();

        Usuario usuario1 = new Usuario("Juan", "Perez", "001");
        Usuario usuario2 = new Usuario("Valentina", "Guzmán", "002");

        Libro libro1 = new Libro("Don Quijote", "Cervantes", "Novela");
        Libro libro2 = new Libro("Cien años de soledad ", "Gabriel García Marquez", "Novela");

        biblioteca.registrarUsuario(usuario1);
        biblioteca.registrarUsuario(usuario2);

        biblioteca.prestarLibro(usuario1, libro1);
        biblioteca.prestarLibro(usuario2, libro2);

        biblioteca.recibirLibro(usuario1, libro1);
        biblioteca.recibirLibro(usuario2, libro2);

    }

}
