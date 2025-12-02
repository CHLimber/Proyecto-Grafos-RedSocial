package arboles.adt;


import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Limber
 * @param <T>
 */
public class NodoMVias<T> {
    private List<T> listaDeDatos;
    private List<NodoMVias<T>> listaDeHijos;
    
    public NodoMVias(int orden){
        this.listaDeDatos = new ArrayList<>();
        this.listaDeHijos = new ArrayList<>();
        
        for (int i = 0; i < orden; i++) {
            this.listaDeDatos.add((T) NodoMVias.datoVacio());
            this.listaDeHijos.add(NodoMVias.nodoVacio());
        }
        this.listaDeHijos.add(NodoMVias.nodoVacio());
    
    }
    
    public static Object datoVacio(){
        return null;
    }
    
    public static NodoMVias nodoVacio() {
        return null;
    }
    
    public NodoMVias(int orden, T primerDato){
        this(orden);
        this.listaDeDatos.set(0, primerDato);   
    }
    
    public static boolean esNodoVacio(NodoMVias nodo){
        return nodo == NodoMVias.nodoVacio();
    }
    
    public boolean esDatoVacio(int posicion){
        return this.listaDeDatos.get(posicion) == NodoMVias.datoVacio();
    }

    public boolean esHijoVacio(int posicion){
        return this.listaDeHijos.get(posicion) == NodoMVias.nodoVacio();
    }
    
    //PRE: El parameto posicion esta dentro del rango de las posiciones
    //de la lista
    public void setDato(int posicion, T dato){
        this.listaDeDatos.set(posicion, dato);
    }
    
    public T getDato(int posicion){
        return this.listaDeDatos.get(posicion);
    }
    
    public void setHijo(int posicion, NodoMVias nodo){
        this.listaDeHijos.set(posicion, nodo);
    }
    
    public NodoMVias<T> getHijo(int posicion){
        return this.listaDeHijos.get(posicion);
    }
    
    public int nroDeDatosNoVacios(){
        int cantidad  = 0;
        for (int i = 0 ; i < this.listaDeDatos.size(); i++){
            if (!this.esDatoVacio(i)) cantidad ++;
        }
        return cantidad;
    }
    
    public boolean estanDatosLllenos(){
        return this.listaDeDatos.size() == this.nroDeDatosNoVacios();
    }
    
    public boolean esHoja(){
        for (int i = 0; i < this.listaDeHijos.size(); i++) {
            if(!this.esHijoVacio(i))
                return false;
        }
        return true;
    }
    
}
