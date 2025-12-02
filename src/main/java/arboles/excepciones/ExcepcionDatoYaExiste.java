/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arboles.excepciones;

/**
 *
 * @author Limber
 */
public class ExcepcionDatoYaExiste  extends Exception{
    
    public ExcepcionDatoYaExiste() {
        this("Dato ya existente en el arbol");
    }
    
    public ExcepcionDatoYaExiste(String msg){
        super (msg);
    }
    
}
