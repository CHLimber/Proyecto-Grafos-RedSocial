package arboles.adt;

import arboles.adt.*;
import arboles.excepciones.ExcepcionDatoNoExiste;
import arboles.excepciones.ExcepcionDatoYaExiste;
import arboles.excepciones.ExcepcionOrdenInvalido;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;

import java.util.List;
import java.util.Queue;

/**
 * @author Limber
 * @param <T>
 */
public class ArbolMVias<T extends Comparable<T>> 
    implements IArbolBusqueda<T>{

    protected static final int ORDEN_MINIMO = 3;
    protected static final int POSICION_INVALIDA = -1;

    protected NodoMVias<T> raiz;
    protected int orden;

    public ArbolMVias() {
        orden = ORDEN_MINIMO;
    }
//Para un arbol M vias de Busqueda implentetar un metodo que retorne 
//cuantas hojas hay en el arbol
    
    public int nroDeHojas(){
        return nroDeHojas(raiz);
    }
    
    public int nroDeHojas(NodoMVias<T> nodoEnTurno){
        if(NodoMVias.esNodoVacio(nodoEnTurno)){
            return 0;
        }
        int cantidadHojas = 0;
        for (int i = 0; i <= nodoEnTurno.nroDeDatosNoVacios(); i++) {
            if(nodoEnTurno.getHijo(i).esHoja()){
                cantidadHojas++;
            }
            cantidadHojas += nroDeHojas(nodoEnTurno.getHijo(i));    
        }
        return cantidadHojas;
    }
    /// Cantidad de Hojas en N nivel
    
    public int cantidadHojasNivel(int nivel){
        if(altura() <= nivel){
            return cantidadHojasNivel(raiz, nivel);
        }
        return -1;
    }
    
    public int cantidadHojasNivel(NodoMVias<T> nodoEnTurno, int nivel){
        if (NodoMVias.esNodoVacio(nodoEnTurno)){
            return 0;
        }
        int cantidadHojas = 0;
        
        if (nivel == 0){
            for (int i = 0; i <= nodoEnTurno.nroDeDatosNoVacios(); i++) {
                if(!nodoEnTurno.esHijoVacio(i) && nodoEnTurno.getHijo(i).esHoja()){
                    cantidadHojas++;
                }
            }
        }else{
            for (int i = 0; i <= nodoEnTurno.nroDeDatosNoVacios(); i++) {
                if(!nodoEnTurno.esHijoVacio(i)){
                    cantidadHojasNivel(nodoEnTurno.getHijo(i), nivel - 1);
                }
            }
        }
        
        
        return cantidadHojas;
    }
    
    
    public ArbolMVias(int orden) throws ExcepcionOrdenInvalido{  
        if (orden < ORDEN_MINIMO){
            throw new ExcepcionOrdenInvalido();
        }
        this.orden = orden;
    }
        
    @Override
    public void insertar(T datoAInsertar) throws ExcepcionDatoYaExiste {
        if (datoAInsertar == null) {
            throw new IllegalArgumentException("Dato a insertar invalido. No puede enviar nulo");
        }
        if (this.esArbolVacio()) {
            this.raiz = new NodoMVias<>(this.orden,datoAInsertar);
            return;
        }
        NodoMVias<T> nodoEnturno = raiz;
        
        do {            
            int posicionDeDato = this.buscarPosicionDeDatoEnNodo(nodoEnturno,datoAInsertar);
            
            if (posicionDeDato != POSICION_INVALIDA){
                throw new ExcepcionDatoYaExiste();
            }
            if (nodoEnturno.esHoja()){
                if (nodoEnturno.estanDatosLllenos()){ //ho hay espacios
                    int posicionPorDondeBajar = posicionPorDondeBajar(nodoEnturno, datoAInsertar);
                    
                    NodoMVias<T> nodoNuevo = new NodoMVias<>(this.orden, datoAInsertar);
                    nodoEnturno.setHijo(posicionPorDondeBajar, nodoNuevo);
                 }else{//si hay espacio
                    this.insertarDatoOrdenado(nodoEnturno, datoAInsertar);
                }
                nodoEnturno = NodoMVias.nodoVacio();
            } else{ //no es hoja
                int posicionPorDondeBajar = posicionPorDondeBajar(nodoEnturno, datoAInsertar);
                
                if (nodoEnturno.esHijoVacio(posicionPorDondeBajar)){
                    NodoMVias<T> nodoNuevo = new NodoMVias<>(this.orden, datoAInsertar);
                    nodoEnturno.setHijo(posicionPorDondeBajar, nodoNuevo);
                    nodoEnturno = NodoMVias.nodoVacio();
                }
                else{
                    nodoEnturno = nodoEnturno.getHijo(posicionPorDondeBajar);
                }
            }
        } while (!NodoMVias.esNodoVacio(nodoEnturno));
    }
    
    public void insertarR(T datoAInsertar)throws ExcepcionDatoYaExiste {
        if (datoAInsertar == null)
            throw new IllegalArgumentException("Dato a insertar invalido. No puede enviar nulo");
        raiz = insertarR(raiz,datoAInsertar);
    }
    
    public NodoMVias<T> insertarR(NodoMVias<T> nodoActual, T datoAInsertar) throws ExcepcionDatoYaExiste{
        
        if(NodoMVias.esNodoVacio(nodoActual)){
            return new NodoMVias<>(this.orden,datoAInsertar);
        }
        
        if (buscarPosicionDeDatoEnNodo(nodoActual,datoAInsertar) != POSICION_INVALIDA){
            throw new ExcepcionDatoYaExiste();
        }
        
        if(!nodoActual.estanDatosLllenos()){
            insertarDatoOrdenado(nodoActual, datoAInsertar);
            return nodoActual;
        }
        
        int pos = posicionPorDondeBajar(nodoActual, datoAInsertar);
        
        NodoMVias<T> nodoInsertado = insertarR(nodoActual.getHijo(pos), datoAInsertar);
        nodoActual.setHijo(pos, nodoInsertado);
        
        return nodoActual;
    }
   
    protected int buscarPosicionDeDatoEnNodo(NodoMVias<T> nodoEnTurno, T datoAInsertar){
        for (int i = 0; i < nodoEnTurno.nroDeDatosNoVacios(); i++) {
            T datoEnTurno = nodoEnTurno.getDato(i);
            if (datoAInsertar.compareTo(datoEnTurno) == 0) return i;
        }// fin del for
        return POSICION_INVALIDA;
    }
    
    protected void insertarDatoOrdenado(NodoMVias<T> nodoEnturno, T valorAInsertar){
        int posicion = nodoEnturno.nroDeDatosNoVacios()- 1;
        while (posicion >= 0 && valorAInsertar.compareTo(nodoEnturno.getDato(posicion)) < 0) {
            nodoEnturno.setDato(posicion + 1, nodoEnturno.getDato(posicion));
            posicion--;
        }
        nodoEnturno.setDato(posicion + 1, valorAInsertar);
    }
    
    protected int posicionPorDondeBajar(NodoMVias<T> nodoEnTurno, T datoAInsertar){
        for (int i = 0; i < nodoEnTurno.nroDeDatosNoVacios(); i++) {
            if (datoAInsertar.compareTo(nodoEnTurno.getDato(i)) < 0){
                return i;
            }
        }
        return nodoEnTurno.nroDeDatosNoVacios();
    }
    
    @Override
    public void eliminar(T datoAEliminar) throws ExcepcionDatoNoExiste {
        if(datoAEliminar == null){
            throw new IllegalArgumentException("No se puede buscar un dato null");
        }
        raiz = eliminar(raiz,datoAEliminar);
    }
    
    public NodoMVias<T> eliminar(NodoMVias<T> nodoEnTurno, T datoAElimnar) throws ExcepcionDatoNoExiste{
        if (NodoMVias.esNodoVacio(nodoEnTurno)){
            throw new ExcepcionDatoNoExiste("El dato no se encontro");
        }
        int posicionDeDatoAEliminar = buscarPosicionDeDatoEnNodo(nodoEnTurno, datoAElimnar);
        if (posicionDeDatoAEliminar == POSICION_INVALIDA){
            int posicionPorDondeBajar = posicionPorDondeBajar(nodoEnTurno, datoAElimnar);
            NodoMVias<T> supuestoAEliminar = 
                    eliminar(nodoEnTurno.getHijo(posicionPorDondeBajar), datoAElimnar);
            nodoEnTurno.setHijo(posicionPorDondeBajar, supuestoAEliminar);
            return nodoEnTurno;
        }else{
            if(nodoEnTurno.esHoja()){
                eliminarDatoDePosicion(nodoEnTurno,datoAElimnar); //Protegido
                if(nodoEnTurno.nroDeDatosNoVacios() == 0){
                    return NodoMVias.nodoVacio();
                }
                return nodoEnTurno;
            }else{
                T datoARemplazar;
                if(existeHijoDespuesDePosicion(nodoEnTurno, posicionDeDatoAEliminar)){
                    datoARemplazar = buscarSucesorInorden(nodoEnTurno,posicionDeDatoAEliminar);
                }else{
                    datoARemplazar = buscarPredecesorInorden(nodoEnTurno,posicionDeDatoAEliminar); 
                }
                NodoMVias<T> supuestoAEliminar = eliminar(nodoEnTurno, datoARemplazar);
                nodoEnTurno.setHijo(posicionDeDatoAEliminar, supuestoAEliminar);
                return nodoEnTurno;
            }
        }
    }
//VERIFICAR
    
    public T buscarSucesorInorden(NodoMVias<T> nodoEnturno, int posicionDeDatoAEliminar){
        NodoMVias<T> nodo = nodoEnturno.getHijo(posicionDeDatoAEliminar + 1);
        while (!nodo.esHoja()) {            
            nodo = nodo.getHijo(0);
        }
        return nodo.getDato(0);
    }
    
    public T buscarPredecesorInorden(NodoMVias<T> nodoEnturno, int posicionDeDatoAEliminar){
        NodoMVias<T> nodo = nodoEnturno.getHijo(posicionDeDatoAEliminar);
        while (!nodo.esHoja()) {            
            nodo = nodo.getHijo(nodo.nroDeDatosNoVacios());
        }
        return nodo.getDato(nodo.nroDeDatosNoVacios() - 1);
    }
    
    public boolean existeHijoDespuesDePosicion(NodoMVias<T> nodoenTurno, int posicionDeDatoAEliminar){
        while (posicionDeDatoAEliminar <= nodoenTurno.nroDeDatosNoVacios() -1) {            
            if(nodoenTurno.esHijoVacio(posicionDeDatoAEliminar)){
                return true;
            }
            posicionDeDatoAEliminar++;
        }
        return false;
    }
    
    protected void eliminarDatoDePosicion(NodoMVias<T> nodoEnTurno, T datoAEliminar){
        int pos = buscarPosicionDeDatoEnNodo(nodoEnTurno, datoAEliminar);
        while(pos < nodoEnTurno.nroDeDatosNoVacios() -1){
            nodoEnTurno.setDato(pos, nodoEnTurno.getDato(pos + 1));
            pos ++;
        }
        nodoEnTurno.setDato(nodoEnTurno.nroDeDatosNoVacios() -1, null);
    }
    
    protected void eliminarDatoDePosicion(NodoMVias<T> nodoEnTurno, int posAEliminar){
        while(posAEliminar < nodoEnTurno.nroDeDatosNoVacios() -1){
            nodoEnTurno.setDato(posAEliminar, nodoEnTurno.getDato(posAEliminar + 1));
            posAEliminar ++;
        }
        nodoEnTurno.setDato(nodoEnTurno.nroDeDatosNoVacios() -1, null);
    }
    @Override
    public T buscar(T datoABuscar) {
        if (datoABuscar == null) {
            throw new IllegalArgumentException("Dato a insertar invalido. No puede enviar nulo");
        }
        NodoMVias<T> nodoEnturno = raiz;
        while (!NodoMVias.esNodoVacio(nodoEnturno)){            
            int posicionDeDato = this.buscarPosicionDeDatoEnNodo(nodoEnturno,datoABuscar);
            if (posicionDeDato != POSICION_INVALIDA){
                return nodoEnturno.getDato(posicionDeDato);
            }
            if (nodoEnturno.esHoja()){
                nodoEnturno = NodoMVias.nodoVacio();
            }else{
                int dondeBajar = posicionPorDondeBajar(nodoEnturno, datoABuscar);
                nodoEnturno = nodoEnturno.getHijo(dondeBajar);
            }
        }
        return null;
    }
    
    public T buscarR(T datoABuscar){
        if (datoABuscar == null) {
            throw new IllegalArgumentException("Dato a insertar invalido. No puede enviar nulo");
        }
        return (T) buscarR(raiz, datoABuscar);
    }
    
    private T buscarR(NodoMVias<T> nodoEnTurno, T datoABuscar){
        if (NodoMVias.esNodoVacio(nodoEnTurno)){
            return null;
        }
        int posicionDeDato = this.buscarPosicionDeDatoEnNodo(nodoEnTurno,datoABuscar);
        if (posicionDeDato != POSICION_INVALIDA){
            return nodoEnTurno.getDato(posicionDeDato);
        }
        if (!nodoEnTurno.esHoja()){
            int dondeBajar = this.posicionPorDondeBajar(nodoEnTurno, datoABuscar);
            return buscarR(nodoEnTurno.getHijo(dondeBajar),datoABuscar);
        }
        return null;
    }

    @Override
    public boolean contiene(T dato) {
        return this.buscar(dato) != null;
    }

    @Override
    public int size() {
        return size(raiz);
    }
    
    public int size(NodoMVias<T> nodoActual){
        if (NodoMVias.esNodoVacio(nodoActual)){
            return 0;
        }
        int cantidad  = 1; //Nodo actual
        for (int i = 0; i <= nodoActual.nroDeDatosNoVacios(); i++) {
                cantidad += size(nodoActual.getHijo(i));
        }        
        return cantidad;
    }
    
    public int cantidadDeDatos(){
        return cantidadDeDatos(raiz);
    }
    
    public int cantidadDeDatos(NodoMVias<T> nodoActual){
        if(NodoMVias.esNodoVacio(nodoActual)){
            return 0;
        }
        int cantidad = nodoActual.nroDeDatosNoVacios();
        for (int i = 0; i < nodoActual.nroDeDatosNoVacios(); i++) {
                cantidad += cantidadDeDatos(nodoActual.getHijo(i));
        }
        cantidad += cantidadDeDatos(nodoActual.getHijo(nodoActual.nroDeDatosNoVacios()));
        return cantidad;
    }

    @Override
    public int altura() {
        return altura(raiz);
    }
    
    public int altura(NodoMVias<T> nodoActual){
        if (NodoMVias.esNodoVacio(nodoActual)) {
            return 0;
        }
        
        List<Integer> enteros = new ArrayList<>();
        for (int i = 0; i < nodoActual.nroDeDatosNoVacios(); i++) {
            enteros.add(altura(nodoActual.getHijo(i)));
        }
        enteros.add(altura(nodoActual.getHijo(nodoActual.nroDeDatosNoVacios())));
        
        return Collections.max(enteros) + 1;
    }
    
    public int alturaIA(NodoMVias<T> nodoActual){
        if (NodoMVias.esNodoVacio(nodoActual)) {
            return 0;
        }

        int alturaMayor = 0;
        for (int i = 0; i <= nodoActual.nroDeDatosNoVacios(); i++) {
            if (!nodoActual.esHijoVacio(i)) {
                int alturaHijo = altura(nodoActual.getHijo(i));
                if (alturaHijo > alturaMayor) {
                    alturaMayor = alturaHijo;
                }
            }
        }
        return alturaMayor + 1;
    }
    

    @Override
    public void vaciar() {
        this.raiz = NodoMVias.nodoVacio();
    }

    @Override
    public boolean esArbolVacio() {
        return NodoMVias.esNodoVacio(raiz);
    }

    @Override
    public int nivel() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<T> recorridoEnInOrden() {
        List<T> listaDelRecorrido = new ArrayList<>();
        recorridoEnInOrden(raiz, listaDelRecorrido);
        return listaDelRecorrido;
    }

    public void recorridoEnInOrden(NodoMVias<T> nodoEnTurno, List<T> listaDelRecorrido){
        if(NodoMVias.esNodoVacio(nodoEnTurno)){
            return;
        }
        for (int i = 0 ;i < nodoEnTurno.nroDeDatosNoVacios(); i++){
            this.recorridoEnInOrden(nodoEnTurno.getHijo(i), listaDelRecorrido);
            listaDelRecorrido.add(nodoEnTurno.getDato(i));
        }
        this.recorridoEnInOrden(nodoEnTurno.getHijo(nodoEnTurno.nroDeDatosNoVacios()), listaDelRecorrido);
    }

    @Override
    public List<T> recorridoEnPreOrden() {
        List<T> listaDelRecorrido = new ArrayList<>();
        recorridoEnPreOrden(raiz, listaDelRecorrido);
        return listaDelRecorrido;
    }
    
    public void recorridoEnPreOrden(NodoMVias<T> nodoEnTurno, List<T> listaDelRecorrido){
        if(NodoMVias.esNodoVacio(nodoEnTurno)){
            return;
        }
        for (int i = 0 ;i < nodoEnTurno.nroDeDatosNoVacios(); i++){
            listaDelRecorrido.add(nodoEnTurno.getDato(i));
            this.recorridoEnPreOrden(nodoEnTurno.getHijo(i), listaDelRecorrido);
        }
        this.recorridoEnPreOrden(nodoEnTurno.getHijo(nodoEnTurno.nroDeDatosNoVacios()), listaDelRecorrido);
    }
    

    @Override
    public List<T> recorridoEnPostOrden() {
        List<T> listaDelRecorrido = new ArrayList<>();
        recorridoEnPostOrden(raiz, listaDelRecorrido);
        return listaDelRecorrido;
    }
    
    public void recorridoEnPostOrden(NodoMVias<T> nodoEnTurno, List<T> listaDelRecorrido){
        if(NodoMVias.esNodoVacio(nodoEnTurno)){
            return;
        }
        this.recorridoEnPostOrden(nodoEnTurno.getHijo(nodoEnTurno.nroDeDatosNoVacios()), listaDelRecorrido);
        
        for (int i = 0 ;i < nodoEnTurno.nroDeDatosNoVacios(); i++){
            listaDelRecorrido.add(nodoEnTurno.getDato(i+1));
            this.recorridoEnPostOrden(nodoEnTurno.getHijo(i), listaDelRecorrido);
        }
    }

    @Override
    public List<T> recorridoPorNiveles() {
        List<T> listaDelRecorrido = new ArrayList<>();

        if (!this.esArbolVacio()) {
            Queue<NodoMVias<T>> colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(this.raiz);

            while (!colaDeNodos.isEmpty()) {
                NodoMVias<T> nodoenTurno = colaDeNodos.poll();
                for (int i = 0; i < nodoenTurno.nroDeDatosNoVacios(); i++) {
                    listaDelRecorrido.add(nodoenTurno.getDato(i));
                    if (!nodoenTurno.esHijoVacio(i)){
                        colaDeNodos.offer(nodoenTurno.getHijo(i));
                    }
                }// fin del for
                if (!nodoenTurno.esDatoVacio(nodoenTurno.nroDeDatosNoVacios())){
                    colaDeNodos.offer(nodoenTurno.getHijo(nodoenTurno.nroDeDatosNoVacios()));
                }
            }
        }
        return listaDelRecorrido;
    }

    @Override
    public T minimo() {
        if (esArbolVacio()){
            return null;
        }
        return minimo(raiz);
    }

    private T minimo(NodoMVias<T> nodoActual){
        if (nodoActual.esHijoVacio(0)){
            return nodoActual.getDato(0);
        }
        return minimo(nodoActual.getHijo(0));           
    }
    
    public T minimoI(){
        if (esArbolVacio()){
            return null;
        }
        NodoMVias<T> nodoActual = raiz;
        NodoMVias<T> nodoAnterior = NodoMVias.nodoVacio();
        while (NodoMVias.esNodoVacio(nodoActual)) {            
            nodoAnterior = nodoActual;
            nodoActual = nodoActual.getHijo(0);
        }
        return nodoAnterior.getDato(0);
    }

    @Override
    public T maximo() {
        if (esArbolVacio()){
            return null;
        }
        return maximo(raiz);
    }
    
    public T maximoI(){
        if (esArbolVacio()){
            return null;
        }
        NodoMVias<T> nodoActual = raiz;
        NodoMVias<T> nodoAnterior = NodoMVias.nodoVacio();
        while (NodoMVias.esNodoVacio(nodoActual)) {            
            nodoAnterior = nodoActual;
            nodoActual = nodoActual.getHijo(nodoActual.nroDeDatosNoVacios());
        }
        return nodoAnterior.getDato(nodoAnterior.nroDeDatosNoVacios());
    }
    
    private T maximo(NodoMVias<T> nodoActual){
        if (nodoActual.esHijoVacio(nodoActual.nroDeDatosNoVacios())){
            return nodoActual.getDato(nodoActual.nroDeDatosNoVacios());
        }else{
            return maximo(nodoActual.getHijo(nodoActual.nroDeDatosNoVacios()));
        }
    }
    
    public boolean nodosCompletosHastaNNivel(int nivel){
        if (nivel < 0){
            return false;
        }
        return nodosCompletosHastaNNivel(raiz, nivel);
    }
    private boolean nodosCompletosHastaNNivel(NodoMVias<T> nodoActual, int nivel){
        if (NodoMVias.esNodoVacio(nodoActual)){
            return false;
        }
        boolean booleanRetornar = true;
        if (nivel > 0){    
            for (int i = 0; i < nodoActual.nroDeDatosNoVacios(); i++) {
                booleanRetornar &= nodosCompletosHastaNNivel(nodoActual.getHijo(i), nivel - 1);
            }
        }
        return booleanRetornar;
    }
    
    public boolean nodosCompletosHastaNNivelInt (int nivel){
        if (nivel < 0){
            return false;
        }
        if (!esArbolVacio()){
            Queue<NodoMVias<T>>  colaDeNodos = new LinkedList<>();
            colaDeNodos.offer(raiz);
            do {                
                int cantNodos = colaDeNodos.poll().nroDeDatosNoVacios();
                for (int i = 0; i < cantNodos; i++) {
                    NodoMVias<T> nodoAux = colaDeNodos.poll();
                    if (0 <= nivel){
                        for (int j = 0; j < nodoAux.nroDeDatosNoVacios(); j++) {
                            if (NodoMVias.esNodoVacio(nodoAux.getHijo(i))){
                                return false;
                            }
                        }
                    }
                    if (0 < nivel){
                        for (int j = 0; j < nodoAux.nroDeDatosNoVacios(); j++) {
                            colaDeNodos.offer(nodoAux.getHijo(i));
                            }
                    }
                }
                nivel--;
            } while (!colaDeNodos.isEmpty());
        }
        return true;
    }
    
    public int cuantasHojasDespuesNivel(int nivel){
        if (nivel < 0){
            return -1;
        }
        return cuantasHojasDespuesNivel(raiz, nivel);
    }
    
    public int cuantasHojasDespuesNivel(NodoMVias<T> nodoActual, int nivel){
        if (NodoMVias.esNodoVacio(nodoActual)){
            return 0;
        }
        if (nodoActual.esHoja() && nivel <= 0){
            return 1;
        }
        
        int cantHojas = 0;
        
        for (int i = 0; i < nodoActual.nroDeDatosNoVacios() + 1; i++) {
            cantHojas += cuantasHojasDespuesNivel(nodoActual.getHijo(i), nivel - 1);
        }
        
        return cantHojas;
    }
    
    public int catNodos(){
        return cantidadDeDatos(raiz);
    }
    
    public int catNodos(NodoMVias<T> nodoActual){
        if (NodoMVias.esNodoVacio(nodoActual)){
            return 0;
        }
        int cantNodos = 0;
        for (int i = 0; i < nodoActual.nroDeDatosNoVacios() + 1; i++) {
            cantNodos += catNodos(nodoActual.getHijo(i));
        }
        
        return cantNodos + 1;
    }
    
    public int cantNodos(){
        if (esArbolVacio()){
            return 0;
        }
        int cant = 1;
        Queue<NodoMVias<T>> colaNodos = new LinkedList<>();
        colaNodos.add(raiz);
        while (!colaNodos.isEmpty()) {            
            NodoMVias<T> nodoActual = colaNodos.poll();
            for (int i = 0; i < nodoActual.nroDeDatosNoVacios() + 1; i++) {
                if (!nodoActual.esHijoVacio(i)){
                    cant ++;
                    colaNodos.add(nodoActual.getHijo(i));
                }
            }
        }
        return cant;
    }
    
    
    public int nodoInternosIterrativo(){
        if(esArbolVacio()){
            return 0;
        }
        int cantNodosInt = 0;
        Queue<NodoMVias<T>> colaNodos = new LinkedList<>();
        colaNodos.offer(raiz);
        
        while (!colaNodos.isEmpty()) {            
            NodoMVias<T> nodoActual = colaNodos.poll();

            if (!nodoActual.esHoja()){
                cantNodosInt++;
            }

            for (int i = 0; i < nodoActual.nroDeDatosNoVacios()+ 1; i++) {
                if (!nodoActual.esHijoVacio(i)){
                    colaNodos.offer(nodoActual.getHijo(i));
                }
            }
        }
        return cantNodosInt;
    }
    
    int cantNodosInternosR(){
        return cantNodosInternosR(raiz);
    }
    
    int cantNodosInternosR(NodoMVias<T> nodoActual){
        if (NodoMVias.esNodoVacio(nodoActual)){
            return 0;
        }
        if (nodoActual.esHoja()){
            return 0;
        }
        
        int cantNodos = 0;
        for (int i = 0; i < nodoActual.nroDeDatosNoVacios() + 1; i++) {
            cantNodos += cantNodosInternosR(nodoActual.getHijo(i));
        }
        return cantNodos + 1;
    }
    
    public int contarHojasInterrativo(){
        if (esArbolVacio()){
            return 0;
        }
        Queue<NodoMVias<T>> colaDenodos = new LinkedList<>();
        colaDenodos.offer(raiz);
        int cantHojas = 0;
        while (!colaDenodos.isEmpty()) {            
            NodoMVias<T> nodoActual = colaDenodos.poll();
            if (nodoActual.esHoja()){
                cantHojas++;
            }
            for (int i = 0; i < nodoActual.nroDeDatosNoVacios() + 1; i++) {
                if (!nodoActual.esHijoVacio(i)){
                    colaDenodos.offer(nodoActual.getHijo(i));
                }
            }
        }
        return cantHojas;
    }
    
    public int contarHijosNulosI(){
        if (esArbolVacio()){
            return 0;
        }
        Queue<NodoMVias<T>> colaDeNodos = new LinkedList<>();
        colaDeNodos.offer(raiz);
        int cantHijosNulos = 0;
        while (!colaDeNodos.isEmpty()) {            
            NodoMVias<T> nodoActual = colaDeNodos.poll();
            for (int i = 0; i < nodoActual.nroDeDatosNoVacios() + 1; i++) {
                if (!nodoActual.esHijoVacio(i)){
                    colaDeNodos.offer(nodoActual.getHijo(i));
                }else{
                    cantHijosNulos++;
                }
            }
        }
        return cantHijosNulos;
    }
    
    public int cantHijosNulosR(){
        return cantHijosNulosR(raiz);
    }
    
    public int cantHijosNulosR(NodoMVias<T> nodoActual){
        if(NodoMVias.esNodoVacio(nodoActual)){
            return 1;
        }
        int cantHijosNulos = 0;
        for (int i = 0; i < nodoActual.nroDeDatosNoVacios() + 1; i++) {
            cantHijosNulos += cantHijosNulosR(nodoActual.getHijo(i));
        }
        return cantHijosNulos;
    }
    
    public boolean arbolCompletoHastaNivel(int nivel){
        return arbolCompletoHastaNivel(raiz, nivel);
    }
    
    public boolean arbolCompletoHastaNivel(NodoMVias<T> nodoActual, int nivel){
        if (NodoMVias.esNodoVacio(nodoActual)){
            return false;
        }
        boolean retornar = true;
        if (nivel > 0){
            for (int i = 0; i < nodoActual.nroDeDatosNoVacios() + 1; i++) {
                retornar &= arbolCompletoHastaNivel(nodoActual.getHijo(i), nivel - 1);
            }
        }
        return retornar;
    }

    
    
}
