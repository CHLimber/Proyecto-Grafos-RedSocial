package grafos.pesados;

import grafos.nopesados.*;
import java.util.LinkedList;
import java.util.Queue;

/**
 *
 * @author Limber
 * @param <T>
 * No profundidad
 */
public class BFS <T extends Comparable<T>> extends RecorridoGrafo<T>{
    
    public BFS(GrafoPesado<T> unGrafo, T verticeInicial){
        super(unGrafo, verticeInicial);
    }

    @Override
    public void ejecutarRecorrido(T verticeEnTurno) {
        elGrafol.validarVertice(verticeEnTurno);
        int posDelVertice = elGrafol.getPosicionDeVertice(verticeEnTurno);
        Queue<Integer> colaDeVertices = new LinkedList<>();
        colaDeVertices.add(posDelVertice);
        controlMarcados.marcarVertice((posDelVertice));
        do {            
            int posDeVerticeAProcesar = colaDeVertices.poll();
            T verticeAProcesar = elGrafol.getVerticePorPosicion(posDeVerticeAProcesar);
            recorrido.add(verticeAProcesar);
            Iterable<T> adyacentesDelVerticeAProcesar = 
                    elGrafol.getAdyacentesDeVertice(verticeAProcesar);
            
            for (T adyacente : adyacentesDelVerticeAProcesar){
                int posDelAdyacente = elGrafol.getPosicionDeVertice(adyacente);
            
                if(!controlMarcados.estaVerticeMarcado(posDelAdyacente)){
                    colaDeVertices.offer(posDelAdyacente);
                    controlMarcados.marcarVertice(posDelAdyacente);
                }
            }
        } while (!colaDeVertices.isEmpty());
    }
}