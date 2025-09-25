package co.edu.uniquindio.poo;

public class Conductor {

    private String id, nombre, licencia;
    private int aniosExperiencia;

    public Conductor(String id, String nombre, String licencia, int aniosExperiencia) {
        this.id = id;
        this.nombre = nombre;
        this.licencia = licencia;
        this.aniosExperiencia = aniosExperiencia;
    }



    // -------------------------------------------------- Getter and Setter -------------------------------------------

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLicencia() {
        return licencia;
    }

    public void setLicencia(String licencia) {
        this.licencia = licencia;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(int aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }
}
