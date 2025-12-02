package grafos.excepciones;

/**
 *
 * @author Limber
 */
public class ExcepcionAristaYaExiste extends RuntimeException{
    public ExcepcionAristaYaExiste(){
        super("Arista indicada ya existe en su grafo");
    }
    public ExcepcionAristaYaExiste(String message){
        super(message);
    }
}
