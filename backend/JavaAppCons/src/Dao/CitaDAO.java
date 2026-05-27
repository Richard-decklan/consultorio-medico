package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import modelo.Cita;
import modelo.Paciente;
import modelo.Medico;
import modelo.Recepcionista;

public class CitaDAO {
    private Connection conexion;
    private PacienteDAO pacienteDAO;
    private MedicoDAO medicoDAO;
    private RecepcionistaDAO recepcionistaDAO;

    // Constructor: recibe la conexión y crea instancias de los otros DAO
    public CitaDAO(Connection conexion) {
        this.conexion = conexion;
        this.pacienteDAO = new PacienteDAO(conexion);
        this.medicoDAO = new MedicoDAO(conexion);
        this.recepcionistaDAO = new RecepcionistaDAO(conexion);
    }

    // CREATE - Insertar cita
    public void agregarCita(Cita cita) throws SQLException {
        String sql = "INSERT INTO cita (id_paciente, id_medico, id_recepcionista, fechaHora, motivo, estado) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setInt(1, cita.getPaciente().getIdPaciente());
        stmt.setInt(2, cita.getMedico().getIdMedico());
        stmt.setInt(3, cita.getRecepcionista().getIdRecepcionista());
        stmt.setTimestamp(4, Timestamp.valueOf(cita.getFechaHora()));
        stmt.setString(5, cita.getMotivo());
        stmt.setString(6, cita.getEstado());
        stmt.executeUpdate();
    }

    // READ - Listar citas con objetos completos
    public List<Cita> listarCitas() throws SQLException {
        List<Cita> lista = new ArrayList<>();
        String sql = "SELECT * FROM cita";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            // Traemos los objetos completos usando los otros DAO
            Paciente paciente = pacienteDAO.buscarPorId(rs.getInt("id_paciente"));
            Medico medico = medicoDAO.buscarPorId(rs.getInt("id_medico"));
            Recepcionista recepcionista = recepcionistaDAO.buscarPorId(rs.getInt("id_recepcionista"));

            Cita cita = new Cita(
                paciente,
                medico,
                recepcionista,
                rs.getTimestamp("fechaHora").toLocalDateTime(),
                rs.getString("motivo")
            );
            cita.setId(rs.getInt("id_cita"));
            cita.setEstado(rs.getString("estado"));
            lista.add(cita);
        }
        return lista;
    }

    // UPDATE - Actualizar cita
    public void actualizarCita(Cita cita) throws SQLException {
        String sql = "UPDATE cita SET fechaHora=?, motivo=?, estado=? WHERE id_cita=?";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setTimestamp(1, Timestamp.valueOf(cita.getFechaHora()));
        stmt.setString(2, cita.getMotivo());
        stmt.setString(3, cita.getEstado());
        stmt.setInt(4, cita.getId());
        stmt.executeUpdate();
    }

    // DELETE - Eliminar cita
    public void eliminarCita(int idCita) throws SQLException {
        String sql = "DELETE FROM cita WHERE id_cita=?";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setInt(1, idCita);
        stmt.executeUpdate();
    }
}
