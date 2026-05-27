package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Examen;
import modelo.Paciente;

public class ExamenDAO {
    private Connection conexion;
    private PacienteDAO pacienteDAO;

    public ExamenDAO(Connection conexion) {
        this.conexion = conexion;
        this.pacienteDAO = new PacienteDAO(conexion); // para traer el paciente completo
    }

    // CREATE - Insertar examen
    public void agregarExamen(Examen examen) throws SQLException {
        String sql = "INSERT INTO examen (id_paciente, tipo, resultado, fecha) VALUES (?, ?, ?, ?)";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setInt(1, examen.getPaciente().getIdPaciente()); // referencia al paciente
        stmt.setString(2, examen.getTipo());
        stmt.setString(3, examen.getResultado());
        stmt.setDate(4, java.sql.Date.valueOf(examen.getFecha()));
        stmt.executeUpdate();
    }

    // READ - Listar exámenes con paciente completo
    public List<Examen> listarExamenes() throws SQLException {
        List<Examen> lista = new ArrayList<>();
        String sql = "SELECT * FROM examen";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            // Traemos el paciente usando PacienteDAO
            Paciente paciente = pacienteDAO.buscarPorId(rs.getInt("id_paciente"));

            Examen e = new Examen(
                paciente,
                rs.getString("tipo"),
                rs.getString("resultado"),
                rs.getDate("fecha").toLocalDate()
            );
            e.setIdExamen(rs.getInt("id_examen")); // asignamos el ID con setter
            lista.add(e);
        }
        return lista;
    }

    // UPDATE - Actualizar examen
    public void actualizarExamen(Examen examen) throws SQLException {
        String sql = "UPDATE examen SET tipo=?, resultado=?, fecha=? WHERE id_examen=?";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setString(1, examen.getTipo());
        stmt.setString(2, examen.getResultado());
        stmt.setDate(3, java.sql.Date.valueOf(examen.getFecha()));
        stmt.setInt(4, examen.getIdExamen());
        stmt.executeUpdate();
    }

    // DELETE - Eliminar examen
    public void eliminarExamen(int idExamen) throws SQLException {
        String sql = "DELETE FROM examen WHERE id_examen=?";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setInt(1, idExamen);
        stmt.executeUpdate();
    }
}
