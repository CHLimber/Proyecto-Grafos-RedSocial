package grafos.utils;

import grafos.nopesados.Grafo;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Limber
 * @param <T>
 */
public class HayCiclo <T extends Comparable<T>>{
    private Grafo<T> elGrafo;
    private ControlMarcados controlMarcados;
    private boolean hayCiclo;
    
    

    public HayCiclo(Grafo<T> unGrafo, T verticeInicial){
        elGrafo = unGrafo;
        controlMarcados = new ControlMarcados(elGrafo.cantidadDeVertices());
        hayCiclo = hayCiclo(verticeInicial);
    }
    
    
    private boolean hayCiclo(T verticeEnTurno){
        elGrafo.validarVertice(verticeEnTurno);
        int posDelVerticeEnTurno = elGrafo.getPosicionDeVertice(verticeEnTurno);
        controlMarcados.marcarVertice((posDelVerticeEnTurno));
        Grafo<T> grafoAuxiliar = new Grafo<>();
        
        for (T vertice : elGrafo.getVertice()) {
            grafoAuxiliar.insertarVertice(vertice);
        }
        
        Iterable<T> adyacentesDelVerticeAProcesar = 
                elGrafo.getAdyacentesDeVertice(verticeEnTurno);

        for (T adyacente : adyacentesDelVerticeAProcesar){
            int posDelAdyacente = elGrafo.getPosicionDeVertice(adyacente);
            grafoAuxiliar.insertarArista(verticeEnTurno, adyacente);

            if(controlMarcados.estaVerticeMarcado(posDelAdyacente) && 
                    !grafoAuxiliar.existeAdyacencia(verticeEnTurno, adyacente)){
                return true;
            }
            if(!controlMarcados.estaVerticeMarcado(posDelAdyacente)){
                hayCiclo(adyacente);
            }
        }
        if(!seVisitoTodoLosVertices()){
            T verticeNoMarcado = elGrafo.getVertice(controlMarcados.verticeNoMarcado());
            hayCiclo(verticeNoMarcado);
        }
        return false;
    }  
    
    public boolean hayCiclo(){
        return hayCiclo;
    }
    public boolean seVisitoTodoLosVertices(){
        return controlMarcados.estanTodosLosVerticesMarcados();
    } 
}