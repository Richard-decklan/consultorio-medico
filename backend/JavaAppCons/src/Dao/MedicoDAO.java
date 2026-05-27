
package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Medico;

public class MedicoDAO {
    private Connection conexion;

    // Constructor: recibe la conexión
    public MedicoDAO(Connection conexion) {
        this.conexion = conexion;
    }

    // CREATE - Insertar médico
    public void agregarMedico(Medico medico) throws SQLException {
        String sql = "INSERT INTO medico (documento, nombre, apellido, correo, telefono) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setString(1, medico.getDocumento());
        stmt.setString(2, medico.getNombre());
        stmt.setString(3, medico.getApellido());
        stmt.setString(4, medico.getCorreo());
        stmt.setString(5, medico.getTelefono());
        stmt.executeUpdate();
    }

    // READ - Listar médicos
    public List<Medico> listarMedicos() throws SQLException {
        List<Medico> lista = new ArrayList<>();
        String sql = "SELECT * FROM medico";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Medico m = new Medico(
                rs.getString("documento"),
                rs.getString("nombre"),
                rs.getString("apellido"),
                rs.getString("correo"),
                rs.getString("telefono")
            );
            lista.add(m);
        }
        return lista;
    }

    // UPDATE - Actualizar médico
    public void actualizarMedico(Medico medico) throws SQLException {
        String sql = "UPDATE medico SET nombre=?, apellido=?, correo=?, telefono=? WHERE documento=?";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setString(1, medico.getNombre());
        stmt.setString(2, medico.getApellido());
        stmt.setString(3, medico.getCorreo());
        stmt.setString(4, medico.getTelefono());
        stmt.setString(5, medico.getDocumento());
        stmt.executeUpdate();
    }

    // DELETE - Eliminar médico
    public void eliminarMedico(String documento) throws SQLException {
        String sql = "DELETE FROM medico WHERE documento=?";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setString(1, documento);
        stmt.executeUpdate();
    }

    Medico buscarPorId(int aInt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
