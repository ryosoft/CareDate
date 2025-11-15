package gui.PacienteGui;

import jdbc.impl.CitaHImpl;
import model.Cita;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.util.Objects;

public class AgendarCitaGui extends JFrame {
    private JTextField fechaField, horaField, motivoField;

    public AgendarCitaGui() {
        setTitle("Agendar Cita");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(550, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        Color fondo    = Color.decode("#D4E0E7");
        Color texto    = Color.decode("#30475E");
        Color entrada  = Color.decode("#F9F7D7");
        Color borde    = Color.decode("#CFCEC3");

        Font fontTitulo = new Font("Segoe UI", Font.BOLD, 22);
        Font fontLabel  = new Font("Segoe UI", Font.BOLD, 14);
        Font fontField  = new Font("Segoe UI", Font.PLAIN, 14);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(fondo);
        panel.setBorder(new EmptyBorder(15, 25, 15, 25));

        try {
            Image banner = ImageIO.read(Objects.requireNonNull(getClass().getResource("/imagenes/banner5.png")));
            JLabel bannerLabel = new JLabel(new ImageIcon(banner.getScaledInstance(500, 130, Image.SCALE_SMOOTH)));
            bannerLabel.setHorizontalAlignment(SwingConstants.CENTER);
            panel.add(bannerLabel, BorderLayout.NORTH);
        } catch (IOException | NullPointerException e) {
            JLabel fallback = new JLabel("Agendar Cita", SwingConstants.CENTER);
            fallback.setFont(fontTitulo);
            fallback.setForeground(texto);
            panel.add(fallback, BorderLayout.NORTH);
        }

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 15));
        formPanel.setBackground(fondo);

        JLabel fechaLbl  = new JLabel("Fecha (AAAA-MM-DD):");
        JLabel horaLbl   = new JLabel("Hora (HH:MM:SS):");
        JLabel motivoLbl = new JLabel("Motivo:");

        fechaField  = new JTextField();
        horaField   = new JTextField();
        motivoField = new JTextField();

        for (JLabel l : new JLabel[]{fechaLbl, horaLbl, motivoLbl}) {
            l.setFont(fontLabel);
            l.setForeground(texto);
        }

        for (JTextField f : new JTextField[]{fechaField, horaField, motivoField}) {
            f.setFont(fontField);
            f.setBackground(entrada);
            f.setBorder(BorderFactory.createLineBorder(borde));
        }

        formPanel.add(fechaLbl);   formPanel.add(fechaField);
        formPanel.add(horaLbl);    formPanel.add(horaField);
        formPanel.add(motivoLbl);  formPanel.add(motivoField);

        panel.add(formPanel, BorderLayout.CENTER);

        JButton agendarBtn = new JButton("Agendar");
        agendarBtn.setBackground(new Color(0x96C291));
        agendarBtn.setForeground(Color.WHITE);
        agendarBtn.setFont(fontLabel);
        agendarBtn.setFocusPainted(false);
        agendarBtn.addActionListener(e -> guardarCita());

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(fondo);
        btnPanel.add(agendarBtn);

        panel.add(btnPanel, BorderLayout.SOUTH);
        setContentPane(panel);
        setVisible(true);
    }

    private void guardarCita() {
        try {
            Date fecha = Date.valueOf(fechaField.getText()); // "YYYY-MM-DD"
            Time hora = Time.valueOf(horaField.getText());   // "HH:MM:SS"

            Cita cita = new Cita();
            cita.setDiaCita(fecha);
            cita.setHorarioCita(hora);
            cita.setMotivoGeneral(motivoField.getText());

            // Valores temporales o predeterminados
            cita.setNotasMed("");      // Por ahora vacío
            cita.setIdPaciente(1);     // Asignación temporal
            cita.setIdClinica(1);      // Asignación temporal

            boolean resultado = CitaHImpl.getInstance().agendarCita(cita);

            if (resultado) {
                JOptionPane.showMessageDialog(this, "Cita agendada correctamente.");
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al agendar la cita.");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void limpiarCampos() {
        fechaField.setText("");
        horaField.setText("");
        motivoField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AgendarCitaGui::new);
    }
}
