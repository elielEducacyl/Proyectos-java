package POO;

import java.util.Arrays;

public class Libro {
    private String titulo;
    private String autor;
    private int[] paginas;

    // Constructores
    public Libro(String titulo, String autor, int[] paginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
    }

    public Libro(String titulo) {
        this(titulo, "Desconocido", null);
    }

    public Libro(Libro libro) {
        this.titulo = libro.titulo;
        this.autor = libro.autor;
        this.paginas = Arrays.copyOf(libro.paginas, libro.paginas.length);
    }

    // Getters y Setters
    public int[] getPaginas() {
        return paginas;
    }

    public void setPaginas(int[] paginas) {
        this.paginas = paginas;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setPaginas(int valor, int pagina) {
        this.paginas[valor] = pagina;
    }

    // Metodos
    public void mostrar() {
        System.out.println("Titulo: " + this.titulo + " Autor: " + this.autor);

        for (int i = 0; i < this.paginas.length; i++) {
            System.out.println("Pagina " + (i + 1) + " : " + this.paginas[i]);
        }
    }

}
