package grafos.pesados;

import grafos.pesados.*;
import java.util.LinkedList;
import java.util.Queue;

/**
 *
 * @author Limber
 * @param <T>
 * No DFS
 */
public class DFS <T extends Comparable<T>> extends RecorridoGrafo<T>{
    
    public DFS(GrafoPesado unGrafo, T verticeInicial){
        super(unGrafo, verticeInicial);
    }

    @Override
    public void ejecutarRecorrido(T verticeEnTurno) {
        elGrafol.validarVertice(verticeEnTurno);
        int posDelVerticeEnTurno = elGrafol.getPosicionDeVertice(verticeEnTurno);
        recorrido.add(verticeEnTurno);
        controlMarcados.marcarVertice((posDelVerticeEnTurno));
       
        Iterable<T> adyacentesDelVerticeAProcesar = 
                elGrafol.getAdyacentesDeVertice(verticeEnTurno);

        for (T adyacente : adyacentesDelVerticeAProcesar){
            int posDelAdyacente = elGrafol.getPosicionDeVertice(adyacente);

            if(!controlMarcados.estaVerticeMarcado(posDelAdyacente)){
                this.ejecutarRecorrido(adyacente);
            }
        }
    }
    
}
