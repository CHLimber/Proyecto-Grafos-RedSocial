package arboles.adt;

import arboles.adt.*;
import arboles.excepciones.ExcepcionDatoNoExiste;
import arboles.excepciones.ExcepcionDatoYaExiste;
import com.sun.source.tree.BreakTree;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

/**
 * @author Limber
 * @param <T>
 */
public class Pruebas<T extends Comparable<T>>
        implements IArbolBusqueda<T> {

    protected NodoBinario<T> raiz;

    public Pruebas() {
    }

    @Override
    public void vaciar() {
        this.raiz = NodoBinario.nodoVacio();
    }

    @Override
    public boolean esArbolVacio() {
        return NodoBinario.esNodoVacio(this.raiz);
    }

    @Override
    public boolean contiene(T dato) {
        return this.buscar(dato) != null;
    }

    @Override
    public T buscar(T datoABuscar) {
        if (datoABuscar == null)
            throw new IllegalArgumentException("Dato a buscar invalido. No puede enviar nulo");
        
        if (!this.esArbolVacio()) {
            NodoBinario<T> nodoAux = this.raiz;
            do {
                T datoDelNodoAuxiliar = nodoAux.getDato();
                if (datoABuscar.compareTo(datoDelNodoAuxiliar) < 0) {
                    nodoAux = nodoAux.getHijoIzquierdo();
                } else if (datoABuscar.compareTo(datoDelNodoAuxiliar) > 0) {
                    nodoAux = nodoAux.getHijoDerecho();
                } else {
                    return datoDelNodoAuxiliar;
                }
            } while (!NodoBinario.esNodoVacio(nodoAux));
        }
        return null;
    }
    
    @Override
    public void insertar(T datoAInsertar) throws ExcepcionDatoYaExiste {
        if (datoAInsertar == null) {
            throw new IllegalArgumentException("Dato a insertar invalido. No puede enviar nulo");
        }
        if (esArbolVacio()){
            raiz.setDato(datoAInsertar);
            return;
        }
        NodoBinario<T> nodoAnterior = NodoBinario.nodoVacio();
        NodoBinario<T> nodoActual = raiz;
        while (!NodoBinario.esNodoVacio(nodoActual)) {            
            nodoAnterior = nodoActual;
            T datoActual = nodoActual.getDato();
            if (datoAInsertar.compareTo(datoActual) < 0) {
                nodoActual.getHijoIzquierdo();
            }
            if (datoAInsertar.compareTo(datoActual) > 0) {
                nodoActual.getHijoDerecho();
            }else{
                throw new ExcepcionDatoYaExiste();
            }
        }
        if (datoAInsertar.compareTo(nodoAnterior.getDato()) < 0){
            nodoAnterior.setHijoIzquierdo(new NodoBinario<>(datoAInsertar));
        }else{
            nodoAnterior.setHijoDerecho(new NodoBinario<>(datoAInsertar));
        }
    }

    @Override
    public void eliminar(T datoAEliminar) throws ExcepcionDatoNoExiste{
        if (datoAEliminar == null)
            throw new IllegalArgumentException("Dato a eliminar nulo");
        this.raiz = this.eliminar(this.raiz, datoAEliminar);
    }
    
    private NodoBinario<T> eliminar(NodoBinario<T> nodoEnTurno, T datoAEliminar)throws ExcepcionDatoNoExiste{
        if (NodoBinario.esNodoVacio(nodoEnTurno)) 
            throw new ExcepcionDatoNoExiste();
        
        if (datoAEliminar.compareTo(nodoEnTurno.getDato()) < 0) {
            NodoBinario<T> supuestoNuevoHijoIzq =
                    this.eliminar(nodoEnTurno.getHijoIzquierdo(), datoAEliminar);
            nodoEnTurno.setHijoIzquierdo(supuestoNuevoHijoIzq);
            return nodoEnTurno;
        } 
        
        if ( datoAEliminar.compareTo(nodoEnTurno.getDato()) > 0){
            NodoBinario<T> supuestoNuevoHijoDer =
                    this.eliminar(nodoEnTurno.getHijoDerecho(), datoAEliminar);
            nodoEnTurno.setHijoDerecho(supuestoNuevoHijoDer);
            return nodoEnTurno;
        }
        //Si llegamos aqui es por encontramos el nodo con el dato a eliminar
        
        //Caso 1
        if (nodoEnTurno.esHoja()) return NodoBinario.nodoVacio();
        
        //Caso 2
        if (!nodoEnTurno.esVacioHijoDerecho() && nodoEnTurno.esVacioHijoIzquierdo()){
            return nodoEnTurno.getHijoDerecho();
        }
        if (!nodoEnTurno.esVacioHijoIzquierdo() && nodoEnTurno.esVacioHijoDerecho() ){            
            return nodoEnTurno.getHijoIzquierdo();
        }        
        
        //Caso 3
        //T reemplazo = this.buscarSucecionInOrden(nodoEnTurno.getHijoDerecho());
        T reemplazo = this.valorMinimoDeUnNodo(nodoEnTurno.getHijoDerecho());
        NodoBinario supuestoNuevoHijoDerecho = this.eliminar(nodoEnTurno.getHijoDerecho(), reemplazo);
        
        nodoEnTurno.setHijoDerecho(supuestoNuevoHijoDerecho);
        nodoEnTurno.setDato(reemplazo);
        return nodoEnTurno;
    }
    //
    @Override
    public int size() {
        int contadoDeNodos = 0;

        if (!this.esArbolVacio()) {
            Queue<NodoBinario<T>> colaDeNodo = new LinkedList<>();
            colaDeNodo.offer(this.raiz);

            while (!colaDeNodo.isEmpty()) {
                NodoBinario<T> nodoenTurno = colaDeNodo.poll();
                contadoDeNodos ++;

                if (!nodoenTurno.esVacioHijoIzquierdo()) {
                    colaDeNodo.offer(nodoenTurno.getHijoDerecho());
                }
                if (!nodoenTurno.esVacioHijoDerecho()) {
                    colaDeNodo.offer(nodoenTurno.getHijoIzquierdo());
                }
            }
        }
        return contadoDeNodos;
    }
    
    @Override
    public int altura() {
        return altura(raiz);
    }

    protected int altura(NodoBinario<T> nodoEnTurno){
        if(NodoBinario.esNodoVacio(nodoEnTurno))
            return 0;
        
        int alturaXIzq = this.altura(nodoEnTurno.getHijoIzquierdo());
        int alturaXDer = this.altura(nodoEnTurno.getHijoDerecho());
        
        if (alturaXDer > alturaXIzq) return alturaXDer + 1;
        
        return alturaXIzq +1;
        
    }
    
    public int alturaIt(){
            int alturaDelArbol = 0;
        if (!this.esArbolVacio()) {
            Queue<NodoBinario<T>> colaDeNodo = new LinkedList<>();
            colaDeNodo.offer(this.raiz);

            while (!colaDeNodo.isEmpty()) {
                int cantNodos = colaDeNodo.size();
                
                for (int i = 0; i < cantNodos; i++) {
                    NodoBinario<T> nodoenTurno = colaDeNodo.poll();
                    
                    if (!nodoenTurno.esVacioHijoIzquierdo()) {
                        colaDeNodo.offer(nodoenTurno.getHijoIzquierdo());
                    }
                    if (!nodoenTurno.esVacioHijoDerecho()) {
                        colaDeNodo.offer(nodoenTurno.getHijoDerecho());
                    }
                }// Fin for (int i = 0; i < cantNodos; i++)
                alturaDelArbol++;
            } // Fin (!colaDeNodo.isEmpty())
        }
        return alturaDelArbol;
    }
    @Override
    
    public int nivel() {
        return 0;
    }

    @Override
    public List<T> recorridoEnInOrden() {
        List<T> listaRecorrido = new ArrayList<>();
        
        if (!this.esArbolVacio()) {
            Stack<NodoBinario<T>> pilaDeNodos = new Stack<>();
            NodoBinario<T> nodoActual = raiz;

            while (!pilaDeNodos.isEmpty() ||! NodoBinario.esNodoVacio(nodoActual)) {
                
                while (!NodoBinario.esNodoVacio(nodoActual)) {                    
                    pilaDeNodos.push(nodoActual);
                    nodoActual = nodoActual.getHijoIzquierdo();
                }
                nodoActual = pilaDeNodos.pop();
                listaRecorrido.add(nodoActual.getDato());
                nodoActual = nodoActual.getHijoDerecho();
                }
            } 
        return listaRecorrido;
    }

    //Principo
    private void meterEnPilaParaPostOrden(NodoBinario<T> nodoAux, Stack<NodoBinario<T>> pilaDeNodos) {
        while (!NodoBinario.esNodoVacio(nodoAux)) {
            pilaDeNodos.push(nodoAux);
            if (!nodoAux.esVacioHijoIzquierdo()) {
                nodoAux = nodoAux.getHijoIzquierdo();

            } else {
                nodoAux = nodoAux.getHijoDerecho();
            }
        } // fin while (NodoBinario.esNodoVacio(nodoAux))
    }

    @Override
    public List<T> recorridoPorNiveles() {
        List<T> recorrido = new ArrayList<>();

        if (!this.esArbolVacio()) {
            Queue<NodoBinario<T>> colaDeNodo = new LinkedList<>();
            colaDeNodo.offer(this.raiz);

            while (!colaDeNodo.isEmpty()) {
                NodoBinario<T> nodoenTurno = colaDeNodo.poll();
                recorrido.add(nodoenTurno.getDato());

                if (!nodoenTurno.esVacioHijoIzquierdo()) {
                    colaDeNodo.offer(nodoenTurno.getHijoIzquierdo());
                }
                if (!nodoenTurno.esVacioHijoDerecho()) {
                    colaDeNodo.offer(nodoenTurno.getHijoDerecho());
                }
            }
        }
        return recorrido;
    }

    @Override
    public List<T> recorridoEnPreOrden() {
        List<T> listaRecorrido = new ArrayList<>();

        if (!this.esArbolVacio()) {
            Stack<NodoBinario<T>> pilaDeNodos = new Stack<>();
            pilaDeNodos.push(this.raiz);

            while (!pilaDeNodos.isEmpty()) {
                NodoBinario<T> nodoEnTurno = pilaDeNodos.pop();
                listaRecorrido.add(nodoEnTurno.getDato());

                if (!nodoEnTurno.esVacioHijoDerecho()) {
                    pilaDeNodos.push(nodoEnTurno.getHijoDerecho());
                }

                if (!nodoEnTurno.esVacioHijoIzquierdo()) {
                    pilaDeNodos.push(nodoEnTurno.getHijoIzquierdo());
                }
            } 
        }
        return listaRecorrido;
    }

    @Override
    public List<T> recorridoEnPostOrden() {
        List<T> listaDeRecorrido = new ArrayList<>();

        Stack<NodoBinario<T>> pilaDeNodos = new Stack<>();
        NodoBinario<T> nodoAux = this.raiz;

        meterEnPilaParaPostOrden(nodoAux, pilaDeNodos);

        while (!pilaDeNodos.isEmpty()) {
            nodoAux = pilaDeNodos.pop();
            listaDeRecorrido.add(nodoAux.getDato());
            
            if (!pilaDeNodos.isEmpty()) {
                NodoBinario<T> nodoDeTope = pilaDeNodos.peek();
            
            if (!nodoDeTope.esVacioHijoDerecho() && nodoAux != nodoDeTope.getHijoDerecho()) {
                meterEnPilaParaPostOrden(nodoDeTope.getHijoDerecho(), pilaDeNodos);
                }
            }
        }// fin while (!pilaDeNodos.isEmpty())
        return listaDeRecorrido;
    }

    @Override
    public T maximo() {
        if (esArbolVacio()) return null;
        
        NodoBinario<T> nodoActual = this.raiz;
        NodoBinario<T> nodoAnterior = NodoBinario.nodoVacio();
        
        do {
            nodoAnterior = nodoActual;
            nodoActual =nodoActual.getHijoDerecho();
        } while (! NodoBinario.esNodoVacio(nodoActual));
        
        return nodoAnterior.getDato();
    }
    
    public T maximoRecursivo(){
        if (esArbolVacio()) return null;
        return valorMaximoDeUnNodo(raiz);
    }
    
    public T valorMaximoDeUnNodo(NodoBinario<T> nodoActual){
        if (NodoBinario.esNodoVacio(nodoActual.getHijoDerecho()))
            return nodoActual.getDato();
        else
            return valorMaximoDeUnNodo(nodoActual.getHijoDerecho());
    }

    @Override
    public T minimo() {
        if (esArbolVacio()) return null;
        
        NodoBinario<T> nodoActual = this.raiz;
        NodoBinario<T> nodoAnterior = NodoBinario.nodoVacio();
        
        while (! NodoBinario.esNodoVacio(nodoActual)) {
            nodoAnterior = nodoActual;
            nodoActual =nodoActual.getHijoIzquierdo();
        }
        
        return nodoAnterior.getDato();
    }
    
    public T minimoRecursivo(){
        if (esArbolVacio()) return null;
        return valorMinimoDeUnNodo(raiz);
    }
    
    private T valorMinimoDeUnNodo(NodoBinario<T> nodoActual){
        if (NodoBinario.esNodoVacio(nodoActual.getHijoIzquierdo()))
            return nodoActual.getDato();
        else
            return valorMinimoDeUnNodo(nodoActual.getHijoIzquierdo());
    }
    
    public List<T> recorridoEnPreOrdenRecursivo(){
        List <T> listaDeRecorrido = new LinkedList<>();
        auxReccoridoEnPreOrdenRecursivo(listaDeRecorrido, raiz);
        return listaDeRecorrido;
    }
    
    public void auxReccoridoEnPreOrdenRecursivo(List<T> listaDeRecorrido,NodoBinario<T> nodo){
        if (NodoBinario.esNodoVacio(nodo)){
            return;
        }
        listaDeRecorrido.add(nodo.getDato());
        auxReccoridoEnPreOrdenRecursivo(listaDeRecorrido,raiz.getHijoIzquierdo());
        auxReccoridoEnPreOrdenRecursivo(listaDeRecorrido,raiz.getHijoDerecho());
    }
    
    public List<T> recorridoEnPostOrdenRecursivo(){
        List <T> listaDeRecorrido = new LinkedList<>();
        recorridoPostOrdenRecursivo(raiz, listaDeRecorrido);
        return listaDeRecorrido;
    }
    
    private void recorridoPostOrdenRecursivo(NodoBinario<T> nodo, List<T> lista){
        if (NodoBinario.esNodoVacio(nodo)) 
            return ;
        
        recorridoPostOrdenRecursivo(nodo.getHijoIzquierdo(), lista);
        recorridoPostOrdenRecursivo(nodo.getHijoDerecho(), lista);
        lista.add(nodo.getDato());
    }
   
    public List<T> recorridoEnInOrdenRecursivo(){
        List <T> listaDeRecorrido = new ArrayList<>();
        recorridoInordenRecursivo(listaDeRecorrido, raiz );
        return listaDeRecorrido;
    }
    
    public void recorridoInordenRecursivo(List<T> listaDeRecorrido, NodoBinario<T> nodo){
        if (NodoBinario.esNodoVacio(nodo)) 
            return;
        
        recorridoInordenRecursivo(listaDeRecorrido, nodo.getHijoIzquierdo());
        listaDeRecorrido.add(nodo.getDato());
        recorridoInordenRecursivo(listaDeRecorrido, nodo.getHijoDerecho());
    }

    public void insertarRecursivo(T datoAInsertar)throws ExcepcionDatoYaExiste{
        if (datoAInsertar == null)
            throw new IllegalArgumentException("Dato a insertar invalido. No puede enviar nulo");
        raiz = auxInsertarRecursivo(raiz,datoAInsertar);
    }
    
    public NodoBinario<T> auxInsertarRecursivo(NodoBinario<T> nodoActual, T datoAinsertar )throws ExcepcionDatoYaExiste{
        if (NodoBinario.esNodoVacio(nodoActual)) 
            return new NodoBinario<>(datoAinsertar);
        
        if (datoAinsertar.compareTo(nodoActual.getDato()) < 0){
                nodoActual.setHijoIzquierdo(auxInsertarRecursivo(nodoActual.getHijoIzquierdo(),
                        datoAinsertar));
        } else if (datoAinsertar.compareTo(nodoActual.getDato()) > 0){
                nodoActual.setHijoDerecho(auxInsertarRecursivo(nodoActual.getHijoDerecho(), 
                        datoAinsertar));
        } else{
            throw new ExcepcionDatoYaExiste();
        }
        return nodoActual;
    }
    
    public NodoBinario<T> buscarRecursivo(T datoABuscar){
        if (datoABuscar == null)
            throw new IllegalArgumentException("Dato a buscar invalido. No puede enviar nulo");
        
        return auxBuscarRecursivo(raiz, datoABuscar);
    }
    
    public NodoBinario<T> auxBuscarRecursivo(NodoBinario<T> nodo, T datoAbuscar){
        if (NodoBinario.esNodoVacio(nodo)) 
            return NodoBinario.nodoVacio() ;
        
        if ( datoAbuscar.compareTo(nodo.getDato()) < 0) {
            return auxBuscarRecursivo(nodo.getHijoIzquierdo(), datoAbuscar);
        } else if ( datoAbuscar.compareTo(nodo.getDato()) > 0){
            return auxBuscarRecursivo(nodo.getHijoDerecho(), datoAbuscar);
        }else{
            return nodo;
        }         
    }

    public Queue<String> recorridoPorNiverConNulls() {
        Queue<String> result = new LinkedList<>();
        
        if (this.esArbolVacio()) {
            return result;
        }
        
        Queue<NodoBinario> colaDeNodos = new LinkedList<>();
        colaDeNodos.offer(raiz);
        
        // Seguimos mientras tengamos nodos no nulos por procesar
        while (!colaDeNodos.isEmpty()) {
            boolean hasNonNullChild = false;
            int levelSize = colaDeNodos.size();
            
            // Procesamos todos los nodos del nivel actual
            for (int i = 0; i < levelSize; i++) {
                NodoBinario current = colaDeNodos.poll();
                
                if (current == null) {
                    result.add("nul");
                    // Agregamos dos nulos para los hijos de un nodo nulo
                    colaDeNodos.offer(null);
                    colaDeNodos.offer(null);
                } else {
                    result.add(String.valueOf(current.getDato()));
                    colaDeNodos.offer(current.getHijoIzquierdo());
                    colaDeNodos.offer(current.getHijoDerecho());
                    
                    // Verificamos si hay hijos no nulos
                    if (!NodoBinario.esNodoVacio(current.getHijoIzquierdo())|| 
                            !NodoBinario.esNodoVacio(current.getHijoDerecho())) {
                        hasNonNullChild = true;
                    }
                }
            }
            
            // Si no hay más hijos no nulos, terminamos
            if (!hasNonNullChild) {
                break;
            }
        }
        
        return result;
    }
    
    //Metodo para retornar cuantos hojas hay en el arbol
    public int contarHojas(){
        int contador = 0;
        if (!esArbolVacio()){
            Stack<NodoBinario<T>> pilaDeNodos = new Stack<>();
            NodoBinario<T> nodoActual = raiz;

            while (!pilaDeNodos.isEmpty() ||! NodoBinario.esNodoVacio(nodoActual)) {
                
                while (!NodoBinario.esNodoVacio(nodoActual)) {                    
                    pilaDeNodos.push(nodoActual);
                    nodoActual = nodoActual.getHijoIzquierdo();
                }
                nodoActual = pilaDeNodos.pop();
                if (nodoActual.esVacioHijoDerecho() && nodoActual.esVacioHijoIzquierdo()){
                    contador ++;
                }
                nodoActual = nodoActual.getHijoDerecho();
            }
        }     
        return contador;
    }

    public int contarHojasRecursivo(){
        int contador = 0;
        return contador + contarHojasRecursivo(raiz, contador);
    }
    
    public int contarHojasRecursivo(NodoBinario<T> nodoActual, int contador) {
        if (nodoActual.esHoja()){
            return contador++;
        }
        contarHojasRecursivo(nodoActual.getHijoIzquierdo(), contador);
        contarHojasRecursivo(nodoActual.getHijoDerecho(), contador);
        return contador;
    }
    public int contarNoHojasRecursivo(){
        int contador = 0;
        return contador + contarHojasRecursivo(raiz, contador);
    }
    
    public int contarNoHojasRecursivo(NodoBinario<T> nodoActual, int contador) {
        if (!nodoActual.esHoja()){
            return contador++;
        }
        contarHojasRecursivo(nodoActual.getHijoIzquierdo(), contador);
        contarHojasRecursivo(nodoActual.getHijoDerecho(), contador);
        return contador;
    }
    
    public int alturaRecursivo(){
        return alturaRecursivo(raiz);
    }
    public int alturaRecursivo(NodoBinario nodoActual){
        if (NodoBinario.esNodoVacio(nodoActual))
            return 0;
        int alturaIzq = alturaRecursivo(nodoActual.getHijoIzquierdo());
        int alturaDer = alturaRecursivo(nodoActual.getHijoDerecho());
        return 1 + Math.max(alturaDer, alturaIzq);
    }
    
    public int alturaMinimaRecursivo(){
        return alturaMinimaRecursivo(raiz);
    }
    public int alturaMinimaRecursivo(NodoBinario nodoActual){
        if (NodoBinario.esNodoVacio(nodoActual))
            return 0;
        int alturaIzq = alturaRecursivo(nodoActual.getHijoIzquierdo());
        int alturaDer = alturaRecursivo(nodoActual.getHijoDerecho());
        return 1 + Math.min(alturaDer, alturaIzq);
    }
    
    public int cantNodos(){
        return cantNodos(raiz);
    }
    
    public int cantNodos(NodoBinario<T> nodoActual){
        if (NodoBinario.esNodoVacio(nodoActual))
            return 0;
        int valorA = cantNodos(nodoActual.getHijoDerecho());
        int valorB = cantNodos(nodoActual.getHijoIzquierdo());
        return 1 + valorA + valorB;
    }
    
    public List<T> nodosPorNivel(int nivel){
        List<T> nodos = new ArrayList<>();
        nodosPorNivel(nodos, raiz, nivel);
        return nodos;
    }
    
    public void nodosPorNivel(List<T> nodos, NodoBinario<T> nodoActual, int nivel){
        if(NodoBinario.esNodoVacio(nodoActual)) return;
        
        if (nivel == 1){
            nodos.add(nodoActual.getDato());
            return;
        }
        nodosPorNivel(nodos, nodoActual.getHijoIzquierdo(), nivel - 1);
        nodosPorNivel(nodos, nodoActual.getHijoDerecho(), nivel - 1);
    }
    
    public boolean arbolLleno(){
        return cantNodos() == ((Math.pow(2, altura())) -1);
    }
    
    public T parienteEnComun(T valor1, T valor2){
        if (!contiene(valor2) || !contiene(valor1))
            return null;
        return parienteEnComun(raiz,valor1, valor2);
    }
    
    public T parienteEnComun(NodoBinario<T> nodoActual,T valor1, T valor2){
        if (NodoBinario.esNodoVacio(nodoActual)){
            return null;
        }
        
        int val1 = valor1.compareTo(nodoActual.getDato());
        int val2 = valor2.compareTo(nodoActual.getDato());
        
        if (val1 < 0 && val2 < 0){
            return parienteEnComun(nodoActual.getHijoIzquierdo(), valor1, valor2);
        }
        
        if (val1 < 0 && val2 < 0){
            return parienteEnComun(nodoActual.getHijoDerecho(), valor1, valor2);
        }
        
        return nodoActual.getDato();
    }

    public int nivelNodo(T valorNodo){
        return nivelNodo(raiz, valorNodo, 1);
    }
    
    public int nivelNodo(NodoBinario<T> nodoActual,T valorNodo, int nivel){
        if (NodoBinario.esNodoVacio(nodoActual))
            return -1;
        if(valorNodo.compareTo(nodoActual.getDato()) < 0){
            return nivelNodo(nodoActual.getHijoIzquierdo(), valorNodo, nivel + 1);
        }
        if(valorNodo.compareTo(nodoActual.getDato()) > 0){
            return nivelNodo(nodoActual.getHijoDerecho(), valorNodo, nivel + 1);
        }
        
        return nivel;
    }
}