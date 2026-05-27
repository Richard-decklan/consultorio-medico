
package modelo;

import java.time.LocalDate;

public class Tratamiento {
    private int idTratamiento;
    private Paciente paciente;
    private String descripcion;
    private String medicamentos;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;

    public Tratamiento(Paciente paciente, String descripcion, String medicamentos, LocalDate fechaInicio, LocalDate fechaFin) {
        this.paciente = paciente;
        this.descripcion = descripcion;
        this.medicamentos = medicamentos;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public Tratamiento(int aInt, String string, LocalDate toLocalDate, LocalDate toLocalDate0) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    // Getters y setters
    public int getIdTratamiento() { return idTratamiento; }
    public void setIdTratamiento(int idTratamiento) { this.idTratamiento = idTratamiento; }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getMedicamentos() { return medicamentos; }
    public void setMedicamentos(String medicamentos) { this.medicamentos = medicamentos; }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }

    @Override
    public String toString() {
        return "Tratamiento: " + descripcion + " - Paciente: " + paciente.getNombre();
    }

    public Object getMedico() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    public int getIdMedico() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}

