package gui;

import dto.Medico;
import dto.Paciente;
import dto.SistemaGestorCitas;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

/**
 * Ventana principal. Usa SistemaGestorCitas como fuente de datos.
 */
public class Ventana extends JFrame {

    private SistemaGestorCitas sistema;
    private JTextArea mensajesTxt;

    public Ventana() {
        this.sistema = new SistemaGestorCitas();
        iniciarComponentes();
        refreshInfoArea();
    }

    private void iniciarComponentes() {
        setTitle("Sistema de Gestión Médica");
        setSize(700, 480);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8,8));

        JLabel titulo = new JLabel("Sistema de Gestión Médica", SwingConstants.CENTER);
        titulo.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(titulo, BorderLayout.NORTH);

        // Panel central con mensajes
        mensajesTxt = new JTextArea();
        mensajesTxt.setEditable(false);
        mensajesTxt.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        add(new JScrollPane(mensajesTxt), BorderLayout.CENTER);

        // Panel botones a la derecha
        JPanel panelBtns = new JPanel();
        panelBtns.setLayout(new GridLayout(0,1,6,6));
        JButton btnRefrescar = new JButton("Refrescar info");
        JButton btnRegistrarMedico = new JButton("Registrar Médico");
        JButton btnRegistrarPaciente = new JButton("Registrar Paciente");
        JButton btnGestionarPacientes = new JButton("Gestionar Pacientes");
        JButton btnProgramarCita = new JButton("Programar Cita");
        JButton btnLogin = new JButton("Login Médico");
        JButton btnSalir = new JButton("Salir");

        panelBtns.add(btnRefrescar);
        panelBtns.add(btnRegistrarMedico);
        panelBtns.add(btnRegistrarPaciente);
        panelBtns.add(btnGestionarPacientes);
        panelBtns.add(btnProgramarCita);
        panelBtns.add(btnLogin);
        panelBtns.add(btnSalir);

        add(panelBtns, BorderLayout.EAST);

        // Listeners
        btnRefrescar.addActionListener(e -> refreshInfoArea());
        btnRegistrarMedico.addActionListener(e -> {
            RegistroMedicoDialog dlg = new RegistroMedicoDialog(this, sistema, this);
            dlg.setVisible(true);
        });
        btnRegistrarPaciente.addActionListener(e -> {
            RegistroPacienteDialog dlg = new RegistroPacienteDialog(this, sistema, this);
            dlg.setVisible(true);
        });
        btnGestionarPacientes.addActionListener(e -> {
            PacientesDialog dlg = new PacientesDialog(this, Arrays.asList(sistema.obtenerPacientesArray()));
            dlg.setVisible(true);
        });
        btnProgramarCita.addActionListener(e -> {
            ProgramarCitaDialog dlg = new ProgramarCitaDialog(this, sistema, this);
            dlg.setVisible(true);
        });
        btnLogin.addActionListener(e -> {
            LoginDialog dlg = new LoginDialog(this, sistema);
            dlg.setVisible(true);
        });
        btnSalir.addActionListener(e -> System.exit(0));
    }

    // Método que los diálogos llaman para actualizar la info visible
    public void refreshInfoArea() {
        StringBuilder sb = new StringBuilder();
        sb.append(sistema.obtenerInformacionSistema()).append("\n\n");
        sb.append("DATOS REGISTRO:\n");
        String creds = sistema.obtenerResumenMedicosCredenciales();
        sb.append(creds.isEmpty() ? "No hay médicos de prueba\n" : creds).append("\n");
        mensajesTxt.setText(sb.toString());
        mensajesTxt.setCaretPosition(0);
    }
}