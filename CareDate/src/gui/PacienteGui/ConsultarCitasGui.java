package gui.PacienteGui;

import jdbc.impl.CitaHImpl;
import model.Cita;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ConsultarCitasGui extends JFrame {

    public ConsultarCitasGui(int idClinica) {
        setTitle("Citas de la Clínica " + idClinica);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(800, 400);
        setLocationRelativeTo(null);

        Color fondo    = Color.decode("#F0F4F8");
        Color encabezado = Color.decode("#30475E");
        Color letras   = Color.BLACK;

        Font fontTitulo = new Font("Segoe UI", Font.BOLD, 20);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(fondo);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("Citas registradas para la clínica ID: " + idClinica, JLabel.CENTER);
        titulo.setFont(fontTitulo);
        titulo.setForeground(encabezado);
        panel.add(titulo, BorderLayout.NORTH);

        // === Tabla ===
        String[] columnas = {"ID", "Fecha", "Hora", "Motivo", "Notas Médicas", "Paciente", "Clínica"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        List<Cita> citas = CitaHImpl.getInstance().findByClinica(idClinica);

        for (Cita cita : citas) {
            Object[] fila = {
                    cita.getIdGestionCitas(),
                    cita.getDiaCita(),
                    cita.getHorarioCita(),
                    cita.getMotivoGeneral(),
                    cita.getNotasMed(),
                    cita.getIdPaciente(),
                    cita.getIdClinica()
            };
            modelo.addRow(fila);
        }

        panel.add(scroll, BorderLayout.CENTER);
        setContentPane(panel);
        setVisible(true);
    }
}
