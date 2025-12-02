package grafos.proyecto;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public interface IRedSocial {
    
    Persona getPersona(int idPersona);
    
    boolean agregarPersona(Persona p);
    
    boolean eliminarPersona(int idPersona);
    
    boolean agregarAmistad(int id1, int id2, double tiempoAmistad);
    
    boolean eliminarAmistad(int id1, int id2);
    
    boolean existePersona(int id);
    
    boolean existeAmistad(int id1, int id2);
    
    Persona obtenerPersona(int id);
    
    List<Persona> obtenerAmigos(int idPersona);
    
    List<Persona> BFS(int idPersona);
    
    List<Persona> obtenerTodasLasPersonas();
    
    double obtenerTiempoAmistad(int id1, int id2);
    
    List<Persona> sugerirAmigos(int idPersona);
    
    List<Persona> sugerirPorInteresesComunes(int idPersona);

    List<Persona> obtenerAmigosDeAmigos(int idPersona);
    
    List<Persona> obtenerAmistadesOrdenadas(int idPersona);
    
    Persona obtenerMejorAmigo(int idPersona);
    
    List<Persona> caminoMasCorto(int idOrigen, int idDestino);
    
    int gradosSeparacion(int id1, int id2);
    
    Persona personaMasConectada();
    
    int calcularGrado(int idPersona);
    
    double promedioAmistades();

    int cantidadPersonas();
    
    int cantidadAmistades();
    
    List<Persona> buscarPorNombre(String nombre);
    
    List<Persona> buscarPorEdad(int edadMin, int edadMax);
    
    List<Persona> buscarPorInteres(int idPersona);
    
    List<Persona> buscarAmistadesAntiguas(int idPersona, double tiempoMinimo);
    
    List<Persona> buscarAmistadesRecientes(int idPersona, double tiempoMaximo);
    
    Persona personaMasInfluyente();
    
    List<String> detectarAmistadesDebiles(double umbralTiempo);
    
    boolean estaVacia();
    
    void limpiarRed();
    
    String obtenerResumenRed();
}
