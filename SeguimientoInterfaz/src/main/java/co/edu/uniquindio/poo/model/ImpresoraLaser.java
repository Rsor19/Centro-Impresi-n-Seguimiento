package co.edu.uniquindio.poo.model;

public class ImpresoraLaser implements Impresora{

        private boolean conectada;
        private String nombre;

        public ImpresoraLaser(String nombre) {
            this.nombre = nombre;
        }

        @Override
        public void conectar() {
            conectada = true;
            System.out.println(nombre + " conectada");
        }

        @Override
        public void desconectar() {
            conectada = false;
            System.out.println(nombre + " desconectada");
        }

        @Override
        public boolean estaConectada() {
            return conectada;
        }

        @Override
        public void imprimir(Documento documento) {
            if (conectada) {
                System.out.println("Laser: " + documento.getNombre() +
                        " \nÁrea: " + documento.getAreaOrigen());
            } else {
                System.out.println("La impresora está desconectada");
            }
        }

        @Override
        public String getNombre() {
            return nombre;
        }

}
