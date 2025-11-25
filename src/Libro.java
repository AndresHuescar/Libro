public class Libro {

    private String titulo;
    private String autor;
    private int anio;

    // Constructor vacío (Sirve para crear un objeto sin necesidad de darle valores al principio)
    public Libro() {}

    // Constructor opcional con parámetros
    public Libro(String titulo, String autor, int anio) {
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
    }

    // Getters y Setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    // Metodo para mostrar información
    public void mostrarInfo() {
        System.out.println("Libro: " + titulo + " | Autor: " + autor + " | Año: " + anio);
    }
}
