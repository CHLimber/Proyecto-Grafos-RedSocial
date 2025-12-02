package grafos.pesados;

import grafos.utils.ControlMarcados;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

/**
 * 
 * @author Limber
 * @param <T>
 */
public class Dijkstra<T extends Comparable<T>> {
    GrafoPesado<T> elGrafo;
    ControlMarcados controlMarcados;
    List<Double> peso;
    List<Integer> camino;
    int posDeDestino;
            
    public Dijkstra(GrafoPesado<T> grafo, T verticeOrigen, T verticeDestino){
        elGrafo = grafo;
        elGrafo.validarVertice(verticeOrigen);
        elGrafo.validarVertice(verticeDestino);
        
        int numeroDeVertices = grafo.cantidadDeVertices();
        camino = new ArrayList<>(Collections.nCopies(numeroDeVertices,-1));
        peso = new ArrayList<>();
        controlMarcados = new ControlMarcados(numeroDeVertices);
        for (int i = 0; i < numeroDeVertices; i++) {
            peso.add(Double.POSITIVE_INFINITY);
        }
        posDeDestino = elGrafo.getPosicionDeVertice(verticeDestino);
        peso.set(grafo.getPosicionDeVertice(verticeOrigen), 0.0);
        analisisDijkstra(verticeOrigen);
    }
    
    private void analisisDijkstra(T verticeOrigen){
        int posDelVerticeOrigen = elGrafo.getPosicionDeVertice(verticeOrigen);
        controlMarcados.marcarVertice(posDelVerticeOrigen);
        
        setPesoTemporalDeAdyacentesDeUnVertice(verticeOrigen, posDelVerticeOrigen);
        
        if (posDeDestino != posDelVerticeOrigen){
            T verticeAProcesar = siguienteVerticeAProcesar();
            analisisDijkstra(verticeAProcesar);
        }
    }
    
    private void setPesoTemporalDeAdyacentesDeUnVertice(T verticeAProcesar,
            int posVerticeAProcesar){
        
        Iterable<T> adyacentesDelVerticeAProcesar = 
                elGrafo.getAdyacentesDeVertice(verticeAProcesar);

        for (T adyacente : adyacentesDelVerticeAProcesar){
            int posDelAdyacente = elGrafo.getPosicionDeVertice(adyacente);
            
            double pesoDeAdyacente = peso.get(posDelAdyacente);
            double pesoAcumulado = elGrafo.getPeso(verticeAProcesar, adyacente) +
                    peso.get(posVerticeAProcesar);
            
            if (pesoDeAdyacente > pesoAcumulado){
                peso.set(posDelAdyacente, pesoAcumulado);
                camino.set(posDelAdyacente, posVerticeAProcesar);
            }
        }
    }
    
    private T siguienteVerticeAProcesar(){
        double minimo = Double.POSITIVE_INFINITY;
        int pos = -1;
        
        for (int i = 0; i < elGrafo.cantidadDeVertices(); i++) {
            if (!controlMarcados.estaVerticeMarcado(i) && peso.get(i) < minimo){
                minimo = peso.get(i);
                pos = i;
            }
        }
        return elGrafo.listaDeVertices.get(pos);
    }
    
    public double getMenorPeso(){
        return peso.get(posDeDestino);
    }
    
    public List<T> getCamino(){
        Stack<T> pilaARetornar = new Stack<>();
        int posVertice = posDeDestino;
        while (posVertice != -1) {            
            pilaARetornar.push(elGrafo.getVerticePorPosicion(posVertice));
            posVertice = camino.get(posDeDestino);
        }
        return pilaARetornar;
    }
}