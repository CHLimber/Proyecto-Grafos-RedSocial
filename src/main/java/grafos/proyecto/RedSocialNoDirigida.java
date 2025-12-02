/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package grafos.proyecto;

/**
 *
 * @author Limber
 */
import grafos.pesados.GrafoPesado;
import grafos.excepciones.ExcepcionAristaYaExiste;
import grafos.excepciones.ExcepcionAristaNoExiste;
import grafos.pesados.DijkstraMaximo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class RedSocialNoDirigida implements IRedSocial {
    
    private GrafoPesado<Persona> grafo;
    private HashMap<Integer, Persona> personas;
    
    public RedSocialNoDirigida() {
        this.grafo = new GrafoPesado<>();
        this.personas = new HashMap<>();
    }
    
    @Override
    public Persona getPersona(int idPersona){
        return personas.get(idPersona);
    }
    @Override
    public boolean agregarPersona(Persona p) {
        if (p == null || personas.containsKey(p.getId())) {
            return false;
        }
        try {
            grafo.insertarVertice(p);
            personas.put(p.getId(), p);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    @Override
    public boolean eliminarPersona(int idPersona) {
        Persona p = personas.get(idPersona);
        if (p == null) {
            return false;
        }
        try {
            grafo.eliminarVertice(p);
            personas.remove(idPersona);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    @Override
    public boolean agregarAmistad(int id1, int id2, double tiempoAmistad) {
        Persona p1 = personas.get(id1);
        Persona p2 = personas.get(id2);
        
        if (p1 == null || p2 == null || id1 == id2) {
            return false;
        }
        
        try {
            grafo.insertarArista(p1, p2, tiempoAmistad);
            return true;
        } catch (ExcepcionAristaYaExiste e) {
            return false;
        }
    }
    
    @Override
    public boolean eliminarAmistad(int id1, int id2) {
        Persona p1 = personas.get(id1);
        Persona p2 = personas.get(id2);
        
        if (p1 == null || p2 == null) {
            return false;
        }
        
        try {
            grafo.eliminarArista(p1, p2);
            return true;
        } catch (ExcepcionAristaNoExiste e) {
            return false;
        }
    }
    
    @Override
    public boolean existePersona(int id) {
        return personas.containsKey(id);
    }
    
    @Override
    public boolean existeAmistad(int id1, int id2) {
        Persona p1 = personas.get(id1);
        Persona p2 = personas.get(id2);
        
        if (p1 == null || p2 == null) {
            return false;
        }
        return grafo.existeAdyacencia(p1, p2);
    }
    
    @Override
    public Persona obtenerPersona(int id) {
        return personas.get(id);
    }
    
    @Override
    public List<Persona> obtenerAmigos(int idPersona) {
        Persona p = personas.get(idPersona);
        if (p == null) {
            return new ArrayList<>();
        }
        
        List<Persona> amigos = new ArrayList<>();
        Iterable<Persona> adyacentes = grafo.getAdyacentesDeVertice(p);
        for (Persona amigo : adyacentes) {
            amigos.add(amigo);
        }
        return amigos;
    }
    
    @Override
    public List<Persona> obtenerTodasLasPersonas() {
        return new ArrayList<>(personas.values());
    }
    
    @Override
    public double obtenerTiempoAmistad(int id1, int id2) {
        Persona p1 = personas.get(id1);
        Persona p2 = personas.get(id2);
        
        if (p1 == null || p2 == null || !grafo.existeAdyacencia(p1, p2)) {
            return -1;
        }
        
        try {
            return grafo.getPeso(p1, p2);
        } catch (Exception e) {
            return -1;
        }
    }
    
    
    @Override
    public List<Persona> sugerirAmigos(int idPersona) {
        List<Persona> sugerencias = new ArrayList<>();
        List<Persona> amigosActuales = obtenerAmigos(idPersona);
        Persona persona = personas.get(idPersona);
        
        for (Persona desconocido : personas.values()) {
            if (!desconocido.equals(persona) && !amigosActuales.contains(desconocido)) {
                sugerencias.add(desconocido);
            }
        }
        Collections.sort(sugerencias);
        return sugerencias;
    }
    
    @Override
    public List<Persona> sugerirPorInteresesComunes(int idPersona) {
        Persona persona = personas.get(idPersona);
        if (persona == null) {
            return new ArrayList<>();
        }
        
        List<Persona> sugerencias = new ArrayList<>();
        List<Persona> amigosActuales = obtenerAmigos(idPersona);
        
        for (Persona candidato : personas.values()) {
            if (!candidato.equals(persona) && !amigosActuales.contains(candidato)) {
                int interesesComunes = persona.contarInteresesComunesCon(candidato);
                if (interesesComunes > 0) {
                    sugerencias.add(candidato);
                }
            }
        }
        Collections.sort(sugerencias);
        return sugerencias;
    }
    
    @Override
    public List<Persona> obtenerAmigosDeAmigos(int idPersona) {
        Persona persona = personas.get(idPersona);
        BFS_Distacia2<Persona> bfs = new BFS_Distacia2(grafo, persona);
        List<Persona> posiblesAmigos = bfs.getAmigosDeAmigos();
        Collections.sort(posiblesAmigos);
        return posiblesAmigos;
    }
    
    @Override
    public List<Persona> obtenerAmistadesOrdenadas(int idPersona) {
        Persona persona = personas.get(idPersona);
        if (persona == null) {
            return new ArrayList<>();
        }
        
        List<Persona> amigos = obtenerAmigos(idPersona);
        
        Collections.sort(amigos);
        
        return amigos;
    }
    
    
    @Override
    public Persona obtenerMejorAmigo(int idPersona) {
        List<Persona> amigosOrdenados = obtenerAmistadesOrdenadas(idPersona);
        if (amigosOrdenados.isEmpty()) {
            return null;
        }
        return amigosOrdenados.get(0);
    }
    
    @Override
    public List<Persona> caminoMasCorto(int idOrigen, int idDestino) {
        Persona origen = personas.get(idOrigen);
        Persona destino = personas.get(idDestino);
        
        if (origen == null || destino == null) {
            return new ArrayList<>();
        }
        
        try {
            DijkstraMaximo<Persona> dijkstraMaximo = new DijkstraMaximo<>(grafo, origen, destino);
            return new ArrayList<>(dijkstraMaximo.getCamino());
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
    
    @Override
    public int gradosSeparacion(int id1, int id2) {
        List<Persona> camino = caminoMasCorto(id1, id2);
        if (camino.isEmpty()) {
            return -1; 
        }
        return camino.size() - 1; 
    }
    
    @Override
    public Persona personaMasConectada() {
        if (personas.isEmpty()) {
            return null;
        }
        
        Persona masConectada = null;
        int maxGrado = -1;
        
        for (Persona p : personas.values()) {
            int grado = calcularGrado(p.getId());
            if (grado > maxGrado) {
                maxGrado = grado;
                masConectada = p;
            }
        }
        return masConectada;
    }
    
    @Override
    public int calcularGrado(int idPersona) {
        Persona p = personas.get(idPersona);
        if (p == null) {
            return 0;
        }
        return grafo.gradoDeVertice(p);
    }
    
    @Override
    public double promedioAmistades() {
        if (personas.isEmpty()) {
            return 0.0;
        }
        
        int totalAmistades = 0;
        for (Persona p : personas.values()) {
            totalAmistades += calcularGrado(p.getId());
        }
        
        return (double) totalAmistades / (2.0 * personas.size());
    }
    
    @Override
    public int cantidadPersonas() {
        return personas.size();
    }
    
    @Override
    public int cantidadAmistades() {
        return grafo.cantDeAristas();
    }
    
    @Override
    public ArrayList<Persona> buscarPorNombre(String nombre) {
        ArrayList<Persona> resultado = new ArrayList<>();
        if (nombre == null || nombre.trim().isEmpty()) {
            return resultado;
        }
        
        String nombreBusqueda = nombre.toLowerCase();
        for (Persona p : personas.values()) {
            if (p.getNombre().toLowerCase().contains(nombreBusqueda)) {
                resultado.add(p);
            }
        }
        
        return resultado;
    }
    
    @Override
    public ArrayList<Persona> buscarPorEdad(int edadMin, int edadMax) {
        ArrayList<Persona> resultado = new ArrayList<>();
        
        for (Persona p : personas.values()) {
            if (p.getEdad() >= edadMin && p.getEdad() <= edadMax) {
                resultado.add(p);
            }
        }
        
        return resultado;
    }
    
    @Override
    public List<Persona> buscarPorInteres(int idPersona) {
        Persona p = personas.get(idPersona);
        List<Persona> resultado = new ArrayList<>();
        List<Persona> amigos = obtenerAmigos(idPersona);
        
        for (String interes : p.getIntereses()) {
            for (Persona persona : personas.values()) {
                if (persona.tieneInteres(interes) && !amigos.contains(persona)) {
                    resultado.add(persona);
                }
            }
        }
        return resultado;
    }
    
    @Override
    public List<Persona> buscarAmistadesAntiguas(int idPersona, double tiempoMinimo) {
        List<Persona> resultado = new ArrayList<>();
        List<Persona> amigos = obtenerAmigos(idPersona);
        
        for (Persona amigo : amigos) {
            double tiempo = obtenerTiempoAmistad(idPersona, amigo.getId());
            if (tiempo >= tiempoMinimo) {
                resultado.add(amigo);
            }
        }
        
        return resultado;
    }
    
    @Override
    public List<Persona> buscarAmistadesRecientes(int idPersona, double tiempoMaximo) {
        List<Persona> resultado = new ArrayList<>();
        List<Persona> amigos = obtenerAmigos(idPersona);
        
        for (Persona amigo : amigos) {
            double tiempo = obtenerTiempoAmistad(idPersona, amigo.getId());
            if (tiempo <= tiempoMaximo) {
                resultado.add(amigo);
            }
        }
        
        return resultado;
    }

    @Override
    public Persona personaMasInfluyente() {
        return personaMasConectada();
    }
    
    @Override
    public List<String> detectarAmistadesDebiles(double umbralTiempo) {
        List<String> resultado = new ArrayList<>();
        
        for (Persona p1 : personas.values()) {
            List<Persona> amigos = obtenerAmigos(p1.getId());
            for (Persona p2 : amigos) {
                if (p1.getId() < p2.getId()) {
                    double tiempo = obtenerTiempoAmistad(p1.getId(), p2.getId());
                    if (tiempo < umbralTiempo) {
                        resultado.add(p1.getNombre() + " - " + p2.getNombre() + 
                                     " (Tiempo: " + tiempo + ")");
                    }
                }
            }
        }
        
        return resultado;
    } 
    
    @Override
    public boolean estaVacia() {
        return personas.isEmpty();
    }
    
    @Override
    public void limpiarRed() {
        grafo = new GrafoPesado<>();
        personas = new HashMap<>();
    }
    
    @Override
    public String obtenerResumenRed() {
        StringBuilder sb = new StringBuilder();
        sb.append("========== INFORME DE LA RED SOCIAL ==========\n");
        sb.append("Tipo: Grafo No Dirigido\n");
        sb.append("Total de personas: ").append(cantidadPersonas()).append("\n");
        sb.append("Total de amistades: ").append(cantidadAmistades()).append("\n");
        
        if (!estaVacia()) {
            Persona masConectada = personaMasConectada();
            sb.append("Persona más conectada: ")
              .append(masConectada.getNombre())
              .append(" (").append(calcularGrado(masConectada.getId()))
              .append(" amigos)\n");
        }
        
        sb.append("==============================================");
        return sb.toString();
    }

    @Override
    public List<Persona> BFS(int idPersona) {
        Persona persona = personas.get(idPersona);
        BFS_Distacia2<Persona> bfs = new BFS_Distacia2(grafo, persona);
        List<Persona> posiblesAmigos = bfs.getTodosLosAlcanzables();
        Collections.sort(posiblesAmigos);
        return posiblesAmigos;
    }

}
