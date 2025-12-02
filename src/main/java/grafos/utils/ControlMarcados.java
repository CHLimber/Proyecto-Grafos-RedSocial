package grafos.utils;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Limber
 */
public class ControlMarcados {
    private List<Boolean> marcados;
    
    public ControlMarcados(int nroDeVertices){
        if (nroDeVertices <= 0){
            throw new IllegalArgumentException("Cantidad de vertices invalido");
        }
        
        marcados = new ArrayList<>();
        for (int i = 0 ; i < nroDeVertices ; i ++){
            marcados.add(Boolean.FALSE);
        }
    }
    
    public void marcarTodosLosVertices(){
        for (int i = 0 ; i < marcados.size() ; i ++){
            marcarVertice(i);
        }
    }
    
    public boolean estanTodosLosVerticesMarcados(){
        return !marcados.contains(Boolean.FALSE);
    }
    
    public void desarcarVertice(int posDeVertice){
        //La posicion del vertice es valida
        marcados.set(posDeVertice, Boolean.FALSE);
    }
    
    public void marcarVertice(int posDeVertice){
        //La posicion del vertice es valida
        marcados.set(posDeVertice, Boolean.TRUE);
    }
    
    public boolean estaVerticeMarcado(int posVertice){
        return marcados.get(posVertice);
    }
    
    public int verticeNoMarcado(){
        return marcados.indexOf(false);
    }
}