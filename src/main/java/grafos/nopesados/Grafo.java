package grafos.nopesados;
import grafos.excepciones.*;
import grafos.utils.ControlMarcados;
import grafos.utils.HayCiclo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Limber
 * @param <T>
 */
public class Grafo <T extends Comparable<T>> {
    protected List<T> listaDeVertices;
    protected List<List<Integer>> listaDeAdyacencias;
    
    protected static final int POS_DE_VERTICE_INVALIDO = -1;
    protected static final int NRO_DE_VERTICE_INVALIDO = -1;
    
    public Grafo(){
        listaDeAdyacencias = new ArrayList<>();
        listaDeVertices = new ArrayList<>();
    }
    
    public Grafo(Iterable<T> vertices){
        this();
        for (T unVertice : vertices) {
            this.insertarVertice(unVertice);
        }
    }
    
    public int getPosicionDeVertice(T unVertice){
        for (int i = 0; i < listaDeVertices.size(); i++) {
            T verticeEnTurno = listaDeVertices.get(i);
            if (verticeEnTurno.compareTo(unVertice) == 0){
                return i;
            }
        }
        return POS_DE_VERTICE_INVALIDO;
    }
    
    public void validarVertice(T unVertice){
        int posDelVertice = getPosicionDeVertice(unVertice);
        if (posDelVertice == POS_DE_VERTICE_INVALIDO){
            throw new IllegalArgumentException("El vertice" +
                    unVertice + "no exsiste en su grafo");
        }
    }
    
    public int cantidadDeVertices(){
        return listaDeVertices.size();
    }
    
    public void insertarVertice(T unVertice){
        int posDelVertice = getPosicionDeVertice(unVertice);
        if(posDelVertice != POS_DE_VERTICE_INVALIDO){
            throw new IllegalArgumentException("El vertice" + 
                    unVertice + "ya existe en su grafo");
        }
        listaDeVertices.add(unVertice);
        listaDeAdyacencias.add(new ArrayList<>());
    }
    
    public Iterable<T> getVertice(){
        return listaDeVertices;
    }
    
    public T getVertice(int pos){
        return listaDeVertices.get(pos);
    }
    
    public Iterable<T> getAdyacentesDeVertice(T unVertice){
        validarVertice(unVertice);
        int posDelVertice = getPosicionDeVertice(unVertice);
        List<Integer> adyacenteDelVertice = listaDeAdyacencias.get(posDelVertice);
        List<T> listaDeVerticesAdyacentes = new ArrayList<>();
        for(Integer posDeAdyacente : adyacenteDelVertice){
            listaDeVerticesAdyacentes.add(listaDeVertices.get(posDeAdyacente));
        }
        return listaDeVerticesAdyacentes;
    }
    
    public boolean existeAdyacencia(T verticeOrigen, T verticeDestino){
        validarVertice(verticeOrigen);
        validarVertice(verticeDestino);
        int posDelVeticeOrigen = getPosicionDeVertice(verticeOrigen);
        int posDelVeticeDestino = getPosicionDeVertice(verticeDestino);
        List<Integer> adyacentesDeOrigen = listaDeAdyacencias.get(posDelVeticeOrigen);
        return adyacentesDeOrigen.contains(posDelVeticeDestino);
    }
    
    public int gradoDeVertice(T unVertice){
        validarVertice(unVertice);
        int posDelVertice = getPosicionDeVertice(unVertice);
        List<Integer> adyacentesDelVertice = listaDeAdyacencias.get(posDelVertice);
        return adyacentesDelVertice.size();
    }
    
    public T getVerticePorPosicion(int posDeVertice){
        if (posDeVertice < 0 || posDeVertice >= (listaDeVertices.size())){
            throw new IllegalArgumentException("La posicion de vertice indicada no es valida en su grafo");
        }
        return listaDeVertices.get(posDeVertice);
    }
    
    public void insertarArista(T verticeOrigen, T verticeDestino) throws ExcepcionAristaYaExiste{
        if (existeAdyacencia(verticeOrigen, verticeDestino)){
            throw new ExcepcionAristaYaExiste();
        }
        int posDeVerticeOrigen = getPosicionDeVertice(verticeOrigen);
        int posDeVerticeDestino = getPosicionDeVertice(verticeDestino);
        List<Integer> adyacentesDeOrigen = listaDeAdyacencias.get(posDeVerticeOrigen);
        adyacentesDeOrigen.add(posDeVerticeDestino);
        Collections.sort(adyacentesDeOrigen);
        if (posDeVerticeOrigen != posDeVerticeDestino){
            List<Integer> adyacenteDeDestino = listaDeAdyacencias.get(posDeVerticeDestino);
            adyacenteDeDestino.add(posDeVerticeOrigen);
            Collections.sort(adyacenteDeDestino);
        }
    }
    
    public void eliminarArista(T verticeOrigen, T verticeDestino)
                throws ExcepcionAristaNoExiste{
        if (!existeAdyacencia(verticeOrigen, verticeDestino)){
            throw new ExcepcionAristaNoExiste();
        }
        int posDeVerticeOrigen = getPosicionDeVertice(verticeOrigen);
        int posDeVerticeDestino = getPosicionDeVertice(verticeDestino);
        List<Integer> adyacenteDeOrigen = listaDeAdyacencias.get(posDeVerticeOrigen);
        adyacenteDeOrigen.remove((Integer) posDeVerticeDestino);
        if (posDeVerticeOrigen != posDeVerticeDestino){
            List<Integer> adyacenteDeDestino = listaDeAdyacencias.get(posDeVerticeDestino);
            adyacenteDeDestino.remove((Integer) posDeVerticeOrigen);
        }
        Collections.sort(adyacenteDeOrigen);
    }
    
    public int cantDeAristas(){
        int cant = 0;
        for (int i = 0 ; i < listaDeAdyacencias.size(); i++) {
            for (Integer j : listaDeAdyacencias.get(i)) {
                if (j >= i){
                    cant++;
                }
            }
        }
        return cant;
    }
    
    public void eliminarVertice(T unVertice){
        validarVertice(unVertice);
        int posDeVertice = getPosicionDeVertice(unVertice);
        
        for (List<Integer> adyacentes : listaDeAdyacencias) {
            adyacentes.remove((Integer) posDeVertice);
        }
        
        listaDeVertices.remove(posDeVertice);
        listaDeAdyacencias.remove(posDeVertice);
        
        for (List<Integer> adyacentes : listaDeAdyacencias) {
            for (int i = 0; i < adyacentes.size(); i++) {
                int valor = adyacentes.get(i);
                if (valor > posDeVertice) {
                    adyacentes.set(i, valor - 1);
                }
            Collections.sort(adyacentes);
            }
        }
    }
    
}