package gui.PacienteGui;

import jdbc.impl.DmedPacJdbcImpl;
import model.DatosMedPac;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.IOException;
import java.util.Objects;

public class DatosMedicosGui extends JFrame {

    private JTextField alergiasField, medicamentosField, cirugiasField, cronicasField;
    private JComboBox<String> sangreBox;

    public DatosMedicosGui() {
        setTitle("Datos Médicos del Paciente");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(650, 550);
        setLocationRelativeTo(null);
        setResizable(false);

        Color fondo   = Color.decode("#D4E0E7");
        Color texto   = Color.decode("#30475E");
        Color campos  = Color.decode("#F9F7D7");
        Color borde   = Color.decode("#CFCEC3");

        Font fontTitulo = new Font("Segoe UI", Font.BOLD, 22);
        Font fontLabel  = new Font("Segoe UI", Font.BOLD, 14);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(fondo);
        panel.setBorder(new EmptyBorder(20, 25, 20, 25));

        try {
            Image banner = ImageIO.read(Objects.requireNonNull(getClass().getResource("/imagenes/banner3.png")));
            JLabel bannerLabel = new JLabel(new ImageIcon(banner.getScaledInstance(650, 150, Image.SCALE_SMOOTH)));
            bannerLabel.setHorizontalAlignment(SwingConstants.CENTER);
            panel.add(bannerLabel, BorderLayout.NORTH);
        } catch (IOException | NullPointerException e) {
            JLabel fallback = new JLabel("Datos Médicos", SwingConstants.CENTER);
            fallback.setFont(fontTitulo);
            fallback.setForeground(texto);
            panel.add(fallback, BorderLayout.NORTH);
        }

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 15));
        formPanel.setBackground(fondo);

        JLabel alergiasLbl   = new JLabel("Alergias:");
        JLabel medLbl        = new JLabel("Medicamentos:");
        JLabel cirugiasLbl   = new JLabel("Cirugías Previas:");
        JLabel sangreLbl     = new JLabel("Tipo de Sangre:");
        JLabel cronicasLbl   = new JLabel("Enfermedades Crónicas:");

        alergiasField     = new JTextField();
        medicamentosField = new JTextField();
        cirugiasField     = new JTextField();
        cronicasField     = new JTextField();

        String[] tiposSangre = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        sangreBox = new JComboBox<>(tiposSangre);
        sangreBox.setFont(fontLabel);
        sangreBox.setBackground(campos);
        sangreBox.setBorder(BorderFactory.createLineBorder(borde));

        for (JLabel lbl : new JLabel[]{alergiasLbl, medLbl, cirugiasLbl, sangreLbl, cronicasLbl}) {
            lbl.setFont(fontLabel);
            lbl.setForeground(texto);
        }

        for (JTextField tf : new JTextField[]{alergiasField, medicamentosField, cirugiasField, cronicasField}) {
            tf.setFont(fontLabel);
            tf.setBackground(campos);
            tf.setBorder(BorderFactory.createLineBorder(borde));
        }

        formPanel.add(alergiasLbl);   formPanel.add(alergiasField);
        formPanel.add(medLbl);        formPanel.add(medicamentosField);
        formPanel.add(cirugiasLbl);   formPanel.add(cirugiasField);
        formPanel.add(sangreLbl);     formPanel.add(sangreBox);
        formPanel.add(cronicasLbl);   formPanel.add(cronicasField);

        panel.add(formPanel, BorderLayout.CENTER);

        JButton guardarBtn = new JButton("Guardar");
        guardarBtn.setFont(fontLabel);
        guardarBtn.setBackground(new Color(0x96C291));
        guardarBtn.setForeground(Color.WHITE);
        guardarBtn.setFocusPainted(false);
        guardarBtn.addActionListener(e -> guardarDatos());

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(fondo);
        btnPanel.add(guardarBtn);

        panel.add(btnPanel, BorderLayout.SOUTH);

        setContentPane(panel);
        setVisible(true);
    }

    private void guardarDatos() {
        try {
            DatosMedPac datos = new DatosMedPac();
            datos.setAlergias(alergiasField.getText());
            datos.setMedicamentos(medicamentosField.getText());
            datos.setCirugiasPre(cirugiasField.getText());
            datos.setTipoSangre((String) sangreBox.getSelectedItem());
            datos.setEnfCronicas(cronicasField.getText());

            int idPaciente = 1; // ⚠️ Temporal

            boolean exito = DmedPacJdbcImpl.getInstance().save(datos, idPaciente);

            if (exito) {
                JOptionPane.showMessageDialog(this, "✅ Datos médicos guardados correctamente.");
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Error al guardar los datos.");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
        }
    }

    private void limpiarCampos() {
        alergiasField.setText("");
        medicamentosField.setText("");
        cirugiasField.setText("");
        sangreBox.setSelectedIndex(0);
        cronicasField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DatosMedicosGui::new);
    }
}
