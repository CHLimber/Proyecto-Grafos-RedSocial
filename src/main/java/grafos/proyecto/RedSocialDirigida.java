package grafos.proyecto;

import grafos.pesados.DiGrafoPesado;
import grafos.excepciones.ExcepcionAristaYaExiste;
import grafos.excepciones.ExcepcionAristaNoExiste;
import grafos.pesados.DijkstraMaximo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class RedSocialDirigida implements IRedSocial {
    
    private DiGrafoPesado<Persona> grafo;
    private HashMap<Integer, Persona> personas; 
    
    public RedSocialDirigida() {
        this.grafo = new DiGrafoPesado<>();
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
            // En grafo dirigido: p1 -> p2 (p1 sigue a p2)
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
    
    public List<Persona> obtenerSeguidores(int idPersona) {
        Persona p = personas.get(idPersona);
        if (p == null) {
            return new ArrayList<>();
        }
        
        List<Persona> seguidores = new ArrayList<>();
        for (Persona candidato : personas.values()) {
            if (grafo.existeAdyacencia(candidato, p)) {
                seguidores.add(candidato);
            }
        }
        return seguidores;
    }
    
    public List<Persona> obtenerAmigosMutuos(int idPersona) {
        List<Persona> siguiendo = obtenerAmigos(idPersona);
        List<Persona> seguidores = obtenerSeguidores(idPersona);
        List<Persona> mutuos = new ArrayList<>();
        
        for (Persona p : siguiendo) {
            if (seguidores.contains(p)) {
                mutuos.add(p);
            }
        }
        return mutuos;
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
            if (!desconocido.equals(persona) && !amigosActuales.contains(desconocido) 
                && !sugerencias.contains(desconocido)) {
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
        
        Collections.sort(sugerencias, new Comparator<Persona>() {
            @Override
            public int compare(Persona p1, Persona p2) {
                int intereses1 = persona.contarInteresesComunesCon(p1);
                int intereses2 = persona.contarInteresesComunesCon(p2);
                return Integer.compare(intereses2, intereses1);
            }
        });
        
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
            DijkstraMaximo<Persona> dijkstra = new DijkstraMaximo<>(grafo, origen, destino);
            return new ArrayList<>(dijkstra.getCamino());
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
    
    @Override
    public int gradosSeparacion(int id1, int id2) {
        List<Persona> camino = caminoMasCorto(id1, id2);
        if (camino.isEmpty()) {
            return -1; // No hay camino
        }
        return camino.size() - 1; // Número de aristas
    }
    
    @Override
    public Persona personaMasConectada() {
        if (personas.isEmpty()) {
            return null;
        }
        
        Persona masConectada = null;
        int maxGrado = -1;
        
        for (Persona p : personas.values()) {
            int gradoSalida = grafo.gradoDeSalidaDelVertice(p);
            int gradoEntrada = grafo.gradoDeEntradaDelVertice(p);
            int gradoTotal = gradoSalida + gradoEntrada;
            
            if (gradoTotal > maxGrado) {
                maxGrado = gradoTotal;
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
        return grafo.gradoDeSalidaDelVertice(p) + grafo.gradoDeEntradaDelVertice(p);
    }
    
    public int calcularGradoSalida(int idPersona) {
        Persona p = personas.get(idPersona);
        if (p == null) {
            return 0;
        }
        return grafo.gradoDeSalidaDelVertice(p);
    }
    
    public int calcularGradoEntrada(int idPersona) {
        Persona p = personas.get(idPersona);
        if (p == null) {
            return 0;
        }
        return grafo.gradoDeEntradaDelVertice(p);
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
    public List<Persona> buscarPorNombre(String nombre) {
        List<Persona> resultado = new ArrayList<>();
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
    public List<Persona> buscarPorEdad(int edadMin, int edadMax) {
        List<Persona> resultado = new ArrayList<>();
        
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
        // En grafo dirigido, la persona más influyente es la que tiene más seguidores
        if (personas.isEmpty()) {
            return null;
        }
        
        Persona masInfluyente = null;
        int maxSeguidores = -1;
        
        for (Persona p : personas.values()) {
            int seguidores = grafo.gradoDeEntradaDelVertice(p);
            if (seguidores > maxSeguidores) {
                maxSeguidores = seguidores;
                masInfluyente = p;
            }
        }
        
        return masInfluyente;
    }
    
    @Override
    public List<String> detectarAmistadesDebiles(double umbralTiempo) {
        List<String> resultado = new ArrayList<>();
        
        for (Persona p1 : personas.values()) {
            List<Persona> amigos = obtenerAmigos(p1.getId());
            for (Persona p2 : amigos) {
                double tiempo = obtenerTiempoAmistad(p1.getId(), p2.getId());
                if (tiempo < umbralTiempo) {
                    resultado.add(p1.getNombre() + " → " + p2.getNombre() + 
                                 " (Tiempo: " + tiempo + ")");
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
        grafo = new DiGrafoPesado<>();
        personas = new HashMap<>();
    }
    
    @Override
    public String obtenerResumenRed() {
        StringBuilder sb = new StringBuilder();
        sb.append("========== INFORME DE LA RED SOCIAL ==========\n");
        sb.append("Tipo: Grafo Dirigido\n");
        sb.append("Total de personas: ").append(cantidadPersonas()).append("\n");
        sb.append("Total de conexiones: ").append(cantidadAmistades()).append("\n");        
        if (!estaVacia()) {
            Persona masConectada = personaMasConectada();
            sb.append("Persona más conectada: ")
              .append(masConectada.getNombre())
              .append(" (").append(calcularGrado(masConectada.getId()))
              .append(" conexiones totales)\n");
            
            Persona masInfluyente = personaMasInfluyente();
            sb.append("Persona más influyente: ")
              .append(masInfluyente.getNombre())
              .append(" (").append(calcularGradoEntrada(masInfluyente.getId()))
              .append(" seguidores)\n");
        }
        
        sb.append("==============================================");
        return sb.toString();
    }

    @Override
    public double promedioAmistades() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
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