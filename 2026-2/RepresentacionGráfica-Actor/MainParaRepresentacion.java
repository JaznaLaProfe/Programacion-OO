package guia3.ejercicio1;

public class MainParaRepresentacion {
    public static void main() {
        Actor ax = new Actor("Brad Pitt");
        Pelicula px = new Pelicula("Troya", 2004, 130, 17);
        Pelicula py = new Pelicula("Guerra Mundial Z", 2013, 125, 20);
        System.out.println(ax.agregarPelicula(px));
        System.out.println(ax.agregarPelicula(py));
        System.out.println(ax.agregarPelicula(new Pelicula("Thelma & Louise", 1991, 190, 18 )));

        System.out.println(ax.obtenerPeliculaMasAntigua());
    }
}
