package co.edu.uniquindio.poo.model;

public class Documento {
    private String nombre;
    private String areaOrigen;

    public Documento(String nombre, String areaOrigen) {
        this.nombre = nombre;
        this.areaOrigen = areaOrigen;
    }

    public String getNombre() {
        return nombre;
    }

    public String getAreaOrigen() {
        return areaOrigen;
    }
}
