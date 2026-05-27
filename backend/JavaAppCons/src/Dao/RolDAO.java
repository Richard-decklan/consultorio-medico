package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Rol;

public class RolDAO {
    private Connection conexion;

    public RolDAO(Connection conexion) {
        this.conexion = conexion;
    }

    // CREATE - Insertar rol
    public void agregarRol(Rol rol) throws SQLException {
        String sql = "INSERT INTO rol (nombre) VALUES (?)";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setString(1, rol.getNombre());
        stmt.executeUpdate();
    }

    // READ - Listar roles
    public List<Rol> listarRoles() throws SQLException {
        List<Rol> lista = new ArrayList<>();
        String sql = "SELECT * FROM rol";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            Rol rol = new Rol(rs.getString("nombre"));
            rol.setIdRol(rs.getInt("id_rol"));
            lista.add(rol);
        }
        return lista;
    }

    // READ - Buscar rol por ID
    public Rol buscarPorId(int idRol) throws SQLException {
        String sql = "SELECT * FROM rol WHERE id_rol=?";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setInt(1, idRol);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            Rol rol = new Rol(rs.getString("nombre"));
            rol.setIdRol(rs.getInt("id_rol"));
            return rol;
        }
        return null;
    }

    // UPDATE - Actualizar rol
    public void actualizarRol(Rol rol) throws SQLException {
        String sql = "UPDATE rol SET nombre=? WHERE id_rol=?";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setString(1, rol.getNombre());
        stmt.setInt(2, rol.getIdRol());
        stmt.executeUpdate();
    }

    // DELETE - Eliminar rol
    public void eliminarRol(int idRol) throws SQLException {
        String sql = "DELETE FROM rol WHERE id_rol=?";
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setInt(1, idRol);
        stmt.executeUpdate();
    }
}
