package principal;
import gui.VentanaMenu;

public class Principal {
    public static void main(String[] args) {
        try {
            VentanaMenu v = new VentanaMenu();
            v.setVisible(true);
        } catch (Exception e) {
            System.out.println("Error al iniciar la aplicación: " + e.getMessage());
        }
    }
}