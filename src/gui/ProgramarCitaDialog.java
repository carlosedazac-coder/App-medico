package gui;

import dto.Cita;
import dto.Medico;
import dto.Paciente;
import dto.SistemaGestorCitas;

import javax.swing.*;
import java.awt.*;

/**
 * Dialog para programar una cita (seleccionar paciente, médico...).
 */
public class ProgramarCitaDialog extends JDialog {

    private JComboBox<String> cbPacientes;
    private JComboBox<String> cbMedicos;
    private JComboBox<String> cbEspecialidades;
    private JTextField tfFecha;
    private JTextField tfHora;
    private SistemaGestorCitas sistema;
    private Ventana parent;

    public ProgramarCitaDialog(Frame owner, SistemaGestorCitas sistema, Ventana parent) {
        super(owner, "Programar Cita", true);
        this.parent = parent;
        this.sistema = sistema;
        initComponents();
        cargarDatos();
    }

    private void initComponents() {
        setSize(480,300);
        setLocationRelativeTo(getParent());
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6,6,6,6);
        c.fill = GridBagConstraints.HORIZONTAL;

        cbPacientes = new JComboBox<>();
        cbMedicos = new JComboBox<>();
        cbEspecialidades = new JComboBox<>();
        tfFecha = new JTextField("25/10/2024");
        tfHora = new JTextField("08:00");

        c.gridx = 0; c.gridy = 0; add(new JLabel("Paciente:"), c);
        c.gridx = 1; add(cbPacientes, c);
        c.gridx = 0; c.gridy = 1; add(new JLabel("Médico:"), c);
        c.gridx = 1; add(cbMedicos, c);
        c.gridx = 0; c.gridy = 2; add(new JLabel("Especialidad:"), c);
        c.gridx = 1; add(cbEspecialidades, c);
        c.gridx = 0; c.gridy = 3; add(new JLabel("Fecha (dd/mm/yyyy):"), c);
        c.gridx = 1; add(tfFecha, c);
        c.gridx = 0; c.gridy = 4; add(new JLabel("Hora (HH:mm):"), c);
        c.gridx = 1; add(tfHora, c);

        JPanel p = new JPanel();
        JButton btnProgramar = new JButton("Programar");
        JButton btnCancelar = new JButton("Cancelar");
        p.add(btnProgramar); p.add(btnCancelar);
        c.gridx = 0; c.gridy = 5; c.gridwidth = 2; add(p, c);

        btnProgramar.addActionListener(e -> programarCitaAction());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void cargarDatos() {
        cbPacientes.removeAllItems();
        for (Paciente p : sistema.obtenerPacientesArray()) {
            cbPacientes.addItem(p.obtenerId() + " - " + p.obtenerNombreCompleto());
        }

        cbMedicos.removeAllItems();
        for (Medico m : sistema.obtenerMedicosArray()) {
            cbMedicos.addItem(m.obtenerId() + " - " + m.obtenerNombreCompleto());
        }

        cbEspecialidades.removeAllItems();
        for (String esp : sistema.obtenerNombresEspecialidades()) cbEspecialidades.addItem(esp);
    }

    private void programarCitaAction() {
        if (cbPacientes.getSelectedItem() == null || cbMedicos.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Seleccione paciente y médico", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String pacienteItem = (String) cbPacientes.getSelectedItem();
        String medicoItem = (String) cbMedicos.getSelectedItem();
        String idPaciente = pacienteItem.split(" - ")[0].trim();
        String idMedico = medicoItem.split(" - ")[0].trim();
        String fecha = tfFecha.getText().trim();
        String hora = tfHora.getText().trim();
        String esp = (String) cbEspecialidades.getSelectedItem();

        Cita c = sistema.programarCita(idPaciente, idMedico, fecha, hora, esp);
        if (c != null) {
            JOptionPane.showMessageDialog(this, "Cita programada: " + c.obtenerIdCita());
            if (parent != null) parent.refreshInfoArea();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Error al programar la cita. Verifique datos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
