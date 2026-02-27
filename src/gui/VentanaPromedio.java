package gui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import entidades.Estudiante;
import clases.*;

public class VentanaPromedio extends JFrame implements ActionListener {
    private JTextField txtDoc, txtNombre, txtMateria, txtN1, txtN2, txtN3;
    private JButton btnCalcular, btnLimpiar, btnConsultar, btnEliminar, btnActualizar;
    private JLabel lblResultado;
    private ModeloDatos miModelo;
    private Procesos misProcesos = new Procesos();

    public VentanaPromedio(ModeloDatos modeloRecibido) {
        this.miModelo = modeloRecibido;
        setTitle("Registro de Estudiantes");
        setSize(600, 450);
        setLayout(null);
        setLocationRelativeTo(null);
        iniciarComponentes();
    }

    private void iniciarComponentes() {
        crearL("Documento:", 20, 40); txtDoc = crearT(120, 40, 150);
        crearL("Nombre:", 20, 80); txtNombre = crearT(120, 80, 200);
        crearL("Materia:", 20, 120); txtMateria = crearT(120, 120, 150);
        crearL("Nota 1:", 20, 160); txtN1 = crearT(80, 160, 50);
        crearL("Nota 2:", 150, 160); txtN2 = crearT(210, 160, 50);
        crearL("Nota 3:", 280, 160); txtN3 = crearT(340, 160, 50);

        lblResultado = new JLabel("Resultado: ");
        lblResultado.setBounds(20, 200, 550, 25);
        lblResultado.setFont(new Font("Arial", Font.BOLD, 14));
        add(lblResultado);

        btnCalcular = cB("Registrar", 20, 250, 120);
        btnActualizar = cB("Actualizar", 150, 250, 120);
        btnConsultar = cB("Consultar", 280, 250, 120);
        btnEliminar = cB("Eliminar", 410, 250, 120);
        btnLimpiar = cB("Limpiar", 20, 300, 120);
    }

    private void crearL(String t, int x, int y) {
        JLabel l = new JLabel(t); l.setBounds(x, y, 100, 25); add(l);
    }
    private JTextField crearT(int x, int y, int w) {
        JTextField t = new JTextField(); t.setBounds(x, y, w, 25); add(t); return t;
    }
    private JButton cB(String t, int x, int y, int w) {
        JButton b = new JButton(t); b.setBounds(x, y, w, 25); b.addActionListener(this); add(b); return b;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCalcular) gestionar(1);
        if (e.getSource() == btnActualizar) gestionar(2);
        if (e.getSource() == btnConsultar) consultar();
        if (e.getSource() == btnEliminar) eliminar();
        if (e.getSource() == btnLimpiar) limpiar();
    }

    private void gestionar(int tipo) {
        try {
            Estudiante est = new Estudiante();
            est.setDocumento(txtDoc.getText());
            est.setNombre(txtNombre.getText());
            est.setMateria(txtMateria.getText());
            est.setNota1(Double.parseDouble(txtN1.getText()));
            est.setNota2(Double.parseDouble(txtN2.getText()));
            est.setNota3(Double.parseDouble(txtN3.getText()));

            double prom = misProcesos.calcularPromedio(est);
            if (prom != -1) {
                est.setPromedio(prom);
                String r = (tipo == 1) ? miModelo.registrarEstudiante(est) : miModelo.actualizarEstudiante(est);
                
                lblResultado.setText("Promedio: " + String.format("%.2f", prom) + " - " + r);
                if (prom < 3.5) lblResultado.setForeground(Color.RED);
                else lblResultado.setForeground(new Color(0, 120, 0));
            } else {
                JOptionPane.showMessageDialog(this, "Las notas deben estar entre 0 y 5");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Error: Ingrese valores numéricos válidos en las notas.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error inesperado: " + ex.getMessage());
        }
    }

    private void consultar() {
        try {
            Estudiante est = miModelo.consultarEstudiante(txtDoc.getText());
            if (est != null) {
                txtNombre.setText(est.getNombre());
                txtMateria.setText(est.getMateria());
                txtN1.setText(String.valueOf(est.getNota1()));
                txtN2.setText(String.valueOf(est.getNota2()));
                txtN3.setText(String.valueOf(est.getNota3()));
                lblResultado.setText("Consulta exitosa.");
            } else {
                JOptionPane.showMessageDialog(this, "No existe el estudiante con ese documento.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error en la consulta.");
        }
    }

    private void eliminar() {
        try {
            String res = miModelo.eliminarEstudiante(txtDoc.getText());
            JOptionPane.showMessageDialog(this, res);
            limpiar();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al eliminar.");
        }
    }

    private void limpiar() {
        txtDoc.setText(""); txtNombre.setText(""); txtMateria.setText("");
        txtN1.setText(""); txtN2.setText(""); txtN3.setText("");
        lblResultado.setText("Resultado: ");
        lblResultado.setForeground(Color.BLACK);
    }
}