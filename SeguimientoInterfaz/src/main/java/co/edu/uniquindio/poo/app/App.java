package co.edu.uniquindio.poo.app;
import co.edu.uniquindio.poo.model.*;

public class App {
    public static void main(String[] args) {

        CentroImpresion centro = new CentroImpresion();

        // Crear impresoras
        Impresora laser1 = new ImpresoraLaser("Laser 1");
        Impresora inyeccion1 = new ImpresoraInyeccion("Inyeccion 1");
        Impresora impresora3D = new Impresora3D("3D 1");

        // Agregar impresoras
        centro.agregarImpresora(laser1);
        centro.agregarImpresora(inyeccion1);
        centro.agregarImpresora(impresora3D);

        // Seleccionar impresora
        centro.seleccionarImpresora(laser1);
        centro.conectarImpresora();

        // Áreas
        AreaTrabajo inventario = new Inventario();
        AreaTrabajo nomina = new Nomina();
        AreaTrabajo pedido = new Pedido();

        // Enviar documentos
        inventario.enviarDocumento(centro, "Reporte Stock");
        inventario.enviarDocumento(centro, "Reporte Junio");
        nomina.enviarDocumento(centro, "Pago Empleados");
        pedido.enviarDocumento(centro, "Orden Compra");

        // Imprimir FIFO
        centro.imprimir();
    }
}