package gui;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import entidades.Estudiante;
import java.util.ArrayList;

public class VentanaLista extends JFrame {
    public VentanaLista(ArrayList<Estudiante> lista) {
        setTitle("Lista General de Estudiantes");
        setSize(600, 300);
        setLocationRelativeTo(null);

        String[] col = {"Documento", "Nombre", "Materia", "Promedio"};
        DefaultTableModel mod = new DefaultTableModel(col, 0);
        JTable tab = new JTable(mod);

        for (Estudiante e : lista) {
            Object[] f = {e.getDocumento(), e.getNombre(), e.getMateria(), String.format("%.2f", e.getPromedio())};
            mod.addRow(f);
        }
        add(new JScrollPane(tab));
    }
}