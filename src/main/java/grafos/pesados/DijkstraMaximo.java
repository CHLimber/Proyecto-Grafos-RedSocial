package grafos.pesados;

import grafos.utils.ControlMarcados;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class DijkstraMaximo<T extends Comparable<T>> {
    GrafoPesado<T> elGrafo;
    ControlMarcados controlMarcados;
    List<Double> pesoMaximo;  // Cambiado: ahora busca el MÁXIMO
    List<Integer> camino;
    int posDeDestino;
    int posDeOrigen;
            
    public DijkstraMaximo(GrafoPesado<T> grafo, T verticeOrigen, T verticeDestino){
        elGrafo = grafo;
        elGrafo.validarVertice(verticeOrigen);
        elGrafo.validarVertice(verticeDestino);
        
        int numeroDeVertices = grafo.cantidadDeVertices();
        camino = new ArrayList<>(Collections.nCopies(numeroDeVertices, -1));
        pesoMaximo = new ArrayList<>();
        controlMarcados = new ControlMarcados(numeroDeVertices);
        
        for (int i = 0; i < numeroDeVertices; i++) {
            pesoMaximo.add(Double.NEGATIVE_INFINITY);
        }
        
        posDeOrigen = elGrafo.getPosicionDeVertice(verticeOrigen);
        posDeDestino = elGrafo.getPosicionDeVertice(verticeDestino);
        
        pesoMaximo.set(posDeOrigen, 0.0);
        
        analisisDijkstraMaximo(verticeOrigen);
    }
    
    private void analisisDijkstraMaximo(T verticeOrigen){
        int posDelVerticeOrigen = elGrafo.getPosicionDeVertice(verticeOrigen);
        controlMarcados.marcarVertice(posDelVerticeOrigen);
        
        setPesoMaximoDeAdyacentesDeUnVertice(verticeOrigen, posDelVerticeOrigen);
        
        if (posDeDestino != posDelVerticeOrigen){
            T verticeAProcesar = siguienteVerticeAProcesar();
            if (verticeAProcesar != null) {
                analisisDijkstraMaximo(verticeAProcesar);
            }
        }
    }
    
    private void setPesoMaximoDeAdyacentesDeUnVertice(T verticeAProcesar,
            int posVerticeAProcesar){
        
        Iterable<T> adyacentesDelVerticeAProcesar = 
                elGrafo.getAdyacentesDeVertice(verticeAProcesar);
        
        for (T adyacente : adyacentesDelVerticeAProcesar){
            int posDelAdyacente = elGrafo.getPosicionDeVertice(adyacente);
            
            if (controlMarcados.estaVerticeMarcado(posDelAdyacente)) {
                continue; // Ya fue procesado
            }
            
            double pesoActualDelAdyacente = pesoMaximo.get(posDelAdyacente);
            double pesoAristaActual = elGrafo.getPeso(verticeAProcesar, adyacente);
            
            double pesoAcumulado;
            if (posVerticeAProcesar == posDeOrigen) {
                pesoAcumulado = pesoAristaActual;
            } else {
                pesoAcumulado = Math.min(pesoMaximo.get(posVerticeAProcesar), pesoAristaActual);
            }
            if (pesoAcumulado > pesoActualDelAdyacente){
                pesoMaximo.set(posDelAdyacente, pesoAcumulado);
                camino.set(posDelAdyacente, posVerticeAProcesar);
            }
        }
    }
    
    private T siguienteVerticeAProcesar(){
        double maximo = Double.NEGATIVE_INFINITY;
        int pos = -1;
        
        for (int i = 0; i < elGrafo.cantidadDeVertices(); i++) {
            if (!controlMarcados.estaVerticeMarcado(i) && pesoMaximo.get(i) > maximo){
                maximo = pesoMaximo.get(i);
                pos = i;
            }
        }
        if (pos == -1) {
            return null;
        }
        return elGrafo.listaDeVertices.get(pos);
    }
    

    public double getMayorPesoMinimo(){
        double peso = pesoMaximo.get(posDeDestino);
        if (peso == Double.NEGATIVE_INFINITY) {
            return -1; 
        }
        return peso;
    }
    
    public List<T> getCamino(){
        if (pesoMaximo.get(posDeDestino) == Double.NEGATIVE_INFINITY) {
            return new ArrayList<>(); // No hay camino
        }
        
        Stack<T> pila = new Stack<>();
        int posVertice = posDeDestino;
        
        while (posVertice != -1) {            
            pila.push(elGrafo.getVerticePorPosicion(posVertice));
            posVertice = camino.get(posVertice);
        }
        
        List<T> caminoFinal = new ArrayList<>();
        while (!pila.isEmpty()) {
            caminoFinal.add(pila.pop());
        }
        
        return caminoFinal;
    }
    

    public boolean existeCamino() {
        return pesoMaximo.get(posDeDestino) != Double.NEGATIVE_INFINITY;
    }    
}