package modelo;

public class Paciente {
    
    private int id;
    private String nombre;
    private int edad;
    private boolean epsActiva;
    private boolean comunidadVulnerable;

    public Paciente(int id, String nombre, int edad, boolean epsActiva, boolean comunidadVulnerable) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.epsActiva = epsActiva;
        this.comunidadVulnerable = comunidadVulnerable;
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

    public boolean isEpsActiva() {
        return epsActiva;
    }

    public void setEpsActiva(boolean epsActiva) {
        this.epsActiva = epsActiva;
    }

    public boolean isComunidadVulnerable() {
        return comunidadVulnerable;
    }

    public void setComunidadVulnerable(boolean comunidadVulnerable) {
        this.comunidadVulnerable = comunidadVulnerable;
    }
    
    
    
}
