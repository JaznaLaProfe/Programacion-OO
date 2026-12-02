package gestion_inventario;

public class Producto {
    public String nombre;
    public int stock;

    public Producto(String nombre){
        this.nombre = nombre;
    }

    public void reabastecer(int cajas){
        this.stock += cajas*12;
    }
    @Override
    public String toString(){
        return this.nombre + ", " + this.stock + " unidades";
    }

    @Override
    public boolean equals(Object otro){
        if (otro instanceof Producto p){
            return this.nombre.equalsIgnoreCase(p.nombre);
        }
        return false;
    }
}
