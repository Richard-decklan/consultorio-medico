
package modelo;

import java.time.LocalDate;

public class Examen {
    private int idExamen;
    private Paciente paciente;
    private String tipo;       // Ejemplo: "Laboratorio"
    private String resultado;  // Texto o ruta al archivo
    private LocalDate fecha;

    public Examen(Paciente paciente, String tipo, String resultado, LocalDate fecha) {
        this.paciente = paciente;
        this.tipo = tipo;
        this.resultado = resultado;
        this.fecha = fecha;
    }

    // Getters y setters
    public int getIdExamen() { return idExamen; }
    public void setIdExamen(int idExamen) { this.idExamen = idExamen; }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getResultado() { return resultado; }
    public void setResultado(String resultado) { this.resultado = resultado; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    @Override
    public String toString() {
        return "Examen: " + tipo + " - Paciente: " + paciente.getNombre();
    }

    public Object getMedico() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    public int getIdMedico() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}

