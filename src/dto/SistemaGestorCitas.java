package dto;

import java.util.ArrayList;
import java.util.List;

/**
 * Sistema Gestor de Citas (listas en memoria).
 * Todos los métodos públicos usan nombres en español (obtener / establecer / autenticar / registrar / programar).
 */
public class SistemaGestorCitas {

    private List<Medico> medicos;
    private List<Paciente> pacientes;
    private List<Cita> citas;
    private List<HistorialMedico> historiales;
    private List<Receta> recetas;
    private Especialidad[] especialidades;

    private int contadorCitas;
    private int contadorHistoriales;
    private int contadorRecetas;

    public SistemaGestorCitas() {
        medicos = new ArrayList<>();
        pacientes = new ArrayList<>();
        citas = new ArrayList<>();
        historiales = new ArrayList<>();
        recetas = new ArrayList<>();
        contadorCitas = 1;
        contadorHistoriales = 1;
        contadorRecetas = 1;
        cargarEspecialidadesPredeterminadas();
        cargarMedicosPrueba();
        cargarPacientesPrueba();
        cargarCitasPrueba();
    }

    // MÉTODOS: médicos
    public Medico autenticarMedico(String cedula, String clave) {
        if (cedula == null || clave == null) return null;
        for (Medico m : medicos) {
            if (m != null && cedula.equals(m.obtenerId()) && clave.equals(m.obtenerClave())) {
                return m;
            }
        }
        return null;
    }

    public boolean registrarMedico(Medico nuevoMedico) {
        if (nuevoMedico == null || nuevoMedico.obtenerId() == null) return false;
        if (buscarMedicoPorId(nuevoMedico.obtenerId()) != null) return false;
        medicos.add(nuevoMedico);
        return true;
    }

    public Medico buscarMedicoPorId(String idMedico) {
        if (idMedico == null) return null;
        for (Medico m : medicos) {
            if (m != null && idMedico.equals(m.obtenerId())) return m;
        }
        return null;
    }

    public Medico[] obtenerMedicosArray() {
        return medicos.toArray(new Medico[0]);
    }

    // MÉTODOS: pacientes
    public boolean registrarPaciente(Paciente p) {
        if (p == null || p.obtenerId() == null) return false;
        if (buscarPacientePorId(p.obtenerId()) != null) return false;
        pacientes.add(p);
        return true;
    }

    public Paciente buscarPacientePorId(String idPaciente) {
        if (idPaciente == null) return null;
        for (Paciente p : pacientes) {
            if (p != null && idPaciente.equals(p.obtenerId())) return p;
        }
        return null;
    }

    public Paciente[] obtenerPacientesArray() {
        return pacientes.toArray(new Paciente[0]);
    }

    // MÉTODOS: especialidades
    private void cargarEspecialidadesPredeterminadas() {
        this.especialidades = Especialidad.crearEspecialidadesPredeterminadas();
    }

    public String[] obtenerNombresEspecialidades() {
        if (especialidades == null) return new String[0];
        String[] res = new String[especialidades.length];
        for (int i = 0; i < especialidades.length; i++) res[i] = especialidades[i].obtenerNombre();
        return res;
    }

    // MÉTODOS: citas
    public Cita programarCita(String idPaciente, String idMedico, String fecha, String hora, String especialidad) {
        if (idPaciente == null || idMedico == null || fecha == null || hora == null) return null;
        // comprobar existencia mínima
        Paciente p = buscarPacientePorId(idPaciente);
        Medico m = buscarMedicoPorId(idMedico);
        if (p == null || m == null) return null;

        Cita c = new Cita();
        c.establecerIdCita("C" + (contadorCitas++));
        c.establecerIdPaciente(idPaciente);
        c.establecerIdMedico(idMedico);
        c.establecerFechaCita(fecha);
        c.establecerHoraCita(hora);
        c.establecerEspecialidad(especialidad);
        c.establecerEstado("Programada");
        citas.add(c);
        return c;
    }

    public Cita[] obtenerCitasPorMedicoYFecha(String idMedico, String fecha) {
        List<Cita> res = new ArrayList<>();
        if (idMedico == null || fecha == null) return new Cita[0];
        for (Cita c : citas) {
            if (c != null && idMedico.equals(c.obtenerIdMedico()) && fecha.equals(c.obtenerFechaCita())) {
                res.add(c);
            }
        }
        return res.toArray(new Cita[0]);
    }

    public Cita buscarCitaPorId(String idCita) {
        if (idCita == null) return null;
        for (Cita c : citas) {
            if (c != null && idCita.equals(c.obtenerIdCita())) return c;
        }
        return null;
    }

    public boolean marcarInasistencia(String idCita, String observacion) {
        Cita c = buscarCitaPorId(idCita);
        if (c == null || !c.estaProgramada()) return false;
        c.marcarInasistencia();
        if (observacion != null) c.agregarObservacion(observacion);
        Paciente p = buscarPacientePorId(c.obtenerIdPaciente());
        if (p != null) p.registrarInasistencia();
        return true;
    }

    public boolean atenderCita(String idCita, String motivoConsulta, String diagnostico,
                               String tratamiento, String medicamentos, String dosis) {
        Cita c = buscarCitaPorId(idCita);
        if (c == null || !c.estaProgramada()) return false;

        // marcar atendida
        c.marcarAtendida();

        // crear historial
        HistorialMedico h = new HistorialMedico();
        h.establecerIdHistorial("H" + contadorHistoriales++);
        h.establecerIdPaciente(c.obtenerIdPaciente());
        h.establecerIdMedico(c.obtenerIdMedico());
        h.establecerFechaAtencion(c.obtenerFechaCita());
        h.establecerHoraAtencion(c.obtenerHoraCita());
        h.establecerMotivoConsulta(motivoConsulta);
        h.establecerDiagnostico(diagnostico);
        h.establecerTratamiento(tratamiento);

        // si hay medicamentos crear receta
        if (medicamentos != null && !medicamentos.trim().isEmpty()) {
            Receta r = new Receta();
            r.establecerIdReceta("R" + (contadorRecetas++));
            r.establecerIdPaciente(c.obtenerIdPaciente());
            r.establecerIdMedico(c.obtenerIdMedico());
            r.establecerFechaReceta(c.obtenerFechaCita());
            r.establecerMedicamentos(medicamentos);
            r.establecerDosis(dosis);
            r.establecerIndicaciones("Según prescripción médica");
            recetas.add(r);
            h.establecerObservaciones("Receta generada: " + r.obtenerIdReceta());
        }

        historiales.add(h);

        // también agregar resumen al historial textual del paciente
        Paciente pac = buscarPacientePorId(c.obtenerIdPaciente());
        if (pac != null) {
            pac.obtenerHistorial().add(h.obtenerInformacionCompleta());
        }

        return true;
    }

    // CONSULTAS
    public HistorialMedico[] obtenerHistorialesPaciente(String idPaciente) {
        List<HistorialMedico> res = new ArrayList<>();
        for (HistorialMedico h : historiales) {
            if (h != null && idPaciente.equals(h.obtenerIdPaciente())) res.add(h);
        }
        return res.toArray(new HistorialMedico[0]);
    }

    public Receta[] obtenerRecetasPaciente(String idPaciente) {
        List<Receta> res = new ArrayList<>();
        for (Receta r : recetas) {
            if (r != null && idPaciente.equals(r.obtenerIdPaciente())) res.add(r);
        }
        return res.toArray(new Receta[0]);
    }

    // INFO DE SISTEMA (UI)
    public String obtenerInformacionSistema() {
        return "=== SISTEMA GESTOR CITAS ===" +
                "\nMédicos registrados: " + medicos.size() +
                "\nPacientes en sistema: " + pacientes.size() +
                "\nCitas programadas: " + citas.size() +
                "\nEspecialidades disponibles: " + (especialidades == null ? 0 : especialidades.length);
    }

    public String obtenerResumenMedicosCredenciales() {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (Medico m : medicos) {
            if (m == null) continue;
            sb.append("Médico ").append(i++)
                    .append(": ID=").append(m.obtenerId())
                    .append(", Clave=").append(m.obtenerClave() == null ? "(no establecida)" : m.obtenerClave())
                    .append("\n");
        }
        return sb.toString().trim();
    }

    // CARGA DE PRUEBA
    private void cargarMedicosPrueba() {
        Medico med1 = new Medico();
        med1.establecerId("12345678");
        med1.establecerNombre("Carlos");
        med1.establecerApellido("Mendoza");
        med1.establecerClave("medico123");
        med1.establecerTelefono("3001234567");
        med1.establecerEspecialidad("Cardiología");
        med1.establecerNumeroRegistroMedico("RM-001");
        med1.establecerEstado("Activo");
        medicos.add(med1);

        Medico med2 = new Medico();
        med2.establecerId("87654321");
        med2.establecerNombre("María");
        med2.establecerApellido("González");
        med2.establecerClave("doc456");
        med2.establecerTelefono("3009876543");
        med2.establecerEspecialidad("Pediatría");
        med2.establecerNumeroRegistroMedico("RM-002");
        med2.establecerEstado("Activo");
        medicos.add(med2);
    }

    private void cargarPacientesPrueba() {
        Paciente p1 = new Paciente();
        p1.establecerId("11111111");
        p1.establecerNombre("Juan");
        p1.establecerApellido("Pérez");
        p1.establecerEmail("juan.perez@email.com");
        p1.establecerTelefono("3001111111");
        p1.establecerTipoSangre("O+");
        p1.establecerContactoEmergencia("3007777777");
        p1.establecerInasistencias(0);
        p1.establecerEstado("Activo");
        pacientes.add(p1);

        Paciente p2 = new Paciente();
        p2.establecerId("22222222");
        p2.establecerNombre("Ana");
        p2.establecerApellido("López");
        p2.establecerEmail("ana.lopez@email.com");
        p2.establecerTelefono("3002222222");
        p2.establecerTipoSangre("A+");
        p2.establecerContactoEmergencia("3008888888");
        p2.establecerInasistencias(1);
        p2.establecerEstado("Activo");
        pacientes.add(p2);
    }

    private void cargarCitasPrueba() {
        Cita c1 = new Cita();
        c1.establecerIdCita("C" + (contadorCitas++));
        c1.establecerFechaCita("25/10/2024");
        c1.establecerHoraCita("08:00");
        c1.establecerIdPaciente("11111111");
        c1.establecerIdMedico("12345678");
        c1.establecerEspecialidad("Cardiología");
        c1.establecerEstado("Programada");
        citas.add(c1);

        Cita c2 = new Cita();
        c2.establecerIdCita("C" + (contadorCitas++));
        c2.establecerFechaCita("25/10/2024");
        c2.establecerHoraCita("09:00");
        c2.establecerIdPaciente("22222222");
        c2.establecerIdMedico("87654321");
        c2.establecerEspecialidad("Pediatría");
        c2.establecerEstado("Programada");
        citas.add(c2);
    }
}