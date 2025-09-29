package dto;

/**
 * Receta simple con getters/setters en español
 */
public class Receta {
    private String idReceta;
    private String idPaciente;
    private String idMedico;
    private String fechaReceta;
    private String medicamentos;
    private String dosis;
    private String duracion;
    private String indicaciones;
    private String observaciones;
    private String estado;

    public Receta() { this.estado = "Activa"; }

    public String obtenerIdReceta() { return idReceta; }
    public void establecerIdReceta(String idReceta) { this.idReceta = idReceta; }

    public String obtenerIdPaciente() { return idPaciente; }
    public void establecerIdPaciente(String idPaciente) { this.idPaciente = idPaciente; }

    public String obtenerIdMedico() { return idMedico; }
    public void establecerIdMedico(String idMedico) { this.idMedico = idMedico; }

    public String obtenerFechaReceta() { return fechaReceta; }
    public void establecerFechaReceta(String fechaReceta) { this.fechaReceta = fechaReceta; }

    public String obtenerMedicamentos() { return medicamentos; }
    public void establecerMedicamentos(String medicamentos) { this.medicamentos = medicamentos; }

    public String obtenerDosis() { return dosis; }
    public void establecerDosis(String dosis) { this.dosis = dosis; }

    public String obtenerDuracion() { return duracion; }
    public void establecerDuracion(String duracion) { this.duracion = duracion; }

    public String obtenerIndicaciones() { return indicaciones; }
    public void establecerIndicaciones(String indicaciones) { this.indicaciones = indicaciones; }

    public String obtenerObservaciones() { return observaciones; }
    public void establecerObservaciones(String observaciones) { this.observaciones = observaciones; }

    public String obtenerEstado() { return estado; }
    public void establecerEstado(String estado) { this.estado = estado; }

    public String obtenerInformacionCompleta() {
        return "Receta " + idReceta + " | Paciente: " + idPaciente + " | Médico: " + idMedico +
                "\nFecha: " + fechaReceta + "\nMedicamentos: " + medicamentos +
                (dosis != null ? ("\nDosis: " + dosis) : "") +
                (indicaciones != null ? ("\nIndicaciones: " + indicaciones) : "");
    }
}