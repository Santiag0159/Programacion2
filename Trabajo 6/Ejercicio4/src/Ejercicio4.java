import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ejercicio4 extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private final String CONTRASENA_SECRETA = "1234";

    public Ejercicio4() {
        setTitle("Login");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 2));

        JLabel lblUsuario = new JLabel("Usuario:");
        txtUsuario = new JTextField(15);
        JLabel lblContrasena = new JLabel("Contraseña:");
        txtContrasena = new JPasswordField(15);
        txtContrasena.setEchoChar('*');
        JButton btnOK = new JButton("OK");

        add(lblUsuario);
        add(txtUsuario);
        add(lblContrasena);
        add(txtContrasena);
        add(new JLabel());
        add(btnOK);

        btnOK.addActionListener(e -> {
            String password = new String(txtContrasena.getPassword());
            if (CONTRASENA_SECRETA.equals(password)) {
                JOptionPane.showMessageDialog(Ejercicio4.this, "Acceso correcto");
            } else {
                JOptionPane.showMessageDialog(Ejercicio4.this, "Contraseña incorrecta");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Ejercicio4();
    }
}