package cl.duoc.examen_final_verona_1.model;

import java.time.LocalDate;

public abstract class Prenda {
    protected String codigo;
    protected String nombre;
    protected double precio;
    protected String talla;
    protected String color;
    protected String marca;
    protected LocalDate fechaIngreso;
    protected String estado;
    protected Comprador comprador;

    public Prenda() {
    }

    public Prenda(String codigo, String nombre, double precio,String talla, String color, String marca, LocalDate fechaIngreso) {
        setCodigo(codigo);
        setNombre(nombre);
        setPrecio(precio);
        setTalla(talla);
        setColor(color);
        setMarca(marca);
        setFechaIngreso(fechaIngreso);
        setEstado("Disponible");
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        validarEdicion();
        boolean numerosValidos = true;

        if(this.codigo != null){
            throw new IllegalArgumentException("Él código no se puede modificar una vez registrado");
        }

        if (codigo == null || codigo.isBlank()
                || codigo.length() != 7
                || !(codigo.startsWith("PO-") || codigo.startsWith("PA-") || codigo.startsWith("CA-"))) {
            numerosValidos = false;
        } else {
            for (int i = 3; i < 7; i++) {
                if (!Character.isDigit(codigo.charAt(i))) {
                    numerosValidos = false;
                }
            }
        }
        if(!numerosValidos){
            throw new IllegalArgumentException("Código invalido");
        }
        this.codigo = codigo;
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        validarEdicion();
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("el nombre no debe estar vacio");
        }
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        validarEdicion();
        if (precio >0) {
            this.precio = precio;
        }else{
            throw new IllegalArgumentException("el precio debe ser arriba de 0 sin estar vacio");
        }
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        validarEdicion();
        if(talla == null || !(talla.equals("S") || talla.equals("M") || talla.equals("L"))){
            throw new IllegalArgumentException("La talla debe ser S, M o L");
        }
        this.talla = talla;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        validarEdicion();
        if (color == null || color.isBlank()) {
            throw new IllegalArgumentException("el color no puede estar vacio");
        }
        this.color = color;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        validarEdicion();
        if (marca == null || marca.isBlank()) {
            throw new IllegalArgumentException("la marca no debe estar vacia");
        }
        this.marca = marca;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        validarEdicion();
        if (fechaIngreso == null || fechaIngreso.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha ingreso no puede ser nula ni ser futura");
        } else {
            this.fechaIngreso = fechaIngreso;
        }

    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        validarEdicion();
        if (estado == null || estado.isBlank()) {
            throw new IllegalArgumentException("El estado no puede estar vacío");
        } else if (estado.equals("Disponible") || estado.equals("Reservada") || estado.equals("Vendida")) {
            this.estado = estado;
        } else {
            throw new IllegalArgumentException("Estado inválido: debe ser Disponible, Reservada o Vendida");
        }
    }

    public Comprador getComprador() {
        return comprador;
    }

    public void setComprador(Comprador comprador) {
        validarEdicion();
        this.comprador = comprador;
    }

    public void avanzarEstado(){
        if("Disponible".equals(estado)){
            estado = "Reservada";
        } else if ("Reservada".equals(estado)) {
            estado = "Vendida";
        }else {
            throw new IllegalArgumentException("La prenda ya esta vendida o no tiene un estado validó");
        }
    }

    protected void validarEdicion(){
        if ("Vendida".equals(estado)) {
            throw new IllegalArgumentException("No se puede modificar una prenda vendida");
        }
    }


    @Override
    public String toString() {
        return "Prenda{" +
                "codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", talla='" + talla + '\'' +
                ", color='" + color + '\'' +
                ", marca='" + marca + '\'' +
                ", fechaIngreso=" + fechaIngreso +
                ", estado='" + estado + '\'' +
                '}';
    }

    public abstract double calcularPrecioFinal();
}
