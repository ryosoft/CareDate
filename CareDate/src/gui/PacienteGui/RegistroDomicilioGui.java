package gui.PacienteGui;

import jdbc.impl.DireccionJdbcImpl;
import model.Direccion;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class RegistroDomicilioGui extends JFrame {

    private JTextField calleField, numeroField, coloniaField, alcaldiaField, cpField;

    public RegistroDomicilioGui() {
        setTitle("Registro de Domicilio");
        setSize(600, 450);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        Color fondo   = Color.decode("#E8F0FE");
        Color texto   = Color.decode("#2C3E50");
        Color campos  = Color.WHITE;
        Color borde   = Color.decode("#B0BEC5");

        Font fontTitulo = new Font("Segoe UI", Font.BOLD, 20);
        Font fontLabel  = new Font("Segoe UI", Font.BOLD, 14);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(fondo);
        panel.setBorder(new EmptyBorder(20, 30, 20, 30));

        JLabel titulo = new JLabel("Registro de Domicilio del Paciente", SwingConstants.CENTER);
        titulo.setFont(fontTitulo);
        titulo.setForeground(texto);
        panel.add(titulo, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBackground(fondo);

        JLabel calleLbl     = new JLabel("Calle:");
        JLabel numeroLbl    = new JLabel("Número:");
        JLabel coloniaLbl   = new JLabel("Colonia:");
        JLabel alcaldiaLbl  = new JLabel("Alcaldía:");
        JLabel cpLbl        = new JLabel("Código Postal:");

        calleField     = new JTextField();
        numeroField    = new JTextField();
        coloniaField   = new JTextField();
        alcaldiaField  = new JTextField();
        cpField        = new JTextField();

        JLabel[] labels = {calleLbl, numeroLbl, coloniaLbl, alcaldiaLbl, cpLbl};
        JTextField[] fields = {calleField, numeroField, coloniaField, alcaldiaField, cpField};

        for (JLabel l : labels) {
            l.setFont(fontLabel);
            l.setForeground(texto);
        }

        for (JTextField f : fields) {
            f.setFont(fontLabel);
            f.setBackground(campos);
            f.setBorder(BorderFactory.createLineBorder(borde));
        }

        formPanel.add(calleLbl);     formPanel.add(calleField);
        formPanel.add(numeroLbl);    formPanel.add(numeroField);
        formPanel.add(coloniaLbl);   formPanel.add(coloniaField);
        formPanel.add(alcaldiaLbl);  formPanel.add(alcaldiaField);
        formPanel.add(cpLbl);        formPanel.add(cpField);

        panel.add(formPanel, BorderLayout.CENTER);

        JButton guardarBtn = new JButton("Guardar");
        guardarBtn.setFont(fontLabel);
        guardarBtn.setBackground(new Color(0x42A5F5));
        guardarBtn.setForeground(Color.WHITE);
        guardarBtn.setFocusPainted(false);
        guardarBtn.addActionListener(e -> guardarDireccion());

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(fondo);
        btnPanel.add(guardarBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);

        setContentPane(panel);
        setVisible(true);
    }

    private void guardarDireccion() {
        try {
            Direccion direccion = new Direccion();
            direccion.setCalleP(calleField.getText());
            direccion.setColoniaP(coloniaField.getText());
            direccion.setAlcaldiaP(alcaldiaField.getText());
            direccion.setNumeroP(Integer.parseInt(numeroField.getText()));
            direccion.setCpP(Integer.parseInt(cpField.getText()));

            boolean resultado = DireccionJdbcImpl.getInstance().save(direccion);

            if (resultado) {
                JOptionPane.showMessageDialog(this, "✅ Dirección registrada con éxito.");
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Error al guardar la dirección.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "⚠️ Número y código postal deben ser enteros.");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "❌ Error inesperado: " + e.getMessage());
        }
    }

    private void limpiarCampos() {
        calleField.setText("");
        numeroField.setText("");
        coloniaField.setText("");
        alcaldiaField.setText("");
        cpField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RegistroDomicilioGui::new);
    }
}
