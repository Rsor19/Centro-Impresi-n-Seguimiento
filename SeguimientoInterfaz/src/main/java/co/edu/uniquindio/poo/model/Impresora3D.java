package co.edu.uniquindio.poo.model;

public class Impresora3D implements Impresora {

        private boolean conectada;
        private String nombre;

        public Impresora3D(String nombre) {
            this.nombre = nombre;
        }

        @Override
        public void conectar() {
            conectada = true;
            System.out.println(nombre + " (3D) conectada");
        }

        @Override
        public void desconectar() {
            conectada = false;
            System.out.println(nombre + " (3D) desconectada");
        }

        @Override
        public boolean estaConectada() {
            return conectada;
        }

        @Override
        public void imprimir(Documento documento) {
            if (conectada) {
                System.out.println("3D -> " + documento.getNombre() +
                        " | Área: " + documento.getAreaOrigen());
            }
        }

        @Override
        public String getNombre() {
            return nombre;
        }

}
