package grafos.pesados;

import grafos.utils.ControlMarcados;

/**
 *
 * @author Limber
 * @param <T>
 */
public class Prim <T extends Comparable<T>>{
    ControlMarcados controlMarcados;
    GrafoPesado<T> elGrafo;
    T verticeOrigen;
    
    public Prim(GrafoPesado<T> grafo, T vertice){
        elGrafo = new GrafoPesado(grafo.listaDeVertices);
        controlMarcados = new ControlMarcados(grafo.cantidadDeVertices());
        verticeOrigen = vertice;
        
        controlMarcados.marcarVertice(elGrafo.getPosicionDeVertice(vertice));
        algoritmoPrim(grafo);
    }
    
    private void algoritmoPrim(GrafoPesado<T> grafo){
        int posDeVerticeDestino = vertiticeConMenorPesoNoMarcado(grafo);
        T verticeDestino = elGrafo.listaDeVertices.get(posDeVerticeDestino);
        double min = grafo.getPeso(verticeOrigen, verticeDestino);
        controlMarcados.marcarVertice(posDeVerticeDestino);
        
        elGrafo.insertarArista(verticeOrigen,verticeDestino, min);
        
        if (!controlMarcados.estanTodosLosVerticesMarcados()){
            algoritmoPrim(grafo);
        }
    }
    
    public int vertiticeConMenorPesoNoMarcado(GrafoPesado<T> grafo){
        double min = Double.POSITIVE_INFINITY;
        int posDeVerticeARetornar = -1;
        
        for (int i = 0; i < elGrafo.cantidadDeVertices(); i++) {
            if (controlMarcados.estaVerticeMarcado(i)){
                for (AdyacenteConPeso adyacente : grafo.listaDeAdyacencias.get(i)) {
                    int posVerticeDestino = adyacente.getIndiceVertice();
                    if (!controlMarcados.estaVerticeMarcado(posVerticeDestino) &&
                            min > adyacente.getPeso()){
                        verticeOrigen = elGrafo.listaDeVertices.get(i);
                        min = adyacente.getPeso();
                        posDeVerticeARetornar = posVerticeDestino;
                    }
                }
            }
        }
        return posDeVerticeARetornar;
    }
    
    public GrafoPesado<T> getPrim(){
        return elGrafo;
    }
}