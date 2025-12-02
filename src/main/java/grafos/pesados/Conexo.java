package grafos.pesados;

import grafos.utils.ControlMarcados;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Conexo<T extends Comparable<T>> {
    
    private GrafoPesado<T> grafo;
    private boolean esDirigido;
    private List<List<T>> componentesConexas;
    
    public Conexo(GrafoPesado<T> unGrafo) {
        this.grafo = unGrafo;
        this.esDirigido = (unGrafo instanceof DiGrafoPesado);
        this.componentesConexas = new ArrayList<>();
    }
    
    public boolean esConexo() {
        if (grafo.cantidadDeVertices() == 0) {
            return true;
        }
        
        if (esDirigido) {
            return esFuertementeConexo();
        } else {
            return esConexoNodirigido();
        }
    }
    
    private boolean esConexoNodirigido() {
        if (grafo.cantidadDeVertices() == 0) {
            return true;
        }
        T verticeInicial = grafo.getVerticePorPosicion(0);
        BFS bfs = new BFS(grafo, verticeInicial);
        
        return bfs.seVisitoTodoLosVertices();
    }
    
    private boolean esFuertementeConexo() {
        if (grafo.cantidadDeVertices() == 0) {
            return true;
        }
        
        for (int i = 0; i < grafo.cantidadDeVertices(); i++) {
            T vertice = grafo.getVerticePorPosicion(i);
            BFS<T> bfs = new BFS(grafo, vertice);
            
            if (!bfs.seVisitoTodoLosVertices()) {
                return false;
            }
        }
        
        return true;
    }
    
    public boolean estanConectados(T vertice1, T vertice2) {
        grafo.validarVertice(vertice1);
        grafo.validarVertice(vertice2);
        
        BFS bfs = new BFS(grafo, vertice1);
        
        int posVertice2 = grafo.getPosicionDeVertice(vertice2);
        return bfs.seVisitoElVertice(posVertice2);
    }
    
    public List<T> encontrarVerticesAislados() {
        List<T> aislados = new ArrayList<>();
        
        for (int i = 0; i < grafo.cantidadDeVertices(); i++) {
            T vertice = grafo.getVerticePorPosicion(i);
            int grado = grafo.gradoDeVertice(vertice);
            
            if (grado == 0) {
                aislados.add(vertice);
            }
        }
        
        return aislados;
    }
}