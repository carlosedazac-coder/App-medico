package gui;

import dto.Paciente;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Diálogo para listar y gestionar pacientes (ver detalles, historial, agregar receta sencilla).
 */
public class PacientesDialog extends JDialog {

    private JList<String> listaPacientes;
    private DefaultListModel<String> modeloLista;
    private List<Paciente> pacientes;

    public PacientesDialog(Frame owner, List<Paciente> pacientes) {
        super(owner, "Gestión de Pacientes", true);
        this.pacientes = pacientes;
        initComponents();
    }

    private void initComponents() {
        setSize(520,380);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout(8,8));

        modeloLista = new DefaultListModel<>();
        for (Paciente p : pacientes) {
            modeloLista.addElement(p.obtenerId() + " - " + p.obtenerNombreCompleto());
        }

        listaPacientes = new JList<>(modeloLista);
        add(new JScrollPane(listaPacientes), BorderLayout.CENTER);

        JPanel p = new JPanel();
        JButton btnVerDetalles = new JButton("Ver Detalles");
        JButton btnVerHistorial = new JButton("Ver Historial");
        JButton btnAgregarReceta = new JButton("Agregar Receta");
        JButton btnCerrar = new JButton("Cerrar");

        p.add(btnVerDetalles); p.add(btnVerHistorial); p.add(btnAgregarReceta); p.add(btnCerrar);
        add(p, BorderLayout.SOUTH);

        btnVerDetalles.addActionListener(e -> mostrarDetalles());
        btnVerHistorial.addActionListener(e -> mostrarHistorial());
        btnAgregarReceta.addActionListener(e -> agregarReceta());
        btnCerrar.addActionListener(e -> dispose());
    }

    private Paciente getPacienteSeleccionado() {
        int idx = listaPacientes.getSelectedIndex();
        if (idx >= 0) return pacientes.get(idx);
        JOptionPane.showMessageDialog(this, "Seleccione un paciente primero.", "Aviso", JOptionPane.WARNING_MESSAGE);
        return null;
    }

    private void mostrarDetalles() {
        Paciente p = getPacienteSeleccionado();
        if (p == null) return;
        String msg = "ID: " + p.obtenerId() +
                "\nNombre: " + p.obtenerNombreCompleto() +
                "\nTeléfono: " + p.obtenerTelefono() +
                "\nTipo sangre: " + p.obtenerTipoSangre() +
                "\nEstado: " + p.obtenerEstado() +
                "\nInasistencias: " + p.obtenerInasistencias();
        JOptionPane.showMessageDialog(this, msg, "Detalles", JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarHistorial() {
        Paciente p = getPacienteSeleccionado();
        if (p == null) return;
        if (p.obtenerHistorial().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay historial disponible.", "Historial", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        String texto = String.join("\n\n", p.obtenerHistorial());
        JTextArea area = new JTextArea(texto);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        JScrollPane sp = new JScrollPane(area);
        sp.setPreferredSize(new Dimension(480,320));
        JOptionPane.showMessageDialog(this, sp, "Historial de " + p.obtenerNombre(), JOptionPane.INFORMATION_MESSAGE);
    }

    private void agregarReceta() {
        Paciente p = getPacienteSeleccionado();
        if (p == null) return;
        String receta = JOptionPane.showInputDialog(this, "Ingrese receta para " + p.obtenerNombre() + ":", "Agregar Receta", JOptionPane.PLAIN_MESSAGE);
        if (receta != null && !receta.trim().isEmpty()) {
            p.obtenerHistorial().add("Receta: " + receta.trim());
            JOptionPane.showMessageDialog(this, "Receta agregada.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}