
package modelo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

public class Cita {
    private int idCita;
    private Paciente paciente;
    private Medico medico;
    private Recepcionista recepcionista;
    private int idHorario; // referencia al horario del médico
    private LocalDate fecha;
    private LocalTime hora;
    private String motivo;
    private String estado; // Agendada, Confirmada, Atendida, Cancelada
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;

    // Constructor básico
    public Cita(Paciente paciente, Medico medico, LocalDate fecha, LocalTime hora, String motivo) {
        this.paciente = paciente;
        this.medico = medico;
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.estado = "Agendada";
        this.fechaCreacion = LocalDateTime.now();
        this.fechaActualizacion = LocalDateTime.now();
    }

    public Cita(Paciente paciente, Medico medico, Recepcionista recepcionista, LocalDateTime toLocalDateTime, String string) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    // Getters y setters
    public int getIdCita() { return idCita; }
    public void setIdCita(int idCita) { this.idCita = idCita; }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }

    public Medico getMedico() { return medico; }
    public void setMedico(Medico medico) { this.medico = medico; }

    public Recepcionista getRecepcionista() { return recepcionista; }
    public void setRecepcionista(Recepcionista recepcionista) { this.recepcionista = recepcionista; }

    public int getIdHorario() { return idHorario; }
    public void setIdHorario(int idHorario) { this.idHorario = idHorario; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public LocalDateTime getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(LocalDateTime fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }

    @Override
    public String toString() {
        return "Cita #" + idCita + " - Paciente: " + paciente.getNombre() +
               " - Médico: " + medico.getNombre() +
               " - Fecha: " + fecha + " " + hora +
               " - Estado: " + estado;
    }

    public String getFechaHora() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public void setId(int aInt) {
        throw new UnsupportedOperationException("Not supported yet.");     
    }

    public int getId() {
        throw new UnsupportedOperationException("Not supported yet."); }
}
