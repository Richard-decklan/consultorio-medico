package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Tratamiento;

public class TratamientoDAO {
    private Connection conexion;

    public TratamientoDAO(Connection conexion) {
        this.conexion = conexion;
    }

    // CREATE
    public void agregarTratamiento(Tratamiento tratamiento) throws SQLException {
        String sql = "INSERT INTO tratamiento (descripcion, fechaInicio, fechaFin, id_medico, id_paciente) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setString(1, tratamiento.getDescripcion());
        stmt.setDate(2, java.sql.Date.valueOf(tratamiento.getFechaInicio()));
        stmt.setDate(3, java.sql.Date.valueOf(tratamiento.getFechaFin()));        
        stmt.setInt(4, tratamiento.getIdMedico());
        stmt.setInt(5, tratamiento.getPaciente().getIdPaciente());
        stmt.executeUpdate();
    }

    // READ
    public List<Tratamiento> listarTratamientos() throws SQLException {
        List<Tratamiento> lista = new ArrayList<>();
        String sql = "SELECT * FROM tratamiento";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Tratamiento t = new Tratamiento(
                rs.getInt("id_tratamiento"),
                rs.getString("descripcion"),
                rs.getDate("fechaInicio").toLocalDate(),
                rs.getDate("fechaFin").toLocalDate()
            );
            lista.add(t);
        }
        return lista;
    }

    // UPDATE
    public void actualizarTratamiento(Tratamiento tratamiento) throws SQLException {
        String sql = "UPDATE tratamiento SET descripcion=?, fechaInicio=?, fechaFin=? WHERE id_tratamiento=?";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setString(1, tratamiento.getDescripcion());
        stmt.setDate(2, java.sql.Date.valueOf(tratamiento.getFechaInicio()));
        stmt.setDate(3, java.sql.Date.valueOf(tratamiento.getFechaFin()));
        stmt.setInt(4, tratamiento.getIdTratamiento());
        stmt.executeUpdate();
    }

    // DELETE
    public void eliminarTratamiento(int idTratamiento) throws SQLException {
        String sql = "DELETE FROM tratamiento WHERE id_tratamiento=?";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setInt(1, idTratamiento);
        stmt.executeUpdate();
    }
}
