package grafos.proyecto;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Representa una persona en la red social
 * @author Limber
 */
public class Persona implements Comparable<Persona> {
    private int id;
    private String nombre;
    private int edad;
    private List<String> intereses;
    
    /**
     * Constructor completo
     */
    public Persona(int id, String nombre, int edad, List<String> intereses) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.intereses = (intereses != null) ? new ArrayList<>(intereses) : new ArrayList<>();
    }
    
    /**
     * Constructor sin intereses
     */
    public Persona(int id, String nombre, int edad) {
        this(id, nombre, edad, new ArrayList<>());
    }
    
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public int getEdad() {
        return edad;
    }
    
    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    public List<String> getIntereses() {
        return new ArrayList<>(intereses);
    }
    
    public void setIntereses(List<String> intereses) {
        this.intereses = (intereses != null) ? new ArrayList<>(intereses) : new ArrayList<>();
    }
    
    public void agregarInteres(String interes) {
        if (interes != null && !interes.trim().isEmpty() && !intereses.contains(interes)) {
            intereses.add(interes);
        }
    }
    
    public boolean eliminarInteres(String interes) {
        return intereses.remove(interes);
    }

    public boolean tieneInteres(String interes) {
        return intereses.contains(interes);
    }
    
    public int contarInteresesComunesCon(Persona otraPersona) {
        if (otraPersona == null) return 0;
        
        int contador = 0;
        for (String interes : this.intereses) {
            if (otraPersona.tieneInteres(interes)) {
                contador++;
            }
        }
        return contador;
    }
    
    @Override
    public int compareTo(Persona otra) {
        if (otra == null) return 1;
        return Integer.compare(this.id, otra.id);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Persona persona = (Persona) obj;
        return id == persona.id;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Persona{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", intereses=" + intereses +
                '}';
    }
    
    public String toStringSimple() {
        return id + " - " + nombre + " (" + edad + " años)";
    }
    
    public String getInformacionCompleta() {
        StringBuilder sb = new StringBuilder();
        sb.append("ID: ").append(id).append("\n");
        sb.append("Nombre: ").append(nombre).append("\n");
        sb.append("Edad: ").append(edad).append(" años\n");
        sb.append("Intereses: ");
        if (intereses.isEmpty()) {
            sb.append("Ninguno");
        } else {
            sb.append(String.join(", ", intereses));
        }
        return sb.toString();
    }
}