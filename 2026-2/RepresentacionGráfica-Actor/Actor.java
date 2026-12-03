package guia3.ejercicio1;

import java.util.ArrayList;

public class Actor {
    public String nombre;
    public String nacionalidad;
    public ArrayList<Pelicula> filmografia;

    public Actor(String nombre){
        this.nombre = nombre;
        this.filmografia = new ArrayList<Pelicula>();
    }

    public boolean agregarPelicula(Pelicula p){
        if (!this.filmografia.contains(p)){
            this.filmografia.add(p);
            return true;
        }
        return false;
    }

    /**
     *
     * @return Retorna el objeto Película con el mayor año de aparición.
     */
    public Pelicula obtenerPeliculaMasReciente(){
        Pelicula reciente = (this.filmografia.isEmpty()?null:this.filmografia.getFirst());
        for(int i=1; i < this.filmografia.size(); i++){
            if (this.filmografia.get(i).anioAparicion > reciente.anioAparicion){
                reciente = this.filmografia.get(i);
            }
        }
        return reciente;
    }

    /**
     *
     * @return Retorna el objeto Película con el menor año de aparición.
     */
    public Pelicula obtenerPeliculaMasAntigua(){
        Pelicula antigua = (this.filmografia.isEmpty()?null:this.filmografia.getFirst());
        for(int i=1; i < this.filmografia.size(); i++){
            if (this.filmografia.get(i).anioAparicion < antigua.anioAparicion){
                antigua = this.filmografia.get(i);
            }
        }
        return antigua;

    }
    public double calcularPromedioDuracion(){
        double suma = 0;
        for(Pelicula p : this.filmografia){
            suma += p.minutosDuracion;
        }
        return (this.filmografia.isEmpty()?0:suma/this.filmografia.size());
    }
}
