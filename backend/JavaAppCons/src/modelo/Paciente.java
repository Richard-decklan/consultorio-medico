package modelo;
import java.time.LocalDate;

public class Paciente {
    private int id;
    private String documento;
    private String nombre;
    private String apellido;
    private String correo;
    private String telefono;
    private String direccion;
    private String sexo;
    private String rh;
    private String estadoCivil;
    private String ciudad;
    private String departamento;
    private String pais;
    private String ocupacion;
    private LocalDate fechaNacimiento;
    private String lugarNacimiento;
    private String nombreEmergencia;
    private String numeroEmergencia;
    private String parentesco;
    private LocalDate fechaRegistro;
    private LocalDate fechaActualizacion;

    // Constructor básico
    public Paciente(String documento, String nombre, String apellido, LocalDate fechaNacimiento) {
        this.documento = documento;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.fechaRegistro = LocalDate.now();
    }

    // Constructor completo
    public Paciente(int id, String documento, String nombre, String apellido, String correo, String telefono,
                    String direccion, String sexo, String rh, String estadoCivil, String ciudad,
                    String departamento, String pais, String ocupacion, LocalDate fechaNacimiento,
                    String lugarNacimiento, String nombreEmergencia, String numeroEmergencia,
                    String parentesco, LocalDate fechaRegistro, LocalDate fechaActualizacion) {
        this.id = id;
        this.documento = documento;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.telefono = telefono;
        this.direccion = direccion;
        this.sexo = sexo;
        this.rh = rh;
        this.estadoCivil = estadoCivil;
        this.ciudad = ciudad;
        this.departamento = departamento;
        this.pais = pais;
        this.ocupacion = ocupacion;
        this.fechaNacimiento = fechaNacimiento;
        this.lugarNacimiento = lugarNacimiento;
        this.nombreEmergencia = nombreEmergencia;
        this.numeroEmergencia = numeroEmergencia;
        this.parentesco = parentesco;
        this.fechaRegistro = fechaRegistro;
        this.fechaActualizacion = fechaActualizacion;
    }

    // Getter y setter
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
    
    public String getDireccion() { return direccion;}
    public void setDireccion(String direccion) {this.direccion = direccion; }
    
    public String getSexo() { return sexo;}
    public void setSexo(String sexo) {this.sexo = sexo; }
    
    public String getRh() { return rh;}
    public void setRh(String rh) {this.direccion = rh; }
    
    public String getEstadoCivil() { return estadoCivil;}
    public void setEStadoCivil(String estadoCivil) {this.estadoCivil = estadoCivil; } 
    
    public String getCiudad() { return ciudad;}
    public void setCiudad(String ciudad) {this.ciudad = ciudad; }    
    
    public String getDepartamento() { return departamento;}
    public void setDepartamento(String departamento) {this.departamento = departamento; }
    
    public String getPais() { return pais;}
    public void setPais(String pais) {this.pais = pais; }
    
    public String getOcupacion() { return ocupacion;}
    public void setOcupacion(String ocupacion) {this.ocupacion = ocupacion; }
    
    public LocalDate getFechaNacimiento() { return fechaNacimiento;}
    public void setFechaNacimiento(LocalDate fechaNacimiento) {this.fechaNacimiento = fechaNacimiento; }
    
    public String getLugarNacimiento() { return lugarNacimiento;}
    public void setLugarNacimiento(String lugarNacimiento) {this.lugarNacimiento = lugarNacimiento; }
    
    public String getNombreEmergencia() { return nombreEmergencia;}
    public void setNombreEmergencia(String nombreEmergencia) {this.nombreEmergencia = nombreEmergencia; }
    
    public String getNumeroEmergencia() { return numeroEmergencia;}
    public void setNumeroEmergencia(String numeroEmergencia) {this.numeroEmergencia = numeroEmergencia; }
    
    public String getParentesco() { return parentesco;}
    public void setParentesco(String parentesco) {this.parentesco = parentesco; }
       
    public LocalDate getFechaRegistro() { return fechaRegistro;}
    public void setFechaRegistro(LocalDate fechaRegistro) {this.fechaRegistro = fechaRegistro; }
    
    public LocalDate getFechaActualizacion() { return fechaActualizacion;}
    public void setFechaActualizacion(LocalDate fechaActualizacion) {this.fechaActualizacion = fechaActualizacion; }
    
    @Override
    public String toString() {
        return nombre + " " + apellido + " (" + documento + ")";
    }

    public int getIdPaciente() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}
