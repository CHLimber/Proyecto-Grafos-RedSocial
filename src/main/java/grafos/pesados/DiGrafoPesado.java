package grafos.pesados;

import grafos.nopesados.*;
import grafos.excepciones.ExcepcionAristaNoExiste;
import grafos.excepciones.ExcepcionAristaYaExiste;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Limber
 * @param <T>
 */
public class DiGrafoPesado<T extends Comparable<T>> extends GrafoPesado<T>{
    public DiGrafoPesado(){
        super();
    }
    
    public DiGrafoPesado(Iterable<T> vertices){
        super(vertices);
    }
    
    @Override
    public void insertarArista(T verticeOrigen, T verticeDestino, double peso) throws ExcepcionAristaYaExiste{
        if (existeAdyacencia(verticeOrigen, verticeDestino)){
            throw new ExcepcionAristaYaExiste();
        }
        int posDeVerticeOrigen = getPosicionDeVertice(verticeOrigen);
        int posDeVerticeDestino = getPosicionDeVertice(verticeDestino);
        List<AdyacenteConPeso> adyacentesDeOrigen = listaDeAdyacencias.get(posDeVerticeOrigen);
        adyacentesDeOrigen.add(new AdyacenteConPeso(posDeVerticeDestino, peso));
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
        List<AdyacenteConPeso> adyacenteDeOrigen = listaDeAdyacencias.get(posDeVerticeOrigen);
        adyacenteDeOrigen.remove(new AdyacenteConPeso(posDeVerticeDestino));
    }
    
    @Override
    public void eliminarVertice(T unVertice){
        super.eliminarVertice(unVertice);
    }
    
    @Override
    public int cantDeAristas(){
        int cant = 0;
        for(List<AdyacenteConPeso> adyacentes : listaDeAdyacencias){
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
        for (List<AdyacenteConPeso> adyacentes : listaDeAdyacencias) {
            if (adyacentes.contains(new AdyacenteConPeso(posDelVertice))) {
                contador++;
            }
        }
        return contador;
    }
    
    @Override
    public double getPeso(T verticeOrigen,T verticeDestino){
        return super.getPeso(verticeOrigen, verticeDestino);
    }
    
    public int gradoDeSalidaDelVertice(T unVertice){
        return super.gradoDeVertice(unVertice);
    }
}
