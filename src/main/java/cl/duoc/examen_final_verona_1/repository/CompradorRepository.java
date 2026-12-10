package cl.duoc.examen_final_verona_1.repository;

import cl.duoc.examen_final_verona_1.model.Comprador;
import cl.duoc.examen_final_verona_1.utils.Conexion;

import java.sql.*;
import java.util.ArrayList;


public class CompradorRepository {

    private Connection coneLocal;

    public CompradorRepository() {
    }

    public boolean agregarComprador(Comprador c) throws SQLException{
        boolean resp = false;

        try {

            coneLocal = new Conexion().getCone();
            String sql = "INSERT INTO comprador VALUES (?,?,?,?)";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, c.getRut());
            ps.setString(2, c.getNombre());
            ps.setString(3, c.getApellido());
            ps.setBoolean(4, c.isEsSocio());

            int i = ps.executeUpdate();

            if (i == 1) {
                resp = true;
            }
        } catch (SQLException ex) {
            System.err.println(ex.getMessage());

        }finally {
            coneLocal.close();
        }
        return resp;
    }

    public boolean modificarComprador (Comprador c) throws SQLException{
        boolean resp = false;

        try {

            coneLocal = new Conexion().getCone();
            String sql = "UPDATE comprador SET (nombre=?,apellido=?,es_socio=? WHERE rut=?)";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, c.getRut());
            ps.setString(2, c.getNombre());
            ps.setString(3, c.getApellido());
            ps.setBoolean(4, c.isEsSocio());

            int i = ps.executeUpdate();

            if (i == 1) {
                resp = true;
            }
        } catch (SQLException ex) {
            System.err.println(ex.getMessage());

        }finally {
            coneLocal.close();
        }
        return resp;

    }


    public boolean eliminarComprador (String rut) throws SQLException{
        boolean resp = false;

        try {

            coneLocal = new Conexion().getCone();
            String sql = "DELETE FROM comprador WHERE rut=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, rut);

            int i = ps.executeUpdate();

            if (i == 1) {
                resp = true;
            }
        } catch (SQLException ex) {
            System.err.println(ex.getMessage());

        }finally {
            coneLocal.close();
        }
        return resp;
    }

    public ArrayList<Comprador> obtenerCompradores() throws SQLException{
        ArrayList<Comprador> compradores = new ArrayList<>();
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM comprador";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Comprador c = new Comprador (rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4));
                compradores.add(c);
            }
        }catch (SQLException ex) {
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return compradores;
    }

    public Comprador obtenerComprador (String rut) throws SQLException{

        Comprador c = null;
        try{
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM comprador WHERE rut=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, rut);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {

                c = new Comprador (rs.getString(1), rs.getString(2), rs.getString(3), rs.getBoolean(4));
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());

        }finally {
            coneLocal.close();
        }
        return c;
    }


}
