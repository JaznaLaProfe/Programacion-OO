package guia3.ejercicio1;

public class Main {
    public static void main() {
        Actor ax = new Actor("Brad Pitt");
        System.out.println("Insercion 1 : " + ax.agregarPelicula(new Pelicula("El corazón de la bestia", 2024, 115, 14 )));
        System.out.println("Insercion 2 : " + ax.agregarPelicula(new Pelicula("Thelma & Louise", 1991, 190, 18 )));

        Pelicula px = new Pelicula("Troya", 2004, 130, 17);
        Pelicula py = new Pelicula("Guerra Mundial Z", 2013, 125, 20);

        System.out.println("Insercion 3 : " + ax.agregarPelicula(new Pelicula("Troya", 2004, 130, 17)));
        System.out.println("Insercion 4 : " + ax.agregarPelicula(px));
        System.out.println("Insercion 5 : " + ax.agregarPelicula(py));

        /* Muestra el listado de películas */
        System.out.println("=== LISTADO DE PELÍCULAS ===");
        for (Pelicula p : ax.filmografia){
            System.out.println("\t" + p);
        }

        System.out.println("=== ESTADÍSTICOS ===");
        System.out.println("Estadidtico 1: Promedio duración: " + ax.calcularPromedioDuracion());
        System.out.println("Estadidtico 2: más antigua: " + ax.obtenerPeliculaMasAntigua());
        System.out.println("Estadidtico 3: más reciente: " + ax.obtenerPeliculaMasReciente());
    }
}
