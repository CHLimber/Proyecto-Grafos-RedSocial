package grafos.pesados;

import grafos.pesados.*;
import grafos.utils.ControlMarcados;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Limber
 * @param <T>
 */
public abstract class RecorridoGrafo<T extends Comparable<T>> {
    protected GrafoPesado<T> elGrafol;
    protected ControlMarcados controlMarcados;
    protected List<T> recorrido;

    public RecorridoGrafo(GrafoPesado<T> unGrafo, T verticeInicial){
        elGrafol = unGrafo;
        controlMarcados = new ControlMarcados(elGrafol.cantidadDeVertices());
        recorrido = new ArrayList<>();
        ejecutarRecorrido(verticeInicial);
    }
    
    public abstract void ejecutarRecorrido(T verticeEnTurno);
    
    public List<T> getRecorrido(){
        return recorrido;
    }
    
    public boolean seVisitoElVertice(T elVertice){
        elGrafol.validarVertice(elVertice);
        int posDelVertice = elGrafol.getPosicionDeVertice(elVertice);
        return controlMarcados.estaVerticeMarcado(posDelVertice);
    }
       
    public boolean seVisitoTodoLosVertices(){
        return controlMarcados.estanTodosLosVerticesMarcados();
    } 
}