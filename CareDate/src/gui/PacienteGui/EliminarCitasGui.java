package gui.PacienteGui;

import jdbc.impl.CitaHImpl;
import model.Cita;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EliminarCitasGui extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;

    public EliminarCitasGui(int idClinica) {
        setTitle("🗑️ Eliminar Citas");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(750, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        Color fondo   = Color.decode("#D4E0E7");
        Color texto   = Color.decode("#30475E");

        Font fontTitulo = new Font("Segoe UI", Font.BOLD, 20);
        Font fontTable  = new Font("Segoe UI", Font.PLAIN, 13);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(fondo);
        panel.setBorder(new EmptyBorder(15, 25, 15, 25));

        JLabel titulo = new JLabel("Eliminar citas de la clínica #" + idClinica, SwingConstants.CENTER);
        titulo.setFont(fontTitulo);
        titulo.setForeground(texto);
        panel.add(titulo, BorderLayout.NORTH);

        String[] columnas = {"ID", "Fecha", "Hora", "Motivo", "Paciente", "Clínica"};
        modelo = new DefaultTableModel(columnas, 0);
        tabla = new JTable(modelo);
        tabla.setFont(fontTable);
        tabla.setRowHeight(24);

        cargarCitas(idClinica);

        JScrollPane scroll = new JScrollPane(tabla);
        panel.add(scroll, BorderLayout.CENTER);

        JButton eliminarBtn = new JButton("Eliminar seleccionada");
        eliminarBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        eliminarBtn.setBackground(new Color(0xF67280));
        eliminarBtn.setForeground(Color.WHITE);
        eliminarBtn.setFocusPainted(false);
        eliminarBtn.addActionListener(e -> eliminarCitaSeleccionada());

        JButton cerrarBtn = new JButton("Cerrar");
        cerrarBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        cerrarBtn.setBackground(new Color(0x96C291));
        cerrarBtn.setForeground(Color.WHITE);
        cerrarBtn.setFocusPainted(false);
        cerrarBtn.addActionListener(e -> dispose());

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(fondo);
        btnPanel.add(eliminarBtn);
        btnPanel.add(cerrarBtn);

        panel.add(btnPanel, BorderLayout.SOUTH);

        setContentPane(panel);
        setVisible(true);
    }

    private void cargarCitas(int idClinica) {
        modelo.setRowCount(0);
        try {
            List<Cita> citas = CitaHImpl.getInstance().findByClinica(idClinica);
            for (Cita c : citas) {
                modelo.addRow(new Object[]{
                        c.getIdGestionCitas(),
                        c.getDiaCita(),
                        c.getHorarioCita(),
                        c.getMotivoGeneral(),
                        c.getIdPaciente(),
                        c.getIdClinica()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar citas: " + e.getMessage());
        }
    }

    private void eliminarCitaSeleccionada() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            int idCita = (int) modelo.getValueAt(fila, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar la cita con ID " + idCita + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                boolean eliminado = CitaHImpl.getInstance().eliminarCita(idCita);
                if (eliminado) {
                    modelo.removeRow(fila);
                    JOptionPane.showMessageDialog(this, "Cita eliminada correctamente.");
                } else {
                    JOptionPane.showMessageDialog(this, "No se pudo eliminar la cita.");
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona una cita de la tabla.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EliminarCitasGui(1)); // ⚠️ Reemplaza con ID real de clínica
    }
}
