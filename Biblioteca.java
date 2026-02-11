import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Libro> libros = new ArrayList<>();

    public void agregarLibro(Libro libro) {
        libros.add(libro);
        System.out.println("Libro agregado correctamente.");
    }

    public void mostrarLibros() {
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
        } else {
            for (Libro libro : libros) {
                System.out.println(libro);
            }
        }
    }

    public void eliminarLibro(int id) {
        Libro libroEncontrado = buscarLibroPorId(id);
        if (libroEncontrado != null) {
            libros.remove(libroEncontrado);
            System.out.println("Libro eliminado correctamente.");
        } else {
            System.out.println("Libro no encontrado.");
        }
    }

    public void actualizarLibro(int id, String nuevoTitulo, String nuevoAutor) {
        Libro libro = buscarLibroPorId(id);
        if (libro != null) {
            libro.setTitulo(nuevoTitulo);
            libro.setAutor(nuevoAutor);
            System.out.println("Libro actualizado correctamente.");
        } else {
            System.out.println("Libro no encontrado.");
        }
    }

    private Libro buscarLibroPorId(int id) {
        for (Libro libro : libros) {
            if (libro.getId() == id) {
                return libro;
            }
        }
        return null;
    }
}