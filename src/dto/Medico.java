package dto;

/**
 * Medico extiende Usuario
 */
public class Medico extends Usuario {

    private String especialidad;
    private String numeroRegistroMedico;
    private String estado; // "Activo" / "Inactivo"

    public Medico() {
        super();
        this.estado = "Activo";
    }

    // Constructor simple usado desde UI
    public Medico(String id, String nombre, String especialidad) {
        super();
        this.establecerId(id);
        this.establecerNombre(nombre);
        this.especialidad = especialidad;
        this.estado = "Activo";
    }

    // Getters / Setters en español
    public String obtenerEspecialidad() { return especialidad; }
    public void establecerEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public String obtenerNumeroRegistroMedico() { return numeroRegistroMedico; }
    public void establecerNumeroRegistroMedico(String numeroRegistroMedico) { this.numeroRegistroMedico = numeroRegistroMedico; }

    public String obtenerEstado() { return estado; }
    public void establecerEstado(String estado) { this.estado = estado; }

    // Utilidad
    @Override
    public String obtenerNombreCompleto() {
        String base = super.obtenerNombreCompleto();
        return base + (especialidad != null ? " (" + especialidad + ")" : "");
    }
}