import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ejercicio1 extends JFrame implements ActionListener {
    private JTextField txtNombre;
    private JLabel lblResultado;
    private JButton btnSaludar;

    public Ejercicio1(){
        setTitle("Formulario Interactivo");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1));

        JLabel lblInstruccion = new JLabel("Introduce tu nombre:");
        txtNombre = new JTextField(20);
        btnSaludar = new JButton("Saludar");
        btnSaludar.addActionListener(this);
        lblResultado = new JLabel("");

        panel.add(lblInstruccion);
        panel.add(txtNombre);
        panel.add(btnSaludar);
        panel.add(lblResultado);

        add(panel);
        setVisible(true);
    }


    @Override 
    public void actionPerformed(ActionEvent e){
        String nombre = txtNombre.getText();
        lblResultado.setText("Holaa, " + nombre + "!!1");
    }
    public static void main(String[] args){
        new Ejercicio1();
    }
}
