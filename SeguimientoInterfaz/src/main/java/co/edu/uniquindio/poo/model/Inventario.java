package co.edu.uniquindio.poo.model;

public class Inventario implements AreaTrabajo {

    @Override
    public void enviarDocumento(CentroImpresion centro, String nombreDoc) {
        centro.agregarDocumento(new Documento(nombreDoc, getNombre()));
    }

    @Override
    public String getNombre() {
        return "Inventario";
    }
}
