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
            sqle.printStackTrace();
            throw new PersistenciaException("No se pudo listar las mascotas");

        }
        return mascotas;
    }

    @Override
    public void AgregarMascotas(Mascota mascota) throws PersistenciaException {
        try (Connection con = ConnectDB.getConnection()){
            if (mascota instanceof Perro perro) {
                String sql = "INSERT INTO mascota(cod_ficha, tipo_mascota, nombre, edad, peso, estado, rut_tutor, raza, tamanio) VALUES (?,?,?,?,?,?,?,?,?)";
                try(PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, perro.getCodigoFicha());
                    ps.setInt(2, 1);
                    ps.setString(3, perro.getNombre());
                    ps.setInt(4, perro.getEdad());
                    ps.setDouble(5, perro.getPeso());
                    ps.setString(6, perro.getEstado());
                    ps.setString(7, perro.getRut());
                    ps.setString(8, perro.getRaza());
                    ps.setString(9, perro.getTamanio());
                    ps.executeUpdate();
                } catch (SQLException e) {
                    throw new PersistenciaException("Error a Insertar Perro.",e);
                }
            }else if (mascota instanceof Gato gato) {
                String sql = "INSERT INTO mascota(cod_ficha, tipo_mascota, nombre, edad, peso, estado, rut_tutor, tipo_pelaje, chip) VALUES (?,?,?,?,?,?,?,?,?);";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, gato.getCodigoFicha());
                    ps.setInt(2, 2);
                    ps.setString(3, gato.getNombre());
                    ps.setInt(4, gato.getEdad());
                    ps.setDouble(5, gato.getPeso());
                    ps.setString(6, gato.getEstado());
                    ps.setString(7, gato.getRut());
                    ps.setString(8, gato.getTipoPelaje());
                    ps.setBoolean(9, gato.isTieneChip());
                    ps.executeUpdate();
                } catch (SQLException e) {
                    throw new PersistenciaException("Error a Insertar Gato.",e);}
            }else if (mascota instanceof Exotico exotico) {
                String sql = "INSERT INTO mascota(cod_ficha, tipo_mascota, nombre, edad, peso, estado, rut_tutor, especie) VALUES (?,?,?,?,?,?,?,?);";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, exotico.getCodigoFicha());
                    ps.setInt(2, 3);
                    ps.setString(3, exotico.getNombre());
                    ps.setInt(4, exotico.getEdad());
                    ps.setDouble(5, exotico.getPeso());
                    ps.setString(6, exotico.getEstado());
                    ps.setString(7, exotico.getRut());
                    ps.setString(8, exotico.getEspecie());
                    ps.executeUpdate();
                }catch (SQLException e){
                    throw new PersistenciaException("Error a Insertar Exotico. " + e);
                }
            }
        }catch (SQLException sqle){
            sqle.printStackTrace();
            throw new PersistenciaException("No se pudo agregar la mascota");
        }
    }

    @Override
    public void ActualizarMascota(Mascota mascota)throws PersistenciaException {
        try (Connection con = ConnectDB.getConnection()) {
            if (mascota instanceof Perro perro) {
                String sql = "UPDATE mascota SET nombre = ?, edad = ?, peso = ?, estado = ?, raza = ?, tamanio = ? WHERE cod_ficha = ?;";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, perro.getNombre());
                    ps.setInt(2, perro.getEdad());
                    ps.setDouble(3, perro.getPeso());
                    ps.setString(4, perro.getEstado());
                    ps.setString(5, perro.getRaza());
                    ps.setString(6, perro.getTamanio());
                    ps.setString(7, perro.getCodigoFicha());
                    ps.executeUpdate();
                }
            } else if (mascota instanceof Gato gato) {
                String sql = "UPDATE mascota SET nombre = ?, edad = ?, peso = ?, estado = ?, tipo_pelaje = ?, chip = ? WHERE cod_ficha = ?;";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, gato.getNombre());
                    ps.setInt(2, gato.getEdad());
                    ps.setDouble(3, gato.getPeso());
                    ps.setString(4, gato.getEstado());
                    ps.setString(5, gato.getTipoPelaje());
                    ps.setBoolean(6, gato.isTieneChip());
                    ps.setString(7, gato.getCodigoFicha());
                    ps.executeUpdate();
                }
            } else if (mascota instanceof Exotico exotico) {
                String sql = "UPDATE mascota SET nombre = ?, edad = ?, peso = ?, estado = ?, especie = ? WHERE cod_ficha = ?;";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, exotico.getNombre());
                    ps.setInt(2, exotico.getEdad());
                    ps.setDouble(3, exotico.getPeso());
                    ps.setString(4, exotico.getEstado());
                    ps.setString(5, exotico.getEspecie());
                    ps.setString(6, exotico.getCodigoFicha());
                    ps.executeUpdate();
                }
            }
            actualizarContadorTutor(con, mascota.getRut());

        }catch (SQLException e){
            e.printStackTrace();
            throw new PersistenciaException("No se pudo actualizar la mascota: " + e.getMessage());
        }
    }
    @Override
    public void EliminarMascota(String codFicha)throws PersistenciaException {
        String sql = "DELETE FROM mascota WHERE cod_ficha = ?";
        try (Connection con = ConnectDB.getConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,codFicha);
            ps.executeUpdate();
        }catch (SQLException sqle){
            throw new PersistenciaException("No se pudo eliminar la mascota");

        }
    }

    //Tutor
    @Override
    public void InsertarTutor(Tutor tutor) throws PersistenciaException {
        String sql = "INSERT INTO tutor(rut, nombre_tutor, telefono, cantidad_mascotas) VALUES (?,?,?,0)";
        try (Connection con = ConnectDB.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,tutor.getRut());
            ps.setString(2,tutor.getNombre());
            ps.setInt(3,tutor.getTelefono());
            ps.executeUpdate();
        }catch (SQLException sqle){
            throw new PersistenciaException("No se pudo agregar el tutor");

        }
    }

    @Override
    public boolean ActualizarTutor(Tutor tutor) throws PersistenciaException {
        String sql = "UPDATE tutor SET nombre_tutor = ?,telefono = ?  WHERE rut = ?";
        try (Connection con = ConnectDB.getConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, tutor.getNombre());
            ps.setInt(2, tutor.getTelefono());
            ps.setString(3, tutor.getRut());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            throw new PersistenciaException("No se Puedo conectar la Base de Dato. ", e);
        }
    }

    @Override
    public void EliminarTutor(String rut) throws PersistenciaException {
        String sql = "DELETE FROM tutor WHERE rut = ?;";
        try (Connection con = ConnectDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, rut);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new PersistenciaException("No se pudo eliminar el tutor: ", e);
        }
    }

    public List<Tutor> ListarTutores() throws PersistenciaException {
        String sql = "SELECT t.rut, t.nombre_tutor, t.telefono, COUNT(m.cod_ficha) AS total_mascotas " +
                "FROM tutor t " +
                "LEFT JOIN mascota m ON t.rut = m.rut_tutor " +
                "GROUP BY t.rut, t.nombre_tutor, t.telefono;";
        List<Tutor> tutores = new ArrayList<>();
        try (Connection con = ConnectDB.getConnection();
             Statement stm = con.createStatement();
             ResultSet rs = stm.executeQuery(sql)) {
            while (rs.next()) {
                Tutor tutor = new Tutor(
                        rs.getString("rut"),
                        rs.getString("nombre_tutor"),
                        rs.getInt("telefono")
                );
                tutor.setCantMascota(rs.getInt("total_mascotas"));
                tutores.add(tutor);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudieron listar los tutores", e);
        }
        return tutores;
    }

    public int obtenerCodigo() throws PersistenciaException {
        String sql = "SELECT MAX(CAST(SUBSTRING(cod_ficha, 4) AS UNSIGNED)) AS max_serie FROM mascota WHERE cod_ficha LIKE 'VET%';";
        try (Connection con = ConnectDB.getConnection();
             Statement stm = con.createStatement();
             ResultSet rs = stm.executeQuery(sql)) {
            if (rs.next()) {
                int max = rs.getInt("max_serie");
                return (max >= 1000) ? max + 1 : 1000;
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al obtener serie de ficha: " + e.getMessage());
        }
        return 1000;
    }

    private void actualizarContadorTutor(Connection con, String rutTutor) throws SQLException {
        if (rutTutor == null || rutTutor.isBlank()) return;
        String sql = "UPDATE tutor SET cantidad_mascotas = (SELECT COUNT(*) FROM mascota WHERE rut_tutor = ?) WHERE rut = ?;";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, rutTutor);
            ps.setString(2, rutTutor);
            ps.executeUpdate();
        }
    }
}
