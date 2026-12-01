package cl.duoc.examen_final_verona_1;

import cl.duoc.examen_final_verona_1.model.*;
import java.time.LocalDate;

public class PruebaModelo {
    public static void main(String[] args) {

        Comprador comprador = new Comprador(
                "12345678-9",
                "Juan",
                "Perez",
                true
        );

        Polera polera = new Polera(
                "PO-0001", "Polera básica","M",
                "Negro", "VÉRONA", LocalDate.now(),
                "Corta", "Algodón"
        );

        Pantalon pantalon = new Pantalon(
                "PA-0001", "Pantalón casual", "L",
                "Azul", "VÉRONA", LocalDate.now(),
                "Recto", "Mezclilla"
        );

        Camisa camisa = new Camisa(
                "CA-0001", "Camisa formal", "M",
                "Blanco", "VÉRONA", LocalDate.now(),
                "Redondo", "Chico"
        );

        Venta venta = new Venta(comprador);

        venta.agregarPrenda(polera);
        venta.agregarPrenda(pantalon);
        venta.agregarPrenda(camisa);

        for (Prenda prenda : venta.getPrendas()) {

            System.out.println("--------------------");
            System.out.println(prenda);
            System.out.println("Descuento: $" +
                    ((Descuento) prenda).calcularDescuento());
            System.out.println("Precio final: $" +
                    prenda.calcularPrecioFinal());
        }

        System.out.println("--------------------");
        System.out.println("TOTAL A PAGAR: $" +
                venta.calcularTotal());

        // Prueba de R1

        polera.avanzarEstado();
        System.out.println("Estado polera: " +
                polera.getEstado());

        polera.avanzarEstado();
        System.out.println("Estado polera: " +
                polera.getEstado());

        System.out.println("Prendas del comprador: " +
                comprador.getPrendas().size());
    }
}
