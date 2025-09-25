package co.edu.uniquindio.poo;

import javax.swing.*;

public class Empresa {

    private String nombre, nit;
    private int numConductores, numBuses;

    private Bus []listBuses;
    private Conductor []listConductors;

    public Empresa (String nombre, String nit) {
        this.nombre = nombre;
        this.nit = nit;
        listBuses = new Bus [30];
        listConductors = new Conductor [50];
        numConductores = 0;
        numBuses = 0;
    }

    // ----------------------------------------------------- Funcionalidades -------------------------------------------

    public void asignarConductor(Conductor conductor) {
        if (numConductores < 50) {
            listConductors[numConductores] = conductor;
            numConductores++;
        }else{
            System.out.println("No se puede asignar el Conductor");
        }
    }

    public Conductor buscarConductorPorId (String id) {
        for (int i = 0; 1 < numConductores; i++) {
            if (listConductors[i].getId().equals(id)) {
                return listConductors[i];
            }
        }
        return null;
    }

    public Bus buscarBusPorPlaca(String placa) {
        for (int i = 0; 1 < numBuses; i++) {
            if (listBuses[i].getPlaca().equals(placa)) {
                return listBuses[i];
            }
        }
        return null;
    }

    public void asignarBusAConductor (String placa, String id){
        Bus bus = (buscarBusPorPlaca(placa));
        Conductor conductor = (buscarConductorPorId(id));
        if (conductor != null && bus != null) {
            if (bus.getModelo().equalsIgnoreCase("intermunicipal")) {
                
            }
        }

    }

    // ----------------------------------------------------- CRUD Conductor --------------------------------------------

    public boolean agregarConductor (String id, String nombre, String licencia, int aniosExperiencia) {

        Conductor nuevoConductor = new Conductor (id, nombre, licencia, aniosExperiencia);

        for (int i = 0; i < listConductors.length; i++) {
            if (listConductors[i] == null && listConductors[i].getId().equals(id)) {
                return false;
            }
        }

        for (int i = 0; i < listConductors.length; i++) {
            if (listConductors[i] == null) {
                listConductors[i] = nuevoConductor;
                return true;
            }
        }
        return false;
    }

    private int ObtenerPosicionConductor (String id) {
        for (int i = 0; i < listConductors.length; i++) {
            if (listConductors[i] == null && listConductors[i].getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    public boolean eliminarConductor (String id) {
        for (int i = 0; i < listConductors.length; i++) {

            int indexConductor = ObtenerPosicionConductor (id);

            if (indexConductor == -1) return false;
            listConductors[indexConductor] = null;
            return true;
        }
        return false;
    }

    public boolean actualizarConductor (String id, String nombre, String licencia, int aniosExperiencia) {
        int indexConductor = ObtenerPosicionConductor (id);
        if (indexConductor == -1) return false;

        Conductor actualConductor = listConductors[indexConductor];

        actualConductor.setNombre(nombre);
        actualConductor.setLicencia(licencia);
        actualConductor.setAniosExperiencia(aniosExperiencia);
        return true;
    }

    public Conductor obtenerListaConductor (String id) {
        int indexConductor = ObtenerPosicionConductor (id);
        if (indexConductor == -1) return null;
        return listConductors[indexConductor];
    }


    // ------------------------------------------------------- CRUD Bus ------------------------------------------------


    public boolean agregarBus (String placa, String modelo, String tipo, int capPasajeros){

        Bus nuevoBus = new Bus(placa, modelo, tipo, capPasajeros);

        for (int i = 0; i < listBuses.length; i++) {
            if (listBuses[i] == null && listBuses[i].getPlaca().equals(placa)) {
                return false;
            }
        }

        for (int i = 0; i < listBuses.length; i++) {
            if (listBuses[i] == null){
                listBuses[i] = nuevoBus;
                return true;
            }
        }
        return false;
    }


    private int obtenerPosicionBus (String placa) {
        for (int i = 0; i < listBuses.length; i++) {
            if( listBuses[i] == null && listBuses[i].getPlaca().equals(placa)){
                return i;
            }
        }
        return -1;
    }

    public boolean eliminarBus (String placa){
        int indexBus = obtenerPosicionBus (placa);

        if(indexBus == -1) return false;
        listBuses[indexBus] = null;
        return true;
    }

    public boolean actualizarBus (String placa, String modelo, int capPasajeros){
        int indexBus = obtenerPosicionBus (placa);
        if(indexBus == -1) return false;

        Bus actualBus = listBuses[indexBus];

        actualBus.setPlaca(placa);
        actualBus.setModelo(modelo);
        actualBus.setCapPasajeros(capPasajeros);
        return true;
    }

    public Bus obbtenerListaBuses(String placa){
        int indexBus = obtenerPosicionBus (placa);
        if (indexBus == -1) return null;
        return listBuses[indexBus];
    }


    // ------------------------------------------------------- Getter and Setter ---------------------------------------

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Conductor[] getListConductors() {
        return listConductors;
    }

    public void setListConductors(Conductor[] listConductors) {
        this.listConductors = listConductors;
    }
    public Bus[] getListBuses() {
        return listBuses;
    }

    public void setListBuses(Bus[] listBuses) {
        this.listBuses = listBuses;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }
}
