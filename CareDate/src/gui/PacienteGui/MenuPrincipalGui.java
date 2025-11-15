package gui.PacienteGui;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.IOException;
import java.util.Objects;

public class MenuPrincipalGui extends JFrame {

    public MenuPrincipalGui() {
        setTitle("🏥 Menú Principal - CareDate");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(650, 700);
        setLocationRelativeTo(null);
        setResizable(false);

        Color fondo    = Color.decode("#F0F4F8");
        Color texto    = Color.decode("#30475E");
        Color botones  = new Color(0x45A29E);
        Color borde    = Color.decode("#CFCEC3");

        Font fontTitulo = new Font("Segoe UI", Font.BOLD, 24);
        Font fontBtn    = new Font("Segoe UI", Font.BOLD, 16);

        JPanel panel = new JPanel();
        panel.setBackground(fondo);
        panel.setLayout(new BorderLayout());
        panel.setBorder(new EmptyBorder(20, 40, 20, 40));

        // === Logo ===
        try {
            Image logo = ImageIO.read(Objects.requireNonNull(getClass().getResource("/imagenes/logo_rs.png")));
            JLabel logoLabel = new JLabel(new ImageIcon(logo.getScaledInstance(150, 150, Image.SCALE_SMOOTH)));
            logoLabel.setHorizontalAlignment(SwingConstants.CENTER);
            panel.add(logoLabel, BorderLayout.NORTH);
        } catch (IOException | NullPointerException e) {
            JLabel fallback = new JLabel("CareDate", SwingConstants.CENTER);
            fallback.setFont(fontTitulo);
            fallback.setForeground(texto);
            panel.add(fallback, BorderLayout.NORTH);
        }

        // === Botones funcionales ===
        JPanel btnPanel = new JPanel(new GridLayout(7, 1, 15, 15));
        btnPanel.setBackground(fondo);

        String[] labels = {
                "👤 Registro de Paciente",
                "📅 Agendar Cita",
                "📋 Consultar Citas",
                "🩺 Datos Médicos",
                "🏠 Registro Domicilio",
                "🗑️ Eliminar Citas",
                "🚪 Salir"
        };

        for (String label : labels) {
            JButton btn = new JButton(label);
            btn.setFont(fontBtn);
            btn.setBackground(botones);
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createLineBorder(borde));
            btnPanel.add(btn);

            btn.addActionListener(e -> lanzarVentana(e.getActionCommand()));
        }

        panel.add(btnPanel, BorderLayout.CENTER);
        setContentPane(panel);
        setVisible(true);
    }

    private void lanzarVentana(String comando) {
        try {
            switch (comando) {
                case "👤 Registro de Paciente" -> new PacienteGui();
                case "📅 Agendar Cita" -> new gui.PacienteGui.AgendarCitaGui();
                case "📋 Consultar Citas" -> {
                    String id = JOptionPane.showInputDialog(this, "ID de clínica:");
                    if (id != null) new gui.PacienteGui.ConsultarCitasGui(Integer.parseInt(id));
                }
                case "🩺 Datos Médicos" -> new gui.PacienteGui.DatosMedicosGui();
                case "🏠 Registro Domicilio" -> new RegistroDomicilioGui();
                case "🗑️ Eliminar Citas" -> {
                    String id = JOptionPane.showInputDialog(this, "ID de clínica:");
                    if (id != null) new gui.PacienteGui.EliminarCitasGui(Integer.parseInt(id));
                }
                case "🚪 Salir" -> System.exit(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "❌ No se pudo abrir la ventana:\n" + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MenuPrincipalGui::new);
    }
}
