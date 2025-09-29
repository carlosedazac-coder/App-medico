package gui;

import dto.Cita;
import dto.Medico;
import dto.SistemaGestorCitas;

import javax.swing.*;
import java.awt.*;

/**
 * Diálogo que muestra las citas de un médico en la fecha de prueba.
 */
public class CitasDialog extends JDialog {

    private JTextArea taCitas;
    private SistemaGestorCitas sistema;
    private Medico medico;

    public CitasDialog(Dialog owner, SistemaGestorCitas sistema, Medico medico) {
        super(owner, "Citas del médico", true);
        this.sistema = sistema;
        this.medico = medico;
        initComponents();
        cargarCitasHoy();
    }

    private void initComponents() {
        setSize(520,360);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout(8,8));

        JLabel titulo = new JLabel("Citas de: " + medico.obtenerNombreCompleto(), SwingConstants.CENTER);
        titulo.setFont(new Font("Tahoma", Font.BOLD, 14));
        add(titulo, BorderLayout.NORTH);

        taCitas = new JTextArea();
        taCitas.setEditable(false);
        taCitas.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        add(new JScrollPane(taCitas), BorderLayout.CENTER);

        JPanel p = new JPanel();
        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dispose());
        p.add(btnCerrar);
        add(p, BorderLayout.SOUTH);
    }

    private void cargarCitasHoy() {
        String fechaHoy = "25/10/2024"; // fecha de prueba
        Cita[] citasHoy = sistema.obtenerCitasPorMedicoYFecha(medico.obtenerId(), fechaHoy);

        StringBuilder sb = new StringBuilder();
        sb.append("CITAS PARA ").append(fechaHoy)
                .append(" (Médico: ").append(medico.obtenerId()).append(")\n\n");

        if (citasHoy == null || citasHoy.length == 0) {
            sb.append("No hay citas programadas para este día.\n");
        } else {
            for (int i = 0; i < citasHoy.length; i++) {
                sb.append((i+1)).append(". ").append(citasHoy[i].obtenerInformacionCompleta()).append("\n\n");
            }
        }
        taCitas.setText(sb.toString());
        taCitas.setCaretPosition(0);
    }
}