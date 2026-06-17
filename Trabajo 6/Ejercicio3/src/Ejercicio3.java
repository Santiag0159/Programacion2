import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ejercicio3 extends JFrame {
    private JLabel lblOpciones;
    private JButton btnConfigurar;

    public Ejercicio3() {
        setTitle("Panel de Preferencias");
        setSize(400, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        lblOpciones = new JLabel("Opciones seleccionadas: Ninguna");
        btnConfigurar = new JButton("Configurar Preferencias");

        btnConfigurar.addActionListener(e -> new DialogoPreferencias(Ejercicio3.this).setVisible(true));

        add(lblOpciones);
        add(btnConfigurar);
        setVisible(true);
    }

    class DialogoPreferencias extends JDialog {
        private JCheckBox chkOscuro, chkNotificaciones, chkAutoguardado;
        private JButton btnAceptar;

        public DialogoPreferencias(JFrame parent) {
            super(parent, "Preferencias", true);
            setLayout(new GridLayout(4, 1));
            setSize(300, 200);

            chkOscuro = new JCheckBox("Modo Oscuro");
            chkNotificaciones = new JCheckBox("Notificaciones");
            chkAutoguardado = new JCheckBox("Autoguardado");
            btnAceptar = new JButton("Aceptar");

            add(chkOscuro);
            add(chkNotificaciones);
            add(chkAutoguardado);
            add(btnAceptar);

            btnAceptar.addActionListener(e -> {
                StringBuilder seleccionados = new StringBuilder();
                if (chkOscuro.isSelected()) seleccionados.append("Modo Oscuro ");
                if (chkNotificaciones.isSelected()) seleccionados.append("Notificaciones ");
                if (chkAutoguardado.isSelected()) seleccionados.append("Autoguardado ");
                if (seleccionados.length() == 0) {
                    lblOpciones.setText("Opciones seleccionadas: Ninguna");
                } else {
                    lblOpciones.setText("Opciones seleccionadas: " + seleccionados.toString().trim());
                }
                dispose();
            });
        }
    }

    public static void main(String[] args) {
        new Ejercicio3();
    }
}