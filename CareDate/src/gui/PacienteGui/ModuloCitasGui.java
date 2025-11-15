package gui.PacienteGui;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.IOException;
import java.util.Objects;

public class ModuloCitasGui extends JFrame {

    public ModuloCitasGui() {
        setTitle("Módulo de Citas");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(550, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        Color fondo       = Color.decode("#D4E0E7");
        Color texto       = Color.decode("#30475E");
        Color colorBoton  = new Color(0x45A29E);
        Color borde       = Color.decode("#CFCEC3");

        Font fontTitulo = new Font("Segoe UI", Font.BOLD, 22);
        Font fontBtn    = new Font("Segoe UI", Font.BOLD, 15);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(fondo);
        panel.setBorder(new EmptyBorder(20, 30, 20, 30));

        // === Banner ===
        try {
            Image banner = ImageIO.read(Objects.requireNonNull(getClass().getResource("/imagenes/banner4.png")));
            JLabel bannerLabel = new JLabel(new ImageIcon(banner.getScaledInstance(500, 140, Image.SCALE_SMOOTH)));
            bannerLabel.setHorizontalAlignment(SwingConstants.CENTER);
            panel.add(bannerLabel, BorderLayout.NORTH);
        } catch (IOException | NullPointerException e) {
            JLabel fallback = new JLabel("Módulo de Citas", SwingConstants.CENTER);
            fallback.setFont(fontTitulo);
            fallback.setForeground(texto);
            panel.add(fallback, BorderLayout.NORTH);
        }

        // === Botones ===
        JPanel botones = new JPanel(new GridLayout(4, 1, 15, 15));
        botones.setOpaque(false);

        String[] acciones = {
                "Agendar Cita",
                "Consultar Citas",
                "Eliminar Citas",
                "Volver al Menú Principal"
        };

        for (String textoBtn : acciones) {
            JButton btn = new JButton(textoBtn);
            btn.setFont(fontBtn);
            btn.setBackground(colorBoton);
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.addActionListener(e -> ejecutarAccion(textoBtn));
            botones.add(btn);
        }

        panel.add(botones, BorderLayout.CENTER);
        setContentPane(panel);
        setVisible(true);
    }

    private void ejecutarAccion(String texto) {
        switch (texto) {
            case "📅 Agendar Cita" -> new gui.PacienteGui.AgendarCitaGui();
            case "📋 Consultar Citas" -> {
                String id = JOptionPane.showInputDialog(this, "ID de clínica:");
                if (id != null && !id.isBlank()) {
                    new gui.PacienteGui.ConsultarCitasGui(Integer.parseInt(id));
                }
            }
            case "🗑️ Eliminar Citas" -> {
                String id = JOptionPane.showInputDialog(this, "ID de clínica:");
                if (id != null && !id.isBlank()) {
                    new gui.PacienteGui.EliminarCitasGui(Integer.parseInt(id));
                }
            }
            case "🔙 Volver al Menú Principal" -> dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ModuloCitasGui::new);
    }
}
