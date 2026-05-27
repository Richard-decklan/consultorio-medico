
package Dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Recepcionista;

public class RecepcionistaDAO {
    private Connection conexion;

    public RecepcionistaDAO(Connection conexion) {
        this.conexion = conexion;
    }

// CREATE - Insertar recepcionista
public void agregarRecepcionista(Recepcionista recepcionista) throws SQLException {
    String sql = "INSERT INTO recepcionista (documento, nombre, apellido, correo, telefono, fechaRegistro, fechaActualizacion) VALUES (?, ?, ?, ?, ?, ?, ?)";
    PreparedStatement stmt = conexion.prepareStatement(sql);
    stmt.setString(1, recepcionista.getDocumento());
    stmt.setString(2, recepcionista.getNombre());
    stmt.setString(3, recepcionista.getApellido());
    stmt.setString(4, recepcionista.getCorreo());
    stmt.setString(5, recepcionista.getTelefono());
    stmt.setDate(6, java.sql.Date.valueOf(recepcionista.getFechaRegistro()));
    stmt.setDate(7, java.sql.Date.valueOf(recepcionista.getFechaActualizacion()));
    stmt.executeUpdate();
}


    // READ - Listar recepcionistas
    public List<Recepcionista> listarRecepcionista() throws SQLException {
        List<Recepcionista> lista = new ArrayList<>();
        String sql = "SELECT * FROM recepcionista";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Recepcionista r = new Recepcionista(
                rs.getString("documento"),
                rs.getString("nombre"),
                rs.getString("apellido"),
                rs.getString("correo"),
                rs.getString("telefono"),
                rs.getTimestamp("fechaRegistro").toLocalDateTime(),
                rs.getTimestamp("fechaActualizacion").toLocalDateTime()
            );
            lista.add(r);
        }
        return lista;
    }

    // UPDATE - Actualizar recepcionista
    public void actualizarRecepcionista(Recepcionista recepcionista) throws SQLException {
        String sql = "UPDATE recepcionista SET nombre=?, apellido=?, correo=?, telefono=?, fechaActualizacion=? WHERE documento=?";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setString(1, recepcionista.getNombre());
        stmt.setString(2, recepcionista.getApellido());
        stmt.setString(3, recepcionista.getCorreo());
        stmt.setString(4, recepcionista.getTelefono());
        stmt.setDate(5, java.sql.Date.valueOf(recepcionista.getFechaActualizacion()));
        stmt.setString(6, recepcionista.getDocumento());
        stmt.executeUpdate();
    }

    // DELETE - Eliminar recepcionista
    public void eliminarRecepcionista(String documento) throws SQLException {
        String sql = "DELETE FROM recepcionista WHERE documento=?";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setString(1, documento);
        stmt.executeUpdate();
    }

    Recepcionista buscarPorId(int aInt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}