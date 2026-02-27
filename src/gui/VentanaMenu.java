package gui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import clases.ModeloDatos;

public class VentanaMenu extends JFrame implements ActionListener {
    private JMenuBar menuBar;
    private JMenu menuOpciones, menuAyuda;
    private JMenuItem itemRegistrar, itemConsultar, itemAcerca;
    private ModeloDatos miModelo;

    public VentanaMenu() {
        miModelo = new ModeloDatos();
        setTitle("Sistema de Gestión Escolar");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        menuBar = new JMenuBar();
        menuOpciones = new JMenu("Opciones");
        menuAyuda = new JMenu("Ayuda");

        itemRegistrar = new JMenuItem("Registrar Estudiantes");
        itemConsultar = new JMenuItem("Consultar Lista (Tabla)");
        itemAcerca = new JMenuItem("Acerca de");

        itemRegistrar.addActionListener(this);
        itemConsultar.addActionListener(this);
        itemAcerca.addActionListener(this);

        menuOpciones.add(itemRegistrar);
        menuOpciones.add(itemConsultar);
        menuAyuda.add(itemAcerca);
        menuBar.add(menuOpciones);
        menuBar.add(menuAyuda);
        setJMenuBar(menuBar);

        JLabel lblBienvenida = new JLabel("<html><center><h1>Bienvenido al Sistema</h1><p>Use el menú superior para navegar.</p></center></html>", SwingConstants.CENTER);
        add(lblBienvenida, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == itemRegistrar) {
            new VentanaPromedio(miModelo).setVisible(true);
        } else if (e.getSource() == itemConsultar) {
            new VentanaLista(miModelo.getListaEstudiantes()).setVisible(true);
        } else if (e.getSource() == itemAcerca) {
            JOptionPane.showMessageDialog(this, "Sistema de Control de Notas v2.0\nDesarrollado en Java Swing\nUso de POO y Encapsulamiento");
        }
    }
}