import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ejercicio2 extends JFrame implements ActionListener {
    private JTextArea textArea;
    private JMenuItem limpiarItem, salirItem;

    public Ejercicio2() {
        setTitle("Mini Editor de Texto");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();
        JMenu menuArchivo = new JMenu("Archivo");
        limpiarItem = new JMenuItem("Limpiar texto");
        salirItem = new JMenuItem("Salir");
        limpiarItem.addActionListener(this);
        salirItem.addActionListener(this);
        menuArchivo.add(limpiarItem);
        menuArchivo.add(salirItem);
        menuBar.add(menuArchivo);
        setJMenuBar(menuBar);

        textArea = new JTextArea(10, 30);
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == limpiarItem) {
            textArea.setText("");
        } else if (e.getSource() == salirItem) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new Ejercicio2();
    }
}