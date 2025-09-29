package dto;

/**
 * Registro de atención (historial).
 */
public class HistorialMedico {
    private String idHistorial;
    private String idPaciente;
    private String idMedico;
    private String fechaAtencion;
    private String horaAtencion;
    private String motivoConsulta;
    private String diagnostico;
    private String tratamiento;
    private String examenes;
    private String observaciones;

    public HistorialMedico() { }

    // Getters / Setters en español
    public String obtenerIdHistorial() { return idHistorial; }
    public void establecerIdHistorial(String idHistorial) { this.idHistorial = idHistorial; }

    public String obtenerIdPaciente() { return idPaciente; }
    public void establecerIdPaciente(String idPaciente) { this.idPaciente = idPaciente; }

    public String obtenerIdMedico() { return idMedico; }
    public void establecerIdMedico(String idMedico) { this.idMedico = idMedico; }

    public String obtenerFechaAtencion() { return fechaAtencion; }
    public void establecerFechaAtencion(String fechaAtencion) { this.fechaAtencion = fechaAtencion; }

    public String obtenerHoraAtencion() { return horaAtencion; }
    public void establecerHoraAtencion(String horaAtencion) { this.horaAtencion = horaAtencion; }

    public String obtenerMotivoConsulta() { return motivoConsulta; }
    public void establecerMotivoConsulta(String motivoConsulta) { this.motivoConsulta = motivoConsulta; }

    public String obtenerDiagnostico() { return diagnostico; }
    public void establecerDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }

    public String obtenerTratamiento() { return tratamiento; }
    public void establecerTratamiento(String tratamiento) { this.tratamiento = tratamiento; }

    public String obtenerExamenes() { return examenes; }
    public void establecerExamenes(String examenes) { this.examenes = examenes; }

    public String obtenerObservaciones() { return observaciones; }
    public void establecerObservaciones(String observaciones) { this.observaciones = observaciones; }

    public String obtenerInformacionCompleta() {
        return "Historial " + idHistorial + " | Fecha: " + fechaAtencion + " " + horaAtencion +
                "\nPaciente: " + idPaciente + " | Médico: " + idMedico +
                "\nMotivo: " + motivoConsulta +
                "\nDiagnóstico: " + diagnostico +
                "\nTratamiento: " + tratamiento +
                (examenes != null ? ("\nExámenes: " + examenes) : "") +
                (observaciones != null ? ("\nObservaciones: " + observaciones) : "");
    }
}