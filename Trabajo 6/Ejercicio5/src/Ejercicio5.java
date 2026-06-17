import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ejercicio5 extends JFrame {
    private JTextField txtNombre;
    private JButton btnSaludar;
    private JLabel lblMensaje;


    public Ejercicio5() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Ejemplo con GroupLayout (similar a NetBeans)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);

        JLabel lblInstruccion = new JLabel("Introduce tu nombre:");
        txtNombre = new JTextField(15);
        btnSaludar = new JButton("Saludar");
        lblMensaje = new JLabel(" ");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(lblInstruccion)
                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnSaludar)
                .addComponent(lblMensaje)
        );

        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addComponent(lblInstruccion)
                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnSaludar)
                .addComponent(lblMensaje)
        );

        btnSaludar.addActionListener(e -> {
            String nombre = txtNombre.getText();
            lblMensaje.setText("¡Hola, " + nombre + "!");
        });

        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new Ejercicio5().setVisible(true));
    }
}