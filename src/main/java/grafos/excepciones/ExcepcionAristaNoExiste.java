
package grafos.excepciones;

/**
 *
 * @author Limber
 */
public class ExcepcionAristaNoExiste extends RuntimeException{
    public ExcepcionAristaNoExiste(){
        super("Arista indicada no existe en su grafo");
    }
    public ExcepcionAristaNoExiste(String message){
        super(message);
    }
}
