package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.HistoriaMedica;
import modelo.Paciente;

public class HistoriaMedicaDAO {
    private Connection conexion;
    private  PacienteDAO pacienteDAO;

    public HistoriaMedicaDAO(Connection conexion) {
        this.conexion = conexion;
        this.pacienteDAO = new PacienteDAO(conexion); // para traer el paciente completo
    }

    // CREATE - Insertar historia médica
    public void agregarHistoria(HistoriaMedica historia) throws SQLException {
        String sql = "INSERT INTO historiaMedica (id_paciente, diagnostico, observaciones, fechaRegistro) VALUES (?, ?, ?, ?)";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setInt(1, historia.getPaciente().getIdPaciente()); // referencia al paciente
        stmt.setString(2, historia.getDiagnostico());
        stmt.setString(3, historia.getObservaciones());
        stmt.setDate(4, java.sql.Date.valueOf(historia.getFechaRegistro())); // LocalDate → Date
        stmt.executeUpdate();
    }

    // READ - Listar historias médicas con paciente completo
    public List<HistoriaMedica> listarHistorias() throws SQLException {
        List<HistoriaMedica> lista = new ArrayList<>();
        String sql = "SELECT * FROM historiaMedica";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            // Traemos el paciente usando PacienteDAO
            Paciente paciente = pacienteDAO.buscarPorId(rs.getInt("id_paciente"));

            HistoriaMedica h = new HistoriaMedica(
                paciente,
                rs.getString("diagnostico"),
                rs.getString("observaciones"),
                rs.getDate("fechaRegistro").toLocalDate()
            );
            h.setIdHistoria(rs.getInt("id_historia")); // asignamos el ID con setter
            lista.add(h);
        }
        return lista;
    }

    // UPDATE - Actualizar historia médica
    public void actualizarHistoria(HistoriaMedica historia) throws SQLException {
        String sql = "UPDATE historiaMedica SET diagnostico=?, observaciones=?, fechaRegistro=? WHERE id_historia=?";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setString(1, historia.getDiagnostico());
        stmt.setString(2, historia.getObservaciones());
        stmt.setDate(3, java.sql.Date.valueOf(historia.getFechaRegistro()));
        stmt.setInt(4, historia.getIdHistoria());
        stmt.executeUpdate();
    }

    // DELETE - Eliminar historia médica
    public void eliminarHistoria(int idHistoria) throws SQLException {
        String sql = "DELETE FROM historiaMedica WHERE id_historia=?";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setInt(1, idHistoria);
        stmt.executeUpdate();
    }
}
