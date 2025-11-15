package gui.PacienteGui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class SeleccionClinicaGui extends JFrame {
    private JComboBox<String> clinicaBox;

    public SeleccionClinicaGui() {
        setTitle("🏥 Selección de Clínica");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        Color fondo    = Color.decode("#D4E0E7");
        Color texto    = Color.decode("#30475E");
        Color entrada  = Color.decode("#F9F7D7");
        Color borde    = Color.decode("#CFCEC3");

        Font fontTitulo = new Font("Segoe UI", Font.BOLD, 20);
        Font fontLbl    = new Font("Segoe UI", Font.BOLD, 14);

        JPanel panel = new JPanel(new BorderLayout(15, 20));
        panel.setBackground(fondo);
        panel.setBorder(new EmptyBorder(30, 30, 30, 30));

        JLabel titulo = new JLabel("Selecciona la clínica", SwingConstants.CENTER);
        titulo.setFont(fontTitulo);
        titulo.setForeground(texto);
        panel.add(titulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridLayout(2, 1, 15, 10));
        centro.setBackground(fondo);

        JLabel lbl = new JLabel("Clínica:", SwingConstants.CENTER);
        lbl.setFont(fontLbl);
        lbl.setForeground(texto);

        clinicaBox = new JComboBox<>(new String[]{
                "1 - Clínica Roma Norte",
                "2 - Clínica Sur Hidalgo",
                "3 - Clínica CDMX Central"
        });
        clinicaBox.setFont(fontLbl);
        clinicaBox.setBackground(entrada);
        clinicaBox.setBorder(BorderFactory.createLineBorder(borde));

        centro.add(lbl);
        centro.add(clinicaBox);

        JButton aceptarBtn = new JButton("Aceptar");
        aceptarBtn.setFont(fontLbl);
        aceptarBtn.setBackground(new Color(0x45A29E));
        aceptarBtn.setForeground(Color.WHITE);
        aceptarBtn.setFocusPainted(false);
        aceptarBtn.addActionListener(e -> {
            String seleccion = (String) clinicaBox.getSelectedItem();
            JOptionPane.showMessageDialog(this, "Seleccionaste: " + seleccion);
            dispose();
        });

        panel.add(centro, BorderLayout.CENTER);
        panel.add(aceptarBtn, BorderLayout.SOUTH);
        setContentPane(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SeleccionClinicaGui::new);
    }
}
