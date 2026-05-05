package co.edu.uniquindio.poo.model;
import java.util.List;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.Queue;

public class CentroImpresion {
    private List<Impresora> impresoras = new ArrayList<>();
    private Queue<Documento> cola = new LinkedList<>();
    private Impresora impresoraActiva;

    public void agregarImpresora(Impresora impresora) {
        impresoras.add(impresora);
    }

    public void seleccionarImpresora(Impresora impresora) {
        if (impresoras.contains(impresora)) {
            this.impresoraActiva = impresora;
            System.out.println("Impresora seleccionada: " + impresora.getNombre());
        } else {
            System.out.println("La impresora no está registrada");
        }
    }

    public void conectarImpresora() {
        if (impresoraActiva != null) {
            impresoraActiva.conectar();
        }
    }

    public void desconectarImpresora() {
        if (impresoraActiva != null) {
            impresoraActiva.desconectar();
        }
    }

    public void verEstado() {
        if (impresoraActiva != null) {
            System.out.println(
                    impresoraActiva.estaConectada() ? "Conectada" : "Desconectada"
            );
        }
    }

    public void agregarDocumento(Documento doc) {
        cola.add(doc);
    }

    public void imprimir() {
        if (impresoraActiva == null || !impresoraActiva.estaConectada()) {
            System.out.println("No hay impresora activa o está desconectada");
            return;
        }

        while (!cola.isEmpty()) {
            Documento doc = cola.poll();
            impresoraActiva.imprimir(doc);
        }
    }
}
