package cl.duoc.examen_final_verona_1.model;

import java.util.ArrayList;
import java.util.List;

public class Comprador {
    private String rut;
    private String nombre;
    private String apellido;
    private boolean esSocio;

    private List<Prenda> prendas;

    public Comprador(){
        prendas = new ArrayList<>();
    }

    public Comprador(String rut, String nombre, String apellido, boolean esSocio) {
        this();
        setRut(rut);
        setNombre(nombre);
        setApellido(apellido);
        setEsSocio(esSocio);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if(this.rut != null){
            throw new IllegalArgumentException("El rut no se puede modificar una vez registrado");
        }

        if (rut == null || rut.isBlank() || rut.length() != 10) {
            throw new IllegalArgumentException("RUT inválido");
        }
        for (int i = 0; i < 8; i++) {
            if (!Character.isDigit(rut.charAt(i))) {
                throw new IllegalArgumentException("El RUT debe tener 8 números");
            }
        }
        if (rut.charAt(8) != '-') {
            throw new IllegalArgumentException("Falta el guion del RUT");
        }
        if (!Character.isDigit(rut.charAt(9)) && rut.charAt(9) != 'K' && rut.charAt(9) != 'k') {
            throw new IllegalArgumentException("Dígito verificador inválido");
        }
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("el nombre no debe estar vacio");
        }
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        if (apellido == null || apellido.isBlank()) {
            throw new IllegalArgumentException("el apellido no debe estar vacio");
        }
        this.apellido = apellido;
    }

    public boolean isEsSocio() {
        return esSocio;
    }

    public void setEsSocio(boolean esSocio) {
            this.esSocio = esSocio;
    }

    public List<Prenda> getPrendas() {
        return new ArrayList<>(prendas);
    }

    public void agregarPrenda(Prenda prenda){
        if(prenda == null){
            throw new IllegalArgumentException("La prenda no puede ser nula");
        }
        if(!"Disponible".equals(prenda.getEstado()) && prenda.getComprador() == null){
            throw new IllegalArgumentException("Solo se pueden agregar prendas en Disponibles");
        }
        if(prenda.getComprador() != null && prenda.getComprador() != this){
            throw new IllegalArgumentException("La prenda ya pertenece a otro comprador");
        }
        if(!prendas.contains(prenda)){
            prendas.add(prenda);
            prenda.setComprador(this);
        }
    }

    public double calcularTotalPrendas(){
        double total = 0;
        for (Prenda prenda : prendas){
            total += prenda.calcularPrecioFinal();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Comprador{" +
                "rut=" + rut +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", esSocio=" + esSocio +
                '}';
    }
}
