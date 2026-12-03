package guia3.ejercicio1;

public class  Pelicula{
    public String titulo;
    public int anioAparicion;
    public int minutosDuracion;
    public int mesesRodaje;

    public Pelicula(String titulo, int aparicion, int minutos, int mesesRodaje){
        this.titulo = titulo;
        this.anioAparicion = aparicion;
        this.minutosDuracion = minutos;
        this.mesesRodaje = mesesRodaje;
    }

    public String toString(){
        return this.titulo + ", aparece en " + this.anioAparicion + " dura " + this.minutosDuracion +
                " minutos y se rodó en " + this.mesesRodaje + " meses";
    }

    public boolean equals(Object o){
        if (o instanceof Pelicula p){
            return p.titulo.equalsIgnoreCase(this.titulo) && p.anioAparicion == this.anioAparicion;
        }
        return false;
    }
}
