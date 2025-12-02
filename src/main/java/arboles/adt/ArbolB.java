/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arboles.adt;

import arboles.adt.*;
import arboles.excepciones.ExcepcionDatoNoExiste;
import arboles.excepciones.ExcepcionDatoYaExiste;
import arboles.excepciones.ExcepcionOrdenInvalido;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
/**
 *
 * @author Limber
 */
public class ArbolB<T extends Comparable<T>> extends ArbolMVias<T>{
    
    public ArbolB(){
        super();
    }
    
    public ArbolB(int orden) throws ExcepcionOrdenInvalido{
        super(orden);
    }
    
    private int getNroMaximoDeDatos(){
        return super.orden -1;
    }
    
    private int getNroMinimoDeDatos(){
        return getNroMaximoDeDatos() / 2;
    }
    
    private int getNroMinimoDeHijos(){
        return getNroMinimoDeDatos() + 1;
    }
    
    @Override
    public void insertar(T datoAInsertar) throws ExcepcionDatoYaExiste{
        if (datoAInsertar == null){
            throw new IllegalArgumentException("No se puede insertar datos nulos");
        }
        if (esArbolVacio()){
            raiz = new NodoMVias<>(this.orden, datoAInsertar);
            return;
        }
        NodoMVias<T> nodoEnTurno = raiz;
        Stack<NodoMVias<T>> pilaDeAncestros = new Stack<>();
        do {
            int posicionDeDato = buscarPosicionDeDatoEnNodo(nodoEnTurno, datoAInsertar);
            if (posicionDeDato != POSICION_INVALIDA){
                throw new ExcepcionDatoYaExiste();
            }
            
            if (nodoEnTurno.esHoja()){
                if (!nodoEnTurno.estanDatosLllenos()){
                    super.insertarDatoOrdenado(nodoEnTurno, datoAInsertar);
                }else{
                        dividirYEmpujar(nodoEnTurno, pilaDeAncestros,
                                datoAInsertar, NodoMVias.nodoVacio());
                }
                nodoEnTurno = NodoMVias.nodoVacio();
            } else{
                int posicionPorDondeBajar = posicionPorDondeBajar(nodoEnTurno, datoAInsertar);
                pilaDeAncestros.push(nodoEnTurno);
                nodoEnTurno = nodoEnTurno.getHijo(posicionPorDondeBajar);
            } 
        } while (!NodoMVias.esNodoVacio(nodoEnTurno));
    }
    
    @Override
    public void eliminar(T datoAelimiar) throws ExcepcionDatoNoExiste{
        if (datoAelimiar == null){
            throw new IllegalArgumentException("No se puede insertar datos nulos");
        }
        Stack<NodoMVias<T>> pilaDeAncestros = new Stack<>();
        NodoMVias<T> nodoEnTurno = raiz;
        NodoMVias<T> nodoDelDatoAEliminar = NodoMVias.nodoVacio();
        int posicionAElimiar = POSICION_INVALIDA;
        while (!NodoMVias.esNodoVacio(nodoEnTurno)) {            
            posicionAElimiar = super.buscarPosicionDeDatoEnNodo(nodoEnTurno, datoAelimiar);
            if (posicionAElimiar == POSICION_INVALIDA){
                int posicionPorDondeBajar = posicionPorDondeBajar(nodoEnTurno, datoAelimiar);
                pilaDeAncestros.push(nodoEnTurno);
                nodoEnTurno = nodoEnTurno.getHijo(posicionPorDondeBajar);
            }else {
                nodoDelDatoAEliminar = nodoEnTurno;
                nodoEnTurno = NodoMVias.nodoVacio();
            }
        } // fin del while
        if (NodoMVias.esNodoVacio(nodoDelDatoAEliminar)){
            throw new ExcepcionDatoNoExiste();
        }
        if (nodoDelDatoAEliminar.esHoja()){
            super.eliminarDatoDePosicion(nodoDelDatoAEliminar, datoAelimiar);
            if (nodoDelDatoAEliminar.nroDeDatosNoVacios() < 
                    this.getNroMinimoDeHijos()){
                prestarOFusionar(nodoDelDatoAEliminar, pilaDeAncestros);
            }
        }else {
            pilaDeAncestros.push(nodoDelDatoAEliminar);
            NodoMVias<T> nodoDelPredecesor = buscarNodoDelPredecesor(
                    nodoDelDatoAEliminar.getHijo(posicionAElimiar), pilaDeAncestros);
            T datoPredecesor = nodoDelPredecesor.getDato(
                    nodoDelPredecesor.nroDeDatosNoVacios() - 1);
            nodoDelPredecesor.setDato(nodoDelPredecesor.nroDeDatosNoVacios() - 1, 
                    (T) NodoMVias.nodoVacio());
            nodoDelDatoAEliminar.setDato(posicionAElimiar, datoPredecesor);
            if (nodoDelPredecesor.nroDeDatosNoVacios() < this.getNroMinimoDeDatos()){
                prestarOFusionar(nodoDelPredecesor, pilaDeAncestros);
            }
        }
    }
    
    // --- Método 1: dividir y empujar ---
    private void dividirYEmpujar(NodoMVias<T> nodoActual, Stack<NodoMVias<T>> pilaDeAncestros,
                                 T datoAInsertar, NodoMVias<T> hijoDerechoNuevo) {
        // Crear una lista temporal para ordenar los datos + nuevo dato
        List<T> datosTemporales = new ArrayList<>();
        List<NodoMVias<T>> hijosTemporales = new ArrayList<>();

        // Copiar los datos existentes
        for (int i = 0; i < nodoActual.nroDeDatosNoVacios(); i++) {
            datosTemporales.add(nodoActual.getDato(i));
        }

        // Insertar el nuevo dato en la posición ordenada
        int pos = 0;
        while (pos < datosTemporales.size() && datoAInsertar.compareTo(datosTemporales.get(pos)) > 0) {
            pos++;
        }
        datosTemporales.add(pos, datoAInsertar);

        // Copiar los hijos (si existen)
        for (int i = 0; i <= nodoActual.nroDeDatosNoVacios(); i++) {
            hijosTemporales.add(nodoActual.getHijo(i));
        }
        hijosTemporales.add(pos + 1, hijoDerechoNuevo);

        int medio = datosTemporales.size() / 2;
        T datoMedio = datosTemporales.get(medio);

        // Crear el nuevo nodo derecho
        NodoMVias<T> nuevoNodoDerecho = new NodoMVias<>(orden);
        for (int i = medio + 1; i < datosTemporales.size(); i++) {
            nuevoNodoDerecho.setDato(nuevoNodoDerecho.nroDeDatosNoVacios(), datosTemporales.get(i));
        }
        for (int i = medio + 1; i < hijosTemporales.size(); i++) {
            nuevoNodoDerecho.setHijo(i - (medio + 1), hijosTemporales.get(i));
        }

        // Limpiar el nodo actual (izquierda)
        for (int i = medio; i < getNroMaximoDeDatos(); i++) {
            nodoActual.setDato(i, null);
        }
        for (int i = medio + 1; i < orden; i++) {
            nodoActual.setHijo(i, NodoMVias.nodoVacio());
        }

        if (pilaDeAncestros.isEmpty()) {
            // Crear una nueva raíz
            NodoMVias<T> nuevaRaiz = new NodoMVias<>(orden, datoMedio);
            nuevaRaiz.setHijo(0, nodoActual);
            nuevaRaiz.setHijo(1, nuevoNodoDerecho);
            raiz = nuevaRaiz;
        } else {
            NodoMVias<T> padre = pilaDeAncestros.pop();
            if (!padre.estanDatosLllenos()) {
                super.insertarDatoOrdenado(padre, datoMedio);
                int posMedio = super.posicionPorDondeBajar(padre, datoMedio);
                padre.setHijo(posMedio + 1, nuevoNodoDerecho);
            } else {
                dividirYEmpujar(padre, pilaDeAncestros, datoMedio, nuevoNodoDerecho);
            }
        }
    }

    // --- Método 2: buscar nodo del predecesor ---
    private NodoMVias<T> buscarNodoDelPredecesor(NodoMVias<T> nodo, Stack<NodoMVias<T>> pila) {
        NodoMVias<T> nodoEnTurno = nodo;
        while (!NodoMVias.esNodoVacio(nodoEnTurno) && !nodoEnTurno.esHoja()) {
            pila.push(nodoEnTurno);
            nodoEnTurno = nodoEnTurno.getHijo(nodoEnTurno.nroDeDatosNoVacios());
        }
        return nodoEnTurno;
    }

    // --- Método 3: prestar o fusionar ---
    private void prestarOFusionar(NodoMVias<T> nodoActual, Stack<NodoMVias<T>> pila) {
        if (pila.isEmpty()) {
            // Caso base: raíz
            if (nodoActual.nroDeDatosNoVacios() == 0) {
                if (!nodoActual.esHoja()) {
                    raiz = nodoActual.getHijo(0);
                } else {
                    raiz = NodoMVias.nodoVacio();
                }
            }
            return;
        }

        NodoMVias<T> padre = pila.pop();
        int posHijo = 0;
        while (posHijo <= padre.nroDeDatosNoVacios() &&
               padre.getHijo(posHijo) != nodoActual) {
            posHijo++;
        }

        // Determinar hermano izquierdo o derecho
        NodoMVias<T> hermanoIzq = (posHijo > 0) ? padre.getHijo(posHijo - 1) : NodoMVias.nodoVacio();
        NodoMVias<T> hermanoDer = (posHijo < padre.nroDeDatosNoVacios()) ? padre.getHijo(posHijo + 1) : NodoMVias.nodoVacio();

        if (!NodoMVias.esNodoVacio(hermanoIzq) && hermanoIzq.nroDeDatosNoVacios() > getNroMinimoDeDatos()) {
            // Prestar del hermano izquierdo
            T datoDelPadre = padre.getDato(posHijo - 1);
            T datoPrestado = hermanoIzq.getDato(hermanoIzq.nroDeDatosNoVacios() - 1);

            super.insertarDatoOrdenado(nodoActual, datoDelPadre);
            padre.setDato(posHijo - 1, datoPrestado);
            hermanoIzq.setDato(hermanoIzq.nroDeDatosNoVacios() - 1, null);
        } else if (!NodoMVias.esNodoVacio(hermanoDer) && hermanoDer.nroDeDatosNoVacios() > getNroMinimoDeDatos()) {
            // Prestar del hermano derecho
            T datoDelPadre = padre.getDato(posHijo);
            T datoPrestado = hermanoDer.getDato(0);

            super.insertarDatoOrdenado(nodoActual, datoDelPadre);
            padre.setDato(posHijo, datoPrestado);

            // Desplazar a la izquierda en el hermano derecho
            for (int i = 0; i < hermanoDer.nroDeDatosNoVacios() - 1; i++) {
                hermanoDer.setDato(i, hermanoDer.getDato(i + 1));
            }
            hermanoDer.setDato(hermanoDer.nroDeDatosNoVacios() - 1, null);
        } else {
            // Fusionar con algún hermano
            if (!NodoMVias.esNodoVacio(hermanoIzq)) {
                fusionarNodos(padre, posHijo - 1, hermanoIzq, nodoActual, pila);
            } else if (!NodoMVias.esNodoVacio(hermanoDer)) {
                fusionarNodos(padre, posHijo, nodoActual, hermanoDer, pila);
            }
        }
    }
    
    private void fusionarNodos(NodoMVias<T> padre, int posDatoPadre, NodoMVias<T> nodoIzq,
                                NodoMVias<T> nodoDer, Stack<NodoMVias<T>> pila) {
        // Bajar el dato del padre al nodo izquierdo
        nodoIzq.setDato(nodoIzq.nroDeDatosNoVacios(), padre.getDato(posDatoPadre));

        // Copiar todos los datos e hijos del nodo derecho
        for (int i = 0; i < nodoDer.nroDeDatosNoVacios(); i++) {
            nodoIzq.setDato(nodoIzq.nroDeDatosNoVacios(), nodoDer.getDato(i));
        }
        for (int i = 0; i <= nodoDer.nroDeDatosNoVacios(); i++) {
            nodoIzq.setHijo(nodoIzq.nroDeDatosNoVacios() + i, nodoDer.getHijo(i));
        }

        // Eliminar dato del padre
        super.eliminarDatoDePosicion(padre, posDatoPadre);

        // Desplazar hijos del padre
        for (int i = posDatoPadre + 1; i <= padre.nroDeDatosNoVacios() + 1; i++) {
            padre.setHijo(i - 1, padre.getHijo(i));
        }

        if (padre.nroDeDatosNoVacios() < getNroMinimoDeDatos()) {
            prestarOFusionar(padre, pila);
        }
    }


}
