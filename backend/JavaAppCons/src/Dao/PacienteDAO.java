package Dao; // Las siguientes importaciones se usan:
import java.sql.Connection;       // Para manejar la conexión a la BD
import java.sql.PreparedStatement;// Para consultas parametrizadas (seguras)
import java.util.ArrayList;       // Para listas dinámicas
import java.util.List;            // Para devolver colecciones de pacientes
import modelo.Paciente;           // La clase modelo Paciente
import java.sql.SQLException;     // Para capturar errores de SQL
import java.sql.Statement;        // Para consultas simples sin parámetros
import java.sql.ResultSet;        // Para recorrer resultados de SELECT



public class PacienteDAO {
    private Connection conexion;

    // Constructor: recibe la conexión
    public PacienteDAO(Connection conexion) {
        this.conexion = conexion;
    }

    // CREATE - Insertar paciente
public void agregarPaciente(Paciente paciente) throws SQLException {

    String sql = "INSERT INTO paciente "
            + "(documento, nombre, apellido, correo, telefono, direccion, sexo, rh, estadoCivil, ciudad, departamento, "
            + "pais, ocupacion, fechaNacimiento, lugarNacimiento, nombreEmergencia, numeroEmergencia, parentesco, fechaRegistro, fechaActualizacion) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    PreparedStatement stmt = conexion.prepareStatement(sql);

    stmt.setString(1, paciente.getDocumento());
    stmt.setString(2, paciente.getNombre());
    stmt.setString(3, paciente.getApellido());
    stmt.setString(4, paciente.getCorreo());
    stmt.setString(5, paciente.getTelefono());
    stmt.setString(6, paciente.getDireccion());
    stmt.setString(7, paciente.getSexo());
    stmt.setString(8, paciente.getRh());
    stmt.setString(9, paciente.getEstadoCivil());
    stmt.setString(10, paciente.getCiudad());
    stmt.setString(11, paciente.getDepartamento());
    stmt.setString(12, paciente.getPais());
    stmt.setString(13, paciente.getOcupacion());

    stmt.setDate(14, java.sql.Date.valueOf(paciente.getFechaNacimiento()));

    stmt.setString(15, paciente.getLugarNacimiento());
    stmt.setString(16, paciente.getNombreEmergencia());
    stmt.setString(17, paciente.getNumeroEmergencia());
    stmt.setString(18, paciente.getParentesco());

    stmt.setDate(19, java.sql.Date.valueOf(paciente.getFechaRegistro()));
    stmt.setDate(20, java.sql.Date.valueOf(paciente.getFechaActualizacion()));
    
    stmt.executeUpdate();
    }

    // READ - Obtener todos los pacientes
    public List<Paciente> listarPacientes() throws SQLException {
        List<Paciente> lista = new ArrayList<>();
        String sql = "SELECT * FROM paciente";
        Statement stmt = conexion.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            Paciente p = new Paciente(
                rs.getString("documento"),
                rs.getString("nombre"),
                rs.getString("apellido"),
                rs.getDate("fechaNacimiento").toLocalDate()
            );
            p.setCorreo(rs.getString("correo"));
            p.setTelefono(rs.getString("telefono"));
            lista.add(p);
        }
        return lista;
    }

    // UPDATE - Actualizar paciente
    public void actualizarPaciente(Paciente paciente) throws SQLException {
        String sql = "UPDATE paciente SET nombre=?, apellido=?, correo=?, telefono=? WHERE documento=?";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setString(1, paciente.getNombre());
        stmt.setString(2, paciente.getApellido());
        stmt.setString(3, paciente.getCorreo());
        stmt.setString(4, paciente.getTelefono());
        stmt.setString(5, paciente.getDocumento());
        stmt.executeUpdate();
    }

    // DELETE - Eliminar paciente
    public void eliminarPaciente(String documento) throws SQLException {
        String sql = "DELETE FROM paciente WHERE documento=?";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setString(1, documento);
        stmt.executeUpdate();
    }

    Paciente buscarPorId(int aInt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
