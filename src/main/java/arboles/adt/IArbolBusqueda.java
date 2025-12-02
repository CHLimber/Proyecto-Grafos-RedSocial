package arboles.adt;

import arboles.adt.*;
import arboles.excepciones.ExcepcionDatoNoExiste;
import arboles.excepciones.ExcepcionDatoYaExiste;
import java.util.List;

/**
 *
 * @author Limber
 * @param <T>
 */
public interface IArbolBusqueda <T extends Comparable <T>> {
    
    void insertar (T dato) throws ExcepcionDatoYaExiste;
    void eliminar (T dato) throws ExcepcionDatoNoExiste;
    T buscar(T dato);
    boolean contiene(T dato);
    
    int size();
    int altura();
    void vaciar();
    boolean esArbolVacio();
    int nivel();
    
    List<T> recorridoEnInOrden();
    List<T> recorridoEnPreOrden();
    List<T> recorridoEnPostOrden();
    List<T> recorridoPorNiveles();
    
    T maximo();
    T minimo();

}
    

