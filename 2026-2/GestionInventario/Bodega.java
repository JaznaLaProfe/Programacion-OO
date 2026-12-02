package gestion_inventario;

import java.util.ArrayList;

public class Bodega {
    public String nombre;
    public ArrayList<Producto> productos;

    public Bodega(String nombre){
        this.nombre = nombre;
        this.productos = new ArrayList<>();
    }

    public boolean registrarProducto(Producto nuevo){
        if (!this.productos.contains(nuevo)){
            this.productos.add(nuevo);
            return true;
        }
        return false;
    }

    public Producto productoMayorStock(){
        Producto seleccionado = null;
        int mayor = -1;
        for(Producto p : this.productos){
            if (p.stock > mayor){
                seleccionado = p;
                mayor = p.stock;
            }
        }
        return seleccionado;
    }

    public double stockPromedio(){
        double suma = 0;
        for(Producto p : this.productos){
            suma += p.stock;
        }
        return (this.productos.isEmpty()?0:suma/this.productos.size());
    }

    public boolean cumpleStockMinimo(int minimo){
        for(Producto p : this.productos){
            if (p.stock < minimo){
                return false;
            }
        }
        return true;
    }

    public boolean retirarProducto(Producto obsoleto){
        return this.productos.remove(obsoleto);
    }

    public int totalProductos(){
        return this.productos.size();
    }

    public boolean reemplazarProducto(Producto antiguo, Producto reemplazo){
        int indice = this.productos.indexOf(antiguo);
        if (indice != -1){
            /* Verifica que el reemplazo NO EXISTA PREVIAMENTE EN LA COLECCION */
            if (!this.productos.contains(reemplazo)){
                this.productos.set(indice, reemplazo);
                return true;
            }
        }
        return false;
    }

    public boolean actualizarPorPosicion(int indice, Producto nuevo){
        /* Verifica si el indice está en los limites */
        if (indice >= 0 && indice < this.productos.size()){
            if (!this.productos.contains(nuevo)){
                this.productos.set(indice, nuevo);
                return true;
            }
        }
        return false;
    }
}
