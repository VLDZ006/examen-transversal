package cl.duoc.examen_final_verona_1.model;

import java.time.LocalDate;

public abstract class Prenda {
    protected String codigo;
    protected String nombre;
    protected double precio;
    protected String color;
    protected String marca;
    protected LocalDate fechaIngreso;
    protected String estado;

    public Prenda() {
    }

    public Prenda(String codigo, String nombre, double precio, String color, String marca, LocalDate fechaIngreso, String estado) {
        setCodigo(codigo);
        setNombre(nombre);
        setPrecio(precio);
        setColor(color);
        setMarca(marca);
        setFechaIngreso(fechaIngreso);
        setEstado("Disponible");
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        boolean numerosValidos = true;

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

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio >0) {
            this.precio = precio;
        }else{
            throw new IllegalArgumentException("el precio debe ser arriba de 0 sin estar vacio");
        }
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        if (color == null || color.isBlank()) {
            throw new IllegalArgumentException("el color no puede estar vacio");
        }
        this.color = color;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.isBlank()) {
            throw new IllegalArgumentException("la marca no debe estar vacia");
        }
        this.marca = marca;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        {
            if (fechaIngreso == null || fechaIngreso.isAfter(LocalDate.now())) {
            } else {
                this.fechaIngreso = fechaIngreso;
            }
        }
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || estado.isBlank()) {
            System.out.println("Estado inválido");
        } else if (estado.equals("Disponible") || estado.equals("Reservada") || estado.equals("Vendida")) {
            this.estado = estado;
            System.out.println("Estado actualizado");
        } else {
            System.out.println("Estado inválido");
        }
    }



    @Override
    public String toString() {
        return "Prenda{" +
                "codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", color='" + color + '\'' +
                ", marca='" + marca + '\'' +
                ", fechaIngreso=" + fechaIngreso +
                ", estado='" + estado + '\'' +
                '}';
    }

    public abstract double calcularPrecioFinal();
}
