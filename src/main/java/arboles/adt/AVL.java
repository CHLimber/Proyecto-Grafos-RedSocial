package arboles.adt;

import arboles.adt.*;
import arboles.excepciones.ExcepcionDatoNoExiste;
import arboles.excepciones.ExcepcionDatoYaExiste;

///
/**
 *
 * @author Limber
 * @param <T>
 */
public class AVL <T extends Comparable<T>> extends ArbolBinarioBusqueda<T>{
    private final static int RANGO_LIMITE = 1;

    @Override
    public void eliminar(T datoAEliminar) throws ExcepcionDatoNoExiste {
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
            return balancear(nodoEnTurno);
        } 
        
        if ( datoAEliminar.compareTo(nodoEnTurno.getDato()) > 0){
            NodoBinario<T> supuestoNuevoHijoDer =
                    this.eliminar(nodoEnTurno.getHijoDerecho(), datoAEliminar);
            nodoEnTurno.setHijoIzquierdo(supuestoNuevoHijoDer);
            return balancear(nodoEnTurno);
        }
        //Si llegamos aqui es por encontramos el nodo con el dato a eliminar
        
        //Caso 1
        if (nodoEnTurno.esHoja()) return NodoBinario.nodoVacio();
        
        //Caso 2
        if (!nodoEnTurno.esVacioHijoDerecho() && 
                nodoEnTurno.esVacioHijoIzquierdo()){
            NodoBinario<T> nodoARetornar = nodoEnTurno.getHijoIzquierdo();
            nodoEnTurno.setHijoDerecho(NodoBinario.nodoVacio());
            return nodoARetornar;
        }
        if (nodoEnTurno.esVacioHijoDerecho() && 
                !nodoEnTurno.esVacioHijoIzquierdo()){
            return balancear(nodoEnTurno.getHijoIzquierdo());
        }        
        
        //Caso 3
        //T reemplazo = this.buscarSucecionInOrden(nodoEnTurno.getHijoDerecho());
        T reemplazo = this.valorMinimoDeUnNodo(nodoEnTurno);
        NodoBinario supuestoNuevoHijoDerecho = this.eliminar(nodoEnTurno, datoAEliminar);
        
        nodoEnTurno.setHijoDerecho(supuestoNuevoHijoDerecho);
        nodoEnTurno.setDato(reemplazo);
        return balancear(nodoEnTurno);
    }
    
    private T valorMinimoDeUnNodo(NodoBinario<T> nodoActual){
        if (NodoBinario.esNodoVacio(nodoActual.getHijoIzquierdo()))
            return nodoActual.getDato();
        else
            return valorMinimoDeUnNodo(nodoActual.getHijoIzquierdo());
    }

    @Override
    public void insertar(T datoAInsertar) throws ExcepcionDatoYaExiste {
        if (datoAInsertar == null) throw new IllegalArgumentException("");
        
        super.raiz = this.insertar(super.raiz,datoAInsertar);
    }
    private NodoBinario <T> insertar(NodoBinario<T> nodoEnTurno, T datoAInsertar)
        throws ExcepcionDatoYaExiste{
        if (NodoBinario.esNodoVacio(nodoEnTurno))
            return new NodoBinario<>(datoAInsertar);
        
        T datoDelNodoEnTurno = nodoEnTurno.getDato();
        if (datoAInsertar.compareTo(datoDelNodoEnTurno)<0){
            NodoBinario<T> supuestoNuevoHijoIzq =this.insertar(
                    nodoEnTurno.getHijoIzquierdo(), datoAInsertar);
            nodoEnTurno.setHijoIzquierdo(supuestoNuevoHijoIzq);
            return this.balancear(nodoEnTurno);
        }
        if (datoAInsertar.compareTo(datoDelNodoEnTurno)<0){
            NodoBinario<T> supuestoNuevoHijoDer =this.insertar(
                    nodoEnTurno.getHijoDerecho(), datoAInsertar);
            nodoEnTurno.setHijoDerecho(supuestoNuevoHijoDer);
            return this.balancear(nodoEnTurno);
        }
        throw new ExcepcionDatoYaExiste("Dato ya existe");
    }
    
    private NodoBinario<T> balancear(NodoBinario<T> nodoEnTurno){
        int alturaDer = altura(nodoEnTurno);
        int alturaIzq = altura(nodoEnTurno);
        if ((alturaDer-alturaIzq) > RANGO_LIMITE ){
            //el lado mas largo (IZQ)
            //Rotar a la derecha
            NodoBinario<T> hijoIzquierdoNodoEnTurno = nodoEnTurno.getHijoIzquierdo();
            alturaDer = altura(hijoIzquierdoNodoEnTurno.getHijoDerecho());
            alturaIzq = altura(hijoIzquierdoNodoEnTurno.getHijoIzquierdo());
            
            if (alturaDer > alturaIzq){
                return rotacionDobleADerecha(nodoEnTurno);
            }
            return rotacionSimpleADerecha(nodoEnTurno);       
        }else if ((alturaDer - alturaIzq) < -RANGO_LIMITE){
            NodoBinario<T> hijoDerechoNodoEnTurno = nodoEnTurno.getHijoDerecho();
            alturaDer = altura(hijoDerechoNodoEnTurno.getHijoDerecho());
            alturaIzq = altura(hijoDerechoNodoEnTurno.getHijoIzquierdo());
            
            if (alturaIzq > alturaDer){
                return rotacionDobleAIzquierda(nodoEnTurno);
            }
            return rotacionSimpleAIzquierda(nodoEnTurno);
        }
        return nodoEnTurno;
    }
    
    private NodoBinario<T> rotacionSimpleADerecha(NodoBinario<T> nodoEnTurno){
        NodoBinario<T> nodoARetornar = nodoEnTurno.getHijoIzquierdo();
        nodoEnTurno.setHijoIzquierdo(nodoARetornar.getHijoDerecho());
        nodoARetornar.setHijoDerecho(nodoEnTurno);
        return nodoARetornar;
    }
    private NodoBinario<T> rotacionSimpleAIzquierda(NodoBinario<T> nodoEnTurno){
        NodoBinario<T> nodoARetornar = nodoEnTurno.getHijoDerecho();
        nodoEnTurno.setHijoDerecho(nodoARetornar.getHijoIzquierdo());
        nodoARetornar.setHijoIzquierdo(nodoEnTurno);
        return nodoARetornar;
    }
    
    private NodoBinario<T> rotacionDobleADerecha(NodoBinario<T> nodoEnTurno){
        NodoBinario<T> nodoARetornar = this.rotacionSimpleAIzquierda
            (nodoEnTurno.getHijoIzquierdo());
        nodoEnTurno.setHijoDerecho(nodoARetornar);
        return rotacionSimpleADerecha(nodoEnTurno);
    }

    private NodoBinario<T> rotacionDobleAIzquierda(NodoBinario<T> nodoEnTurno){
        NodoBinario<T> nodoARetornar = this.rotacionSimpleAIzquierda
            (nodoEnTurno.getHijoIzquierdo());
        nodoEnTurno.setHijoIzquierdo(nodoARetornar);
        return rotacionSimpleADerecha(nodoEnTurno);
    }
}
    
//Una hoja de una arbol M tiene N nodos - 1;