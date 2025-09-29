package dto;

/**
 * Representa una cita médica. Getters/Setters en español.
 */
public class Cita {
    private String idCita;
    private String fechaCita;
    private String horaCita;
    private String idPaciente;
    private String idMedico;
    private String especialidad;
    private String estado; // Programada / Atendida / Inasistencia
    private String observaciones;

    public Cita() {
        this.estado = "Programada";
    }

    // Getters / Setters
    public String obtenerIdCita() { return idCita; }
    public void establecerIdCita(String idCita) { this.idCita = idCita; }

    public String obtenerFechaCita() { return fechaCita; }
    public void establecerFechaCita(String fechaCita) { this.fechaCita = fechaCita; }

    public String obtenerHoraCita() { return horaCita; }
    public void establecerHoraCita(String horaCita) { this.horaCita = horaCita; }

    public String obtenerIdPaciente() { return idPaciente; }
    public void establecerIdPaciente(String idPaciente) { this.idPaciente = idPaciente; }

    public String obtenerIdMedico() { return idMedico; }
    public void establecerIdMedico(String idMedico) { this.idMedico = idMedico; }

    public String obtenerEspecialidad() { return especialidad; }
    public void establecerEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public String obtenerEstado() { return estado; }
    public void establecerEstado(String estado) { this.estado = estado; }

    public String obtenerObservaciones() { return observaciones; }
    public void establecerObservaciones(String observaciones) { this.observaciones = observaciones; }

    // Utilidades
    public void marcarAtendida() { this.estado = "Atendida"; }
    public void marcarInasistencia() { this.estado = "Inasistencia"; }
    public boolean estaProgramada() { return "Programada".equals(this.estado); }
    public boolean puedeSerAtendida() { return estaProgramada(); }

    public void agregarObservacion(String o) {
        if (o == null || o.trim().isEmpty()) return;
        if (this.observaciones == null || this.observaciones.trim().isEmpty()) this.observaciones = o.trim();
        else this.observaciones = this.observaciones + " | " + o.trim();
    }

    public String obtenerInformacionCompleta() {
        return "Cita " + idCita + " - " + fechaCita + " " + horaCita +
                " | Paciente: " + idPaciente + " | Médico: " + idMedico +
                " | Especialidad: " + especialidad + " | Estado: " + estado;
    }
}