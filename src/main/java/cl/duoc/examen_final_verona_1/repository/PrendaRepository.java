package cl.duoc.examen_final_verona_1.repository;

import cl.duoc.examen_final_verona_1.model.*;
import cl.duoc.examen_final_verona_1.utils.Conexion;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class PrendaRepository {

    private Connection coneLocal;

    public PrendaRepository() {
    }

    public boolean agregarPrenda(Prenda p) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            if (p.getComprador() == null) {
                return false;
            }
            String sql = "INSERT INTO prenda VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, p.getCodigo());
            if (p instanceof Polera) {
                ps.setString(2, "Polera");
            }else if (p instanceof Pantalon) {
                ps.setString(2, "Pantalon");
            }else if (p instanceof Camisa) {
                ps.setString(2, "Camisa");
            }
            ps.setString(3, p.getNombre());
            ps.setDouble(4, p.getPrecio());
            ps.setString(5, p.getTalla());
            ps.setString(6, p.getColor());
            ps.setString(7, p.getMarca());
            ps.setDate(8, Date.valueOf(p.getFechaIngreso()));
            ps.setString(9, p.getEstado());
            ps.setString(10, p.getComprador().getRut());

            if (p instanceof Polera po) {
                ps.setString(11, po.getTipoManga());
                ps.setString(12, po.getMaterial());
                ps.setNull(13, Types.VARCHAR);
                ps.setNull(14, Types.VARCHAR);
                ps.setNull(15, Types.VARCHAR);
                ps.setNull(16, Types.VARCHAR);
            }else if (p instanceof Pantalon pa) {
                ps.setNull(11, Types.VARCHAR);
                ps.setNull(12, Types.VARCHAR);
                ps.setString(13, pa.getTipoCorte());
                ps.setString(14, pa.getTipoTela());
                ps.setNull(15, Types.VARCHAR);
                ps.setNull(16, Types.VARCHAR);
            }else if (p instanceof Camisa ca) {
                ps.setNull(11, Types.VARCHAR);
                ps.setNull(12, Types.VARCHAR);
                ps.setNull(13, Types.VARCHAR);
                ps.setNull(14, Types.VARCHAR);
                ps.setString(15, ca.getTipoCuello() );
                ps.setString(16, ca.getTipoBoton());
            }
            int i = ps.executeUpdate();
            if (i == 1) {
                resp = true;
            }
        }catch (Exception ex){
            System.out.println(ex.getMessage());
        }finally{
            coneLocal.close();
        }
        return resp;
    }


    public boolean modificarPrenda(Prenda p) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "UPDATE prenda SET tipo=?,nombre=?,precio=?, talla=?,color=?,marca=?,fecha_ingreso=?,estado=?, rut_comprador=?,tipo_manga=?,material=?,tipo_corte=?,tipo_tela=?,tipo_cuello=?,tipo_boton=? WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            if (p instanceof Polera) {
                ps.setString(1, "Polera");
            }else if (p instanceof Pantalon) {
                ps.setString(1, "Pantalon");
            }else if (p instanceof Camisa) {
                ps.setString(1, "Camisa");
            }
            ps.setString(2, p.getNombre());
            ps.setDouble(3, p.getPrecio());
            ps.setString(4, p.getTalla());
            ps.setString(5, p.getColor());
            ps.setString(6, p.getMarca());
            ps.setDate(7, Date.valueOf(p.getFechaIngreso()));
            ps.setString(8, p.getEstado());
            ps.setString(9, p.getComprador().getRut());

            if (p instanceof Polera po) {
                ps.setString(10, po.getTipoManga());
                ps.setString(11, po.getMaterial());
                ps.setNull(12, Types.VARCHAR);
                ps.setNull(13, Types.VARCHAR);
                ps.setNull(14, Types.VARCHAR);
                ps.setNull(15, Types.VARCHAR);
            }else if (p instanceof Pantalon pa) {
                ps.setNull(10, Types.VARCHAR);
                ps.setNull(11, Types.VARCHAR);
                ps.setString(12, pa.getTipoCorte());
                ps.setString(13, pa.getTipoTela());
                ps.setNull(14, Types.VARCHAR);
                ps.setNull(15, Types.VARCHAR);
            }else if (p instanceof Camisa ca) {
                ps.setNull(10, Types.VARCHAR);
                ps.setNull(11, Types.VARCHAR);
                ps.setNull(12, Types.VARCHAR);
                ps.setNull(13, Types.VARCHAR);
                ps.setString(14, ca.getTipoCuello() );
                ps.setString(15, ca.getTipoBoton());
            }
            ps.setString(16, p.getCodigo());

            int i = ps.executeUpdate();
            if (i == 1) {
                resp = true;
            }
        }catch (Exception ex){
            System.out.println(ex.getMessage());
        }finally{
            coneLocal.close();
        }
        return resp;
    }

    public boolean eliminarPrenda (String codigo) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "DELETE FROM prenda WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, codigo);
            int i = ps.executeUpdate();
            if (i == 1) {
                resp = true;
            }
        }catch (Exception ex){
            System.out.println(ex.getMessage());
        }finally{
            coneLocal.close();
        }
        return resp;
    }

    public ArrayList<Prenda> obtenerPrendas() throws SQLException {
        ArrayList<Prenda> prendas = new ArrayList<>();
        try{
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM prenda";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Prenda p;
                String codigo = rs.getString(1);
                String tipo = rs.getString(2);
                String nombre = rs.getString(3);
                double precio = rs.getDouble(4);
                String talla = rs.getString(5);
                String color = rs.getString(6);
                String marca = rs.getString(7);
                LocalDate fecha = rs.getDate(8).toLocalDate();

                if (tipo.equals("Polera")) {
                    p = new Polera(codigo, nombre, precio, talla, color, marca, fecha, rs.getString(11), rs.getString(12));
                }else if (tipo.equals("Pantalon")) {
                    p = new Pantalon(codigo, nombre, precio, talla, color, marca, fecha, rs.getString(13), rs.getString(14));
                }else{
                    p = new Camisa(codigo, nombre, precio, talla, color, marca, fecha, rs.getString(15), rs.getString(16));
                }

                CompradorRepository cr = new CompradorRepository();
                Comprador c = cr.obtenerComprador(rs.getString(10));

                if (c != null){
                    c.agregarPrenda(p);
                }
                String estadoBD = rs.getString(9);
                while (!p.getEstado().equals(estadoBD)) {
                    p.avanzarEstado();
                }
                prendas.add(p);
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        }finally{
            coneLocal.close();
        }
        return prendas;
    }


    public Prenda obtenerPrenda(String codigo) throws SQLException {
        Prenda p = null;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM prenda WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String tipo = rs.getString(2);
                String nombre = rs.getString(3);
                double precio = rs.getDouble(4);
                String talla = rs.getString(5);
                String color = rs.getString(6);
                String marca = rs.getString(7);
                LocalDate fecha = rs.getDate(8).toLocalDate();

                if (tipo.equals("Polera")) {
                    p = new Polera(codigo, nombre, precio, talla, color, marca, fecha, rs.getString(11), rs.getString(12));
                } else if (tipo.equals("Pantalon")) {
                    p = new Pantalon(codigo, nombre, precio, talla, color, marca, fecha, rs.getString(13), rs.getString(14));
                } else {
                    p = new Camisa(codigo, nombre, precio, talla, color, marca, fecha, rs.getString(15), rs.getString(16));
                }

                CompradorRepository cr = new CompradorRepository();
                Comprador c = cr.obtenerComprador(rs.getString(10));

                if (c != null) {
                    c.agregarPrenda(p);
                }
                String estadoBD = rs.getString(9);
                while (!p.getEstado().equals(estadoBD)) {
                    p.avanzarEstado();
                }
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return p;
    }

}
