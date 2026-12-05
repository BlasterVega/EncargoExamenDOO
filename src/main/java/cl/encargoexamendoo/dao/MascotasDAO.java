package cl.encargoexamendoo.dao;

import cl.encargoexamendoo.database.ConnectDB;
import cl.encargoexamendoo.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MascotasDAO {
    public List<Mascota> ListarMascotas() throws SQLException {
        List<Mascota> mascotas = new ArrayList<>();
        Mascota mascota;
        String sql = "SELECT * FROM mascota;";
        try (Connection con = ConnectDB.getConnection()){
            Statement stm = con.createStatement();
            ResultSet rs = stm.executeQuery(sql);
            while (rs.next()){
                if (true){      //TODO conviene tener una columna para el tipo de mascota pq tiene que existir el objeto para usar instanceof
                    mascota = new Perro(rs.getString("id"),rs.getString("nombre"),
                            rs.getInt("edad"),rs.getDouble("peso"),rs.getString("raza"),
                            rs.getString("tamanio"));
                    mascotas.add(mascota);
                }
                if (true){
                    mascota = new Gato(rs.getString("id"),rs.getString("nombre"),
                            rs.getInt("edad"),rs.getDouble("peso"),rs.getString("tipo_pelaje"),
                            rs.getBoolean("chip")?true:false);
                    mascotas.add(mascota);
                }
                if (true){
                    mascota = new Exotico(rs.getString("id"),rs.getString("nombre"),
                            rs.getInt("edad"),rs.getDouble("peso"),rs.getString("especie"));
                    mascotas.add(mascota);
                }
            }
        } catch (SQLException sqle){
            throw new RuntimeException("No ");
        }
        return mascotas;
    }
    public void AgregarMascota(Mascota mascota){
        try (Connection con = ConnectDB.getConnection()){
            if (mascota instanceof Perro) {
                PreparedStatement ps = con.prepareStatement("INSERT INTO mascota(nombre,edad,peso,raza,tamanio VALUES (?,?,?,?,?);");
                ps.setString(1, mascota.getNombre());
                ps.setInt(2,mascota.getEdad());
                ps.setDouble(3,mascota.getPeso());
                ps.setString(4, ((Perro) mascota).getRaza());
                ps.setString(5, ((Perro) mascota).getTamanio());
                ps.executeUpdate();
            }
            if (mascota instanceof Gato) {
                PreparedStatement ps = con.prepareStatement("INSERT INTO mascota(nombre,edad,peso,tipo_pelaje,chip)");
                ps.setString(1, mascota.getNombre());
                ps.setInt(2,mascota.getEdad());
                ps.setDouble(3,mascota.getPeso());
                ps.setString(4, ((Gato) mascota).getTipoPelaje());
                ps.setBoolean(5, ((Gato) mascota).isTieneChip());
                ps.executeUpdate();
            }
            if (mascota instanceof Exotico) {
                PreparedStatement ps = con.prepareStatement("INSERT INTO mascota(nombre,edad,peso,especie) VALUES (?,?,?,?);");
                ps.setString(1, mascota.getNombre());
                ps.setInt(2, mascota.getEdad());
                ps.setDouble(3, mascota.getPeso());
                ps.setString(4, ((Exotico) mascota).getEspecie());
                ps.executeUpdate();
            }

        }catch (SQLException sqle){
            //TODO excepcion
        }
    }
    public void ActualizarMascota(Mascota mascota){

    }
    public void EliminarMascota(int id){

    }
}
