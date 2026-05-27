package modelo;

import java.time.LocalDate;

public class HistoriaMedica {
    private int idHistoria;
    private Paciente paciente;
    private String diagnostico;
    private String observaciones;
    private LocalDate fechaRegistro;

    public HistoriaMedica(Paciente paciente, String diagnostico, String observaciones, LocalDate fechaRegistro) {
        this.paciente = paciente;
        this.diagnostico = diagnostico;
        this.observaciones = observaciones;
        this.fechaRegistro = fechaRegistro;
    }

    // Getters y setters
    public int getIdHistoria() { return idHistoria; }
    public void setIdHistoria(int idHistoria) { this.idHistoria = idHistoria; }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }

    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    @Override
    public String toString() {
        return "Historia Médica - Paciente: " + paciente.getNombre() + " - Diagnóstico: " + diagnostico;
    }
}
