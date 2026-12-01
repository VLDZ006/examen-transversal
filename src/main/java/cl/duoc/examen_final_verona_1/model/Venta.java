package cl.duoc.examen_final_verona_1.model;

import java.util.ArrayList;
import java.util.List;

public class Venta {
    private Comprador comprador;
    private List<Prenda> prendas;

    public Venta(Comprador comprador){
        if(comprador==null){
            throw new IllegalArgumentException("Debe seleccionar un comprador");
        }
        this.comprador = comprador;
        this.prendas = new ArrayList<>();
    }

    public Comprador getComprador(){
        return comprador;
    }

    public List<Prenda> getPrendas(){
        return new ArrayList<>(prendas);
    }

    public void agregarPrenda(Prenda prenda){
        if(prenda == null){
            throw new IllegalArgumentException("Debe seleccionar una prenda");
        }
        if(!"Disponible".equals(prenda.getEstado())){
            throw new IllegalArgumentException("Solo se pueden agregar prendas disponibles");
        }
        if(prenda.getComprador() != null && prenda.getComprador() != comprador){
            throw new IllegalArgumentException("La prenda pertenece a otro comprador");
        }
        if(prendas.contains(prenda)){
            throw new IllegalArgumentException("La prenda ya está en reserva");
        }
        prendas.add(prenda);
        comprador.agregarPrenda(prenda);
    }

    public double calcularTotal(){
        double total = 0;
        for (Prenda prenda : prendas){
            total += prenda.calcularPrecioFinal();
        }
        return total;
    }

}
