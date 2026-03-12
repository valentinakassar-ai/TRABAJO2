public class Libro {

    String titulo;
    String autor;
    String genero;
    boolean prestado;

    public Libro(String titulo, String autor, String genero) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.prestado = false;
    }
}

