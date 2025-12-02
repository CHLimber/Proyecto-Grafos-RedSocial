package arboles.excepciones;

/**
 *
 * @author Limber
 */
public class ExcepcionDatoNoExiste extends Exception{
   
    public ExcepcionDatoNoExiste() {
        this("Dato no existente en el arbol");
    }
    
    public ExcepcionDatoNoExiste(String msg){
        super (msg);
    }
                                                                    
}
