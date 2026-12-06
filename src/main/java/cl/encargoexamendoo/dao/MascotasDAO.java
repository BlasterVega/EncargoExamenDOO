package cl.encargoexamendoo.dao;

import cl.encargoexamendoo.database.ConnectDB;
import cl.encargoexamendoo.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MascotasDAO implements MascotasDAOint {
    @Override
    public List<Mascota> ListarMascotas() throws PersistenciaException, SQLException {
        List<Mascota> mascotas = new ArrayList<>();
        Mascota mascota;
        String sql = "SELECT * FROM mascota;";
        try (Connection con = ConnectDB.getConnection()){
            Statement stm = con.createStatement();
            ResultSet rs = stm.executeQuery(sql);
            while (rs.next()){
                if (rs.getInt("tipo_mascota") == 1){      //TODO conviene tener una columna para el tipo de mascota pq tiene que existir el objeto para usar instanceof
                    mascota = new Perro(rs.getString("cod_ficha"),rs.getInt("tipo_mascota"),
                            rs.getString("nombre"),rs.getInt("edad"),rs.getDouble("peso"),
                            rs.getString("estado"),rs.getString("raza"),rs.getString("tamanio"));
                    mascotas.add(mascota);
                }
                if (rs.getInt("tipo_mascota") == 2){
                    mascota = new Gato(rs.getString("cod_ficha"),rs.getInt("tipo_mascota"),
                            rs.getString("nombre"),rs.getInt("edad"),rs.getDouble("peso"),
                            rs.getString("estado"),rs.getString("tipo_pelaje"),
                            rs.getBoolean("chip"));
                    mascotas.add(mascota);
                }
                if (rs.getInt("tipo_mascota") == 3){
                    mascota = new Exotico(rs.getString("cod_ficha"),rs.getInt("tipo_mascota"),
                            rs.getString("nombre"),rs.getInt("edad"),
                            rs.getDouble("peso"),rs.getString("estado"),
                            rs.getString("especie"));
                    mascotas.add(mascota);
                }
            }
        } catch (SQLException sqle){
            throw new PersistenciaException("No se pudo listar las mascotas");

        }
        return mascotas;
    }

    @Override
    public void AgregarMascotas(Mascota mascota) throws PersistenciaException {
        try (Connection con = ConnectDB.getConnection()){
            PreparedStatement ps = null;
            if (mascota instanceof Perro) {
                ps = con.prepareStatement("INSERT INTO mascota(nombre,edad,peso,raza,tamanio VALUES (?,?,?,?,?);");
                ps.setString(1, mascota.getNombre());
                ps.setInt(2,mascota.getEdad());
                ps.setDouble(3,mascota.getPeso());
                ps.setString(4, ((Perro) mascota).getRaza());
                ps.setString(5, ((Perro) mascota).getTamanio());
                ps.executeUpdate();
            }
            if (mascota instanceof Gato) {
                ps = con.prepareStatement("INSERT INTO mascota(nombre,edad,peso,tipo_pelaje,chip)");
                ps.setString(1, mascota.getNombre());
                ps.setInt(2,mascota.getEdad());
                ps.setDouble(3,mascota.getPeso());
                ps.setString(4, ((Gato) mascota).getTipoPelaje());
                ps.setBoolean(5, ((Gato) mascota).isTieneChip());
                ps.executeUpdate();
            }
            if (mascota instanceof Exotico) {
                ps = con.prepareStatement("INSERT INTO mascota(nombre,edad,peso,especie) VALUES (?,?,?,?);");
                ps.setString(1, mascota.getNombre());
                ps.setInt(2, mascota.getEdad());
                ps.setDouble(3, mascota.getPeso());
                ps.setString(4, ((Exotico) mascota).getEspecie());
                ps.executeUpdate();
            }
        }catch (SQLException sqle){

            throw new PersistenciaException("No se pudo agregar la mascota");

        }
    }
    @Override
    public void ActualizarMascota(Mascota mascota)throws PersistenciaException {
        PreparedStatement ps = null;
        try (Connection con = ConnectDB.getConnection()){
            ps = con.prepareStatement("UPDATE mascota(nombre,edad,peso) SET nombre = ?,edad = ?, peso = ?");
            if (mascota instanceof Perro){
                ps = con.prepareStatement("UPDATE mascota(nombre,edad,peso,raza,tamanio) SET nombre = ?,edad = ?, peso = ?,raza = ?,tamanio = ?;");
                ps.setString(1, mascota.getNombre());
                ps.setInt(2, mascota.getEdad());
                ps.setDouble(3, mascota.getPeso());
            }
            if (mascota instanceof Gato){
                ps = con.prepareStatement("UPDATE mascota(nombre,edad,peso) SET nombre = ?,edad = ?, peso = ?");
                ps.setString(1, mascota.getNombre());
                ps.setInt(2, mascota.getEdad());
                ps.setDouble(3, mascota.getPeso());
            }
            if (mascota instanceof Exotico){
                ps = con.prepareStatement("UPDATE mascota(nombre,edad,peso) SET nombre = ?,edad = ?, peso = ?");
                ps.setString(1, mascota.getNombre());
                ps.setInt(2, mascota.getEdad());
                ps.setDouble(3, mascota.getPeso());
            }
        } catch (SQLException sqle) {
            throw new PersistenciaException("No se pudo actualizar la mascota");

        }
    }
    @Override
    public void EliminarMascota(String codFicha)throws PersistenciaException {
        try (Connection con = ConnectDB.getConnection()){
            PreparedStatement ps = con.prepareStatement("DELETE FROM mascota WHERE cod_ficha = ?;");
            ps.setString(1,codFicha);
            ps.executeUpdate();
        }catch (SQLException sqle){
            throw new PersistenciaException("No se pudo eliminar la mascota");

        }
    }

    //Tutor
    @Override
    public void InsertarTutor(Tutor tutor) throws PersistenciaException {
        PreparedStatement ps = null;
        try (Connection con = ConnectDB.getConnection()){
            ps = con.prepareStatement("INSERT INTO tutor(rut,nombre_completo,telefono) VALUES (?,?,?);");
            ps.setString(1,tutor.getRut());
            ps.setString(2,tutor.getNombreCompleto());
            ps.setInt(3,tutor.getTelefono());
            ps.executeUpdate();
        }catch (SQLException sqle){
            throw new PersistenciaException("No se pudo agregar el tutor");

        }
    }

    @Override
    public boolean ActualizarTutor(Tutor tutor) throws PersistenciaException {
        String sql = "UPDATE tutor SET nombre_completo = ?,  telefono = ?, cantMascota = ?  WHERE rut = ?";
        try (Connection con = ConnectDB.getConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, tutor.getNombreCompleto());
            ps.setInt(2, tutor.getTelefono());
            ps.setInt(3,tutor.getCantMascota());
            ps.setString(4, tutor.getRut());
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            throw new PersistenciaException("No se Puedo conectar la Base de Dato. ", e);
        }
    }

    @Override
    public void EliminarTutor(String rut) throws PersistenciaException {

    }

    public List<Tutor> ListarTutores() throws PersistenciaException {
        Statement stm = null;
        ResultSet rs = null;
        String sql = "SELECT * FROM tutor;";
        Tutor tutor;
        List<Tutor> tutores = new ArrayList<>();
        try (Connection con = ConnectDB.getConnection()){
            stm = con.createStatement();
            rs = stm.executeQuery(sql);
            while (rs.next()){
                tutor = new Tutor(rs.getString("rut"),rs.getString("nombre_completo"),rs.getInt("telefono"));
                tutores.add(tutor);
            }
        }
        catch (SQLException sqle){
            throw new PersistenciaException("No se pudieron listar los tutores");
        }
        return tutores;
    }
}
