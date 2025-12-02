package grafos.pesados;

import grafos.utils.HayCiclo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Limber
 * @param <T>
 */
public class Kruskal<T extends Comparable<T>> {
    GrafoPesado<T> elGrafo;
    List<Arrista> listaDeArristas;
    //Algoritmo que les permita deteminda desde q vertice llegar a otro vertice sin usar warshall
    public Kruskal(GrafoPesado<T> grafo){
        elGrafo = new GrafoPesado<>(grafo.listaDeVertices);
        listaDeArristas = new ArrayList<>();
        
        for (int i = 0; i < grafo.listaDeAdyacencias.size(); i++) {
            Iterable<AdyacenteConPeso> adyacentesDelVertice = grafo.listaDeAdyacencias.get(i);
            for (AdyacenteConPeso adyacente : adyacentesDelVertice){
                listaDeArristas.add(new Arrista(i, adyacente.getIndiceVertice(), 
                        adyacente.getPeso()));
            }
        }
        Collections.sort(listaDeArristas);
        
        while (!listaDeArristas.isEmpty()) {            
            Arrista arrista = listaDeArristas.remove(0);
            
            T verticeOrigen = elGrafo.getVerticePorPosicion(arrista.posDeOrigen);
            T verticeDestino = elGrafo.getVerticePorPosicion(arrista.posDeDestino);
            
            elGrafo.insertarArista(verticeOrigen, verticeDestino, arrista.getCosto());
//            if (elGrafo.tieneCiclo()){
//                elGrafo.eliminarArista(verticeOrigen, verticeDestino);
//            }
        }
    }
    
    public GrafoPesado<T> getKruskal(){
        return elGrafo;
    }
}