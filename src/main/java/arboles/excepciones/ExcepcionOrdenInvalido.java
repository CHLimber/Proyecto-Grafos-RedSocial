package arboles.excepciones;

/**
 *
 * @author Limber
 */
public class ExcepcionOrdenInvalido extends Exception{
   
    public ExcepcionOrdenInvalido() {
        this("Orden de arbol M-vias invalido");
    }
    
    public ExcepcionOrdenInvalido(String msg){
        super (msg);
    }
                                                                    
}
