package grafos.proyecto;

import grafos.pesados.GrafoPesado;
import grafos.pesados.RecorridoGrafo;
import grafos.utils.ControlMarcados;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class BFS_Distacia2<T extends Comparable<T>> extends RecorridoGrafo<T> {
    
    private int[] distancias;                              
    private T verticeOrigen;                               
    private Map<Integer, List<T>> verticesPorDistancia;    
    private int distanciaMaxima;                           
    
    public BFS_Distacia2(GrafoPesado<T> unGrafo, T verticeInicial) {
        super(unGrafo, verticeInicial);
        
    }
    
    private void inicializarEstructuras(T verticeInicial) {
        this.verticeOrigen = verticeInicial;
        this.verticesPorDistancia = new HashMap<>();
        this.distanciaMaxima = 0;
        
        distancias = new int[elGrafol.cantidadDeVertices()];
        for (int i = 0; i < distancias.length; i++) {
            distancias[i] = -1; // -1 significa no alcanzable
        }
    }
    
    @Override
    public void ejecutarRecorrido(T verticeEnTurno) {
        if (distancias == null) {
            verticeOrigen = verticeEnTurno;
            verticesPorDistancia = new HashMap<>();
            distanciaMaxima = 0;
            distancias = new int[elGrafol.cantidadDeVertices()];
            for (int i = 0; i < distancias.length; i++) {
                distancias[i] = -1;
            }
        }
        
        elGrafol.validarVertice(verticeEnTurno);
        int posDelVertice = elGrafol.getPosicionDeVertice(verticeEnTurno);
        
        Queue<Integer> colaDeVertices = new LinkedList<>();
        Queue<Integer> colaDeDistancias = new LinkedList<>();
        
        colaDeVertices.add(posDelVertice);
        colaDeDistancias.add(0); // Distancia inicial es 0
        controlMarcados.marcarVertice(posDelVertice);
        distancias[posDelVertice] = 0;
        
        while (!colaDeVertices.isEmpty()) {
            int posDeVerticeAProcesar = colaDeVertices.poll();
            int distanciaActual = colaDeDistancias.poll();
            
            T verticeAProcesar = elGrafol.getVerticePorPosicion(posDeVerticeAProcesar);
            recorrido.add(verticeAProcesar);
           
            if (distanciaActual > distanciaMaxima) {
                distanciaMaxima = distanciaActual;
            }
            
            Iterable<T> adyacentesDelVerticeAProcesar = 
                    elGrafol.getAdyacentesDeVertice(verticeAProcesar);
            
            for (T adyacente : adyacentesDelVerticeAProcesar) {
                int posDelAdyacente = elGrafol.getPosicionDeVertice(adyacente);
                
                if (!controlMarcados.estaVerticeMarcado(posDelAdyacente)) {
                    colaDeVertices.offer(posDelAdyacente);
                    colaDeDistancias.offer(distanciaActual + 1);
                    controlMarcados.marcarVertice(posDelAdyacente);
                    distancias[posDelAdyacente] = distanciaActual + 1;
                }
            }
        }
        
        clasificarPorDistancia();
    }
    
    private void clasificarPorDistancia() {
        if (verticesPorDistancia == null) {
            verticesPorDistancia = new HashMap<>();
        }
        
        verticesPorDistancia.clear(); // Limpiar antes de clasificar
        
        for (int i = 0; i < elGrafol.cantidadDeVertices(); i++) {
            T vertice = elGrafol.getVerticePorPosicion(i);
            int distancia = distancias[i];
            
            if (!verticesPorDistancia.containsKey(distancia)) {
                verticesPorDistancia.put(distancia, new ArrayList<>());
            }
            verticesPorDistancia.get(distancia).add(vertice);
        }
    }
    
    public List<T> getVerticesADistancia(int distancia) {
        if (verticesPorDistancia == null) {
            return new ArrayList<>();
        }
        return verticesPorDistancia.getOrDefault(distancia, new ArrayList<>());
    }
    
    public T getOrigen() {
        return verticeOrigen;
    }
    
    public List<T> getAmigosDirectos() {
        return getVerticesADistancia(1);
    }
    
    public List<T> getAmigosDeAmigos() {
        return getVerticesADistancia(2);
    }
    
    public List<T> getAmigosDeAmigosDeAmigos() {
        return getVerticesADistancia(3);
    }
    
    public List<T> getTodosLosAlcanzables() {
        List<T> alcanzables = new ArrayList<>();
        for (int distancia = 2; distancia <= distanciaMaxima; distancia++) {
            alcanzables.addAll(getVerticesADistancia(distancia));
        }
        return alcanzables;
    }
    
    public List<T> getTodosLosAlcanzablesConDirectos() {
        List<T> alcanzables = new ArrayList<>();
        for (int distancia = 1; distancia <= distanciaMaxima; distancia++) {
            alcanzables.addAll(getVerticesADistancia(distancia));
        }
        return alcanzables;
    }
    
    public List<T> getNoAlcanzables() {
        return getVerticesADistancia(-1);
    }
    
    public int getDistancia(T vertice) {
        if (distancias == null) {
            return -1;
        }
        elGrafol.validarVertice(vertice);
        int pos = elGrafol.getPosicionDeVertice(vertice);
        return distancias[pos];
    }

    public int getDistanciaMaxima() {
        return distanciaMaxima;
    }
    
    public boolean esAlcanzable(T vertice) {
        return getDistancia(vertice) >= 0;
    }
}