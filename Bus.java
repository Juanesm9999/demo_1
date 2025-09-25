package co.edu.uniquindio.poo;

public class Bus {

    private String placa, modelo, tipo;
    private int capPasajeros;
    private Conductor conductor;

    public Bus(String placa, String modelo, String tipo, int capPasajeros) {
        this.placa = placa;
        this.modelo = modelo;
        this.capPasajeros = capPasajeros;
        this.tipo = tipo;
    }

    // ----------------------------------------

    public void asignarConductor (Conductor conductor) {
        this.conductor = conductor;
    }

    public Conductor getConductor() {
        return conductor;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getCapPasajeros() {
        return capPasajeros;
    }

    public void setCapPasajeros(int capPasajeros) {
        this.capPasajeros = capPasajeros;
    }
}
