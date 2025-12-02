package grafos.pesados;
import grafos.excepciones.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Limber
 * @param <T>
 */
public class GrafoPesado <T extends Comparable<T>> {
    protected List<T> listaDeVertices;
    protected List<List<AdyacenteConPeso>> listaDeAdyacencias;
    protected static final int POS_DE_VERTICE_INVALIDO = -1;
    protected static final int NRO_DE_VERTICE_INVALIDO = -1;
    
    public GrafoPesado(){
        listaDeAdyacencias = new ArrayList<>();
        listaDeVertices = new ArrayList<>();
    }
    
    public GrafoPesado(Iterable<T> vertices){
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
    
    public Iterable<T> getAdyacentesDeVertice(T unVertice){
        validarVertice(unVertice);
        int posDelVertice = getPosicionDeVertice(unVertice);
        List<AdyacenteConPeso> adyacenteDelVertice = listaDeAdyacencias.get(posDelVertice);
        List<T> listaDeVerticesAdyacentes = new ArrayList<>();
        for(AdyacenteConPeso posDelAdyacente : adyacenteDelVertice){
            listaDeVerticesAdyacentes.add(
                    listaDeVertices.get(posDelAdyacente.getIndiceVertice()));
        }
        return listaDeVerticesAdyacentes;
    }
    
    protected Iterable<AdyacenteConPeso> listaDeAristas(int posDeVertice){
        return listaDeAdyacencias.get(posDeVertice);
    }
    
    public boolean existeAdyacencia(T verticeOrigen, T verticeDestino){
        validarVertice(verticeOrigen);
        validarVertice(verticeDestino);
        int posDelVeticeOrigen = getPosicionDeVertice(verticeOrigen);
        int posDelVeticeDestino = getPosicionDeVertice(verticeDestino);
        List<AdyacenteConPeso> adyacentesDeOrigen = listaDeAdyacencias.get(posDelVeticeOrigen);
        AdyacenteConPeso adyaceciaDestino = new AdyacenteConPeso(posDelVeticeDestino);
        return adyacentesDeOrigen.contains(adyaceciaDestino);
    }
    
    public int gradoDeVertice(T unVertice){
        validarVertice(unVertice);
        int posDelVertice = getPosicionDeVertice(unVertice);
        List<AdyacenteConPeso> adyacentesDelVertice = 
                listaDeAdyacencias.get(posDelVertice);
        return adyacentesDelVertice.size();
    }
    
    public T getVerticePorPosicion(int posDeVertice){
        if (posDeVertice < 0 || posDeVertice >= (listaDeVertices.size())){
            throw new IllegalArgumentException("La posicion de vertice indicada no es valida en su grafo");
        }
        return listaDeVertices.get(posDeVertice);
    }
    
    public void insertarArista(T verticeOrigen, T verticeDestino, double peso) throws ExcepcionAristaYaExiste{
        if (existeAdyacencia(verticeOrigen, verticeDestino)){
            throw new ExcepcionAristaYaExiste();
        }
        int posDeVerticeOrigen = getPosicionDeVertice(verticeOrigen);
        int posDeVerticeDestino = getPosicionDeVertice(verticeDestino);
        List<AdyacenteConPeso> adyacentesDeOrigen = 
                listaDeAdyacencias.get(posDeVerticeOrigen);
        adyacentesDeOrigen.add(new AdyacenteConPeso(posDeVerticeDestino, peso));
        Collections.sort(adyacentesDeOrigen);
        if (posDeVerticeOrigen != posDeVerticeDestino){
            List<AdyacenteConPeso> adyacenteDeDestino = 
                    listaDeAdyacencias.get(posDeVerticeDestino);
            adyacenteDeDestino.add(new AdyacenteConPeso(posDeVerticeOrigen, peso));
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
        List<AdyacenteConPeso> adyacenteDeOrigen = listaDeAdyacencias.get(posDeVerticeOrigen);
        adyacenteDeOrigen.remove(new AdyacenteConPeso(posDeVerticeDestino));
        if (posDeVerticeOrigen != posDeVerticeDestino){
            List<AdyacenteConPeso> adyacenteDeDestino = listaDeAdyacencias.get(posDeVerticeDestino);
            adyacenteDeDestino.remove(new AdyacenteConPeso(posDeVerticeOrigen));
        }
    }
    
    public int cantDeAristas(){
        int cant = 0;
        for (int i = 0 ; i < cantidadDeVertices(); i++) {
            for (AdyacenteConPeso j : listaDeAdyacencias.get(i)) {
                if (j.getIndiceVertice() >= i){
                    cant++;
                }
            }
        }
        return cant;
    }
    
    public void eliminarVertice(T unVertice){
        validarVertice(unVertice);
        int posDeVertice = getPosicionDeVertice(unVertice);
        
        for (List<AdyacenteConPeso> adyacentes : listaDeAdyacencias) {
            adyacentes.remove(new AdyacenteConPeso(posDeVertice));
        }
        
        listaDeVertices.remove(posDeVertice);
        listaDeAdyacencias.remove(posDeVertice);
        
        for (List<AdyacenteConPeso> adyacentes : listaDeAdyacencias) {
            for (int i = 0; i < adyacentes.size(); i++) {
                int valor = adyacentes.get(i).getIndiceVertice();
                if (valor > posDeVertice) {
                    adyacentes.set(i, new AdyacenteConPeso(valor - 1, adyacentes.get(i).getPeso()));
                }
            Collections.sort(adyacentes);
            }
        }
    }
    
    public double getPeso(T verticeOrigen, T verticeDestino){
        return getAdyacencia(verticeOrigen, verticeDestino).getPeso();
    }
    
    public void actualizarPeso(T verticeOrigen, T verticeDestino, double nuevoPeso){
        getAdyacencia(verticeOrigen, verticeDestino).setPeso(nuevoPeso);
    }

    public AdyacenteConPeso getAdyacencia(T verticeOrigen, T verticeDestino)
            throws ExcepcionAristaNoExiste {

        validarVertice(verticeOrigen);
        validarVertice(verticeDestino);

        if(!existeAdyacencia(verticeOrigen, verticeDestino)){
            throw new ExcepcionAristaNoExiste();
        }

        int posOrigen = getPosicionDeVertice(verticeOrigen);
        int posDestino = getPosicionDeVertice(verticeDestino);

        List<AdyacenteConPeso> adyacentes = listaDeAdyacencias.get(posOrigen);

        int index = adyacentes.indexOf(new AdyacenteConPeso(posDestino));
        return adyacentes.get(index);
    }
}