package grafos.nopesados;

import grafos.excepciones.ExcepcionAristaNoExiste;
import grafos.excepciones.ExcepcionAristaYaExiste;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Limber
 * @param <T>
 */
public class DiGrafo<T extends Comparable<T>> extends Grafo<T>{
    public DiGrafo(){
        super();
    }
    
    public DiGrafo(Iterable<T> vertices){
        super(vertices);
    }
    
    @Override
    public void insertarArista(T verticeOrigen, T verticeDestino) throws ExcepcionAristaYaExiste{
        if (existeAdyacencia(verticeOrigen, verticeDestino)){
            throw new ExcepcionAristaYaExiste();
        }
        int posDeVerticeOrigen = getPosicionDeVertice(verticeOrigen);
        int posDeVerticeDestino = getPosicionDeVertice(verticeDestino);
        List<Integer> adyacentesDeOrigen = listaDeAdyacencias.get(posDeVerticeOrigen);
        adyacentesDeOrigen.add(posDeVerticeDestino);
        Collections.sort(adyacentesDeOrigen);
    }
    
    @Override
    public void eliminarArista(T verticeOrigen, T verticeDestino)
                throws ExcepcionAristaNoExiste{
        if (!existeAdyacencia(verticeOrigen, verticeDestino)){
            throw new ExcepcionAristaNoExiste();
        }
        int posDeVerticeOrigen = getPosicionDeVertice(verticeOrigen);
        int posDeVerticeDestino = getPosicionDeVertice(verticeDestino);
        List<Integer> adyacenteDeOrigen = listaDeAdyacencias.get(posDeVerticeOrigen);
        adyacenteDeOrigen.remove((Integer) posDeVerticeDestino);
    }
    
    @Override
    public void eliminarVertice(T unVertice){
        super.eliminarVertice(unVertice);
    }
    
    @Override
    public int cantDeAristas(){
        int cant = 0;
        for(List<Integer> adyacentes : listaDeAdyacencias){
            cant += adyacentes.size();
        }
        return cant;
    }
    
    @Override
    public int cantidadDeVertices(){
        return super.cantidadDeVertices();
    }
    
    
    public int gradoDeEntradaDelVertice(T unVertice){
        validarVertice(unVertice);
        int posDelVertice = getPosicionDeVertice(unVertice);
        int contador = 0;
        for (List<Integer> adyacentes : listaDeAdyacencias) {
            if (adyacentes.contains(posDelVertice)) {
                contador++;
            }
        }
        return contador;
    }
    
    public int gradoDeSalidaDelVertice(T unVertice){
        return super.gradoDeVertice(unVertice);
    }
}
