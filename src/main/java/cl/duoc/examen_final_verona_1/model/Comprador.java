package cl.duoc.examen_final_verona_1.model;

public class Comprador {
    private String rut;
    private String nombre;
    private String apellido;
    private boolean esSocio;

    public Comprador() {
    }

    public Comprador(String rut, String nombre, String apellido, boolean esSocio) {
        setRut(rut);
        setNombre(nombre);
        setApellido(apellido);
        setEsSocio(esSocio);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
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
        if(esSocio == true){
            this.esSocio = true;
            System.out.println("El comprador es socio");
        } else {
            this.esSocio = false;
            System.out.println("El comprador no es socio");
        }
    }

    @Override
    public String toString() {
        return super.toString() + "Comprador{" +
                "rut=" + rut +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", esSocio=" + esSocio +
                '}';
    }
}
