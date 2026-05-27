package modelo;

import java.time.LocalDate;
import java.time.LocalDateTime;

    public class Recepcionista {
    private int id;
    private String documento;
    private String nombre;
    private String apellido;
    private String correo;
    private String telefono;
    private LocalDate fechaIngreso;
    private LocalDate fechaActualizacion;
    

    // Constructor básico
    public Recepcionista(String documento, String nombre, String apellido, String correo, String telefono, String turno) {
        this.documento = documento;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.telefono = telefono;
        this.fechaIngreso = fechaIngreso;
        this.fechaActualizacion = fechaActualizacion; 
    }

    public Recepcionista(String string, String string0, String string1, String string2, String string3, LocalDateTime toLocalDateTime, LocalDateTime toLocalDateTime0) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    // Getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public LocalDate getFechaIngreso() { return fechaIngreso;}
    public void setFechaIngreso(LocalDate fechaIngreso) {this.fechaIngreso = fechaIngreso; }
    
    public LocalDate getFechaActualizacion() { return fechaActualizacion;}
    public void setFechaActualizacion(LocalDate fechaActualizacion) {this.fechaActualizacion = fechaActualizacion; }

    @Override
    public String toString() {
        return nombre + " " + apellido + " (" + documento + ")";
    }

    public int getIdRecepcionista() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public String getFechaRegistro() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}

