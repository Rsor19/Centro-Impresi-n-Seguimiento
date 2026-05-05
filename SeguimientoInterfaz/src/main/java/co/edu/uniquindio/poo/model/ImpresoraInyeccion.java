package co.edu.uniquindio.poo.model;

public class ImpresoraInyeccion implements Impresora{

        private boolean conectada;
        private String nombre;

        public ImpresoraInyeccion(String nombre) {
            this.nombre = nombre;
        }

        @Override
        public void conectar() {
            conectada = true;
            System.out.println(nombre + " (Inyección) conectada");
        }

        @Override
        public void desconectar() {
            conectada = false;
            System.out.println(nombre + " (Inyección) desconectada");
        }

        @Override
        public boolean estaConectada() {
            return conectada;
        }

        @Override
        public void imprimir(Documento documento) {
            if (conectada) {
                System.out.println("INYECCIÓN -> " + documento.getNombre() +
                        " | Área: " + documento.getAreaOrigen());
            } else {
                System.out.println("La impresora está desconectada");
            }
        }

        @Override
        public String getNombre() {
            return nombre;
        }

}
