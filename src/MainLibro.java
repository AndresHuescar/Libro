public class MainLibro {
    public static void main(String[] args) {

        Libro libro = new Libro();
        libro.setTitulo("El Quijote");
        libro.setAutor("Cervantes");
        libro.setAnio(1605);

        libro.mostrarInfo();
    }
}
