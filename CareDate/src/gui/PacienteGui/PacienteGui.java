package gui.PacienteGui;

import jdbc.impl.PacienteJdbcImpl;
import model.Paciente;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.IOException;
import java.util.Objects;

public class PacienteGui extends JFrame {

    private JTextField nombreField, aPaternoField, aMaternoField, curpField, fechaNacField, emailField;
    private JComboBox<String> sexoBox;

    public PacienteGui() {
        setTitle("🩺 Registro de Paciente");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(650, 680);
        setLocationRelativeTo(null);
        setResizable(false);

        // Paleta de colores
        Color fondo    = Color.decode("#D4E0E7");
        Color texto    = Color.decode("#30475E");
        Color entrada  = Color.decode("#F9F7D7");
        Color borde    = Color.decode("#CFCEC3");

        Font fontTitulo = new Font("Segoe UI", Font.BOLD, 22);
        Font fontLabel  = new Font("Segoe UI", Font.BOLD, 14);
        Font fontField  = new Font("Segoe UI", Font.PLAIN, 14);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(fondo);
        mainPanel.setBorder(new EmptyBorder(15, 25, 15, 25));

        // Banner
        try {
            Image bannerImg = ImageIO.read(Objects.requireNonNull(getClass().getResource("/imagenes/banner1.png")));
            JLabel banner = new JLabel(new ImageIcon(bannerImg.getScaledInstance(600, 160, Image.SCALE_SMOOTH)));
            banner.setHorizontalAlignment(SwingConstants.CENTER);
            mainPanel.add(banner, BorderLayout.NORTH);
        } catch (IOException | NullPointerException e) {
            JLabel fallback = new JLabel("Registro de Paciente", SwingConstants.CENTER);
            fallback.setFont(fontTitulo);
            fallback.setForeground(texto);
            mainPanel.add(fallback, BorderLayout.NORTH);
        }

        // Formulario
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        formPanel.setBackground(fondo);

        JLabel nombreLbl   = new JLabel("Nombre:");
        JLabel aPaternoLbl = new JLabel("Apellido Paterno:");
        JLabel aMaternoLbl = new JLabel("Apellido Materno:");
        JLabel curpLbl     = new JLabel("CURP:");
        JLabel fechaLbl    = new JLabel("Fecha de Nacimiento:");
        JLabel emailLbl    = new JLabel("Email:");
        JLabel sexoLbl     = new JLabel("Sexo:");

        nombreField    = new JTextField(); aPaternoField = new JTextField();
        aMaternoField  = new JTextField(); curpField     = new JTextField();
        fechaNacField  = new JTextField(); emailField    = new JTextField();
        sexoBox        = new JComboBox<>(new String[]{"Selecciona", "Masculino", "Femenino", "Otro"});

        JTextField[] campos = {nombreField, aPaternoField, aMaternoField, curpField, fechaNacField, emailField};
        for (JTextField c : campos) {
            c.setBackground(entrada);
            c.setFont(fontField);
            c.setBorder(BorderFactory.createLineBorder(borde));
        }
        sexoBox.setBackground(entrada);
        sexoBox.setFont(fontField);

        JLabel[] etiquetas = {nombreLbl, aPaternoLbl, aMaternoLbl, curpLbl, fechaLbl, emailLbl, sexoLbl};
        for (JLabel l : etiquetas) {
            l.setFont(fontLabel);
            l.setForeground(texto);
        }

        formPanel.add(nombreLbl);   formPanel.add(nombreField);
        formPanel.add(aPaternoLbl); formPanel.add(aPaternoField);
        formPanel.add(aMaternoLbl); formPanel.add(aMaternoField);
        formPanel.add(curpLbl);     formPanel.add(curpField);
        formPanel.add(fechaLbl);    formPanel.add(fechaNacField);
        formPanel.add(emailLbl);    formPanel.add(emailField);
        formPanel.add(sexoLbl);     formPanel.add(sexoBox);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Botón guardar
        JButton guardarBtn = new JButton("Guardar");
        guardarBtn.setBackground(new Color(0x96C291));
        guardarBtn.setForeground(Color.WHITE);
        guardarBtn.setFont(fontLabel);
        guardarBtn.setFocusPainted(false);
        guardarBtn.addActionListener(e -> guardarPaciente());

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(fondo);
        btnPanel.add(guardarBtn);

        mainPanel.add(btnPanel, BorderLayout.SOUTH);
        setContentPane(mainPanel);
        setVisible(true);
    }

    private void guardarPaciente() {
        try {
            Paciente paciente = new Paciente();
            paciente.setNombre(nombreField.getText());
            paciente.setaPaterno(aPaternoField.getText());
            paciente.setaMaterno(aMaternoField.getText());
            paciente.setCurp(curpField.getText());
            paciente.setFechaNac(fechaNacField.getText());
            paciente.setEmail(emailField.getText());
            paciente.setSexo(sexoBox.getSelectedItem().toString().charAt(0));

            boolean resultado = PacienteJdbcImpl.getInstance().save(paciente);
            if (resultado) {
                JOptionPane.showMessageDialog(this, "✅ Paciente guardado correctamente.");
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Error al guardar paciente.");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "❌ Error: " + ex.getMessage());
        }
    }

    private void limpiarFormulario() {
        nombreField.setText("");
        aPaternoField.setText("");
        aMaternoField.setText("");
        curpField.setText("");
        fechaNacField.setText("");
        emailField.setText("");
        sexoBox.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(PacienteGui::new);
    }
}
