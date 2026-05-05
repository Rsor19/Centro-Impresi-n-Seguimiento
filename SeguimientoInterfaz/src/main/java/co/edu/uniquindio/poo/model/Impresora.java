package co.edu.uniquindio.poo.model;

public interface Impresora {
        void conectar();
        void desconectar();
        boolean estaConectada();
        void imprimir(Documento documento);
        String getNombre();

}
