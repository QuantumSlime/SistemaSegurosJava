import controlador.GestorCotizaciones;
import vista.MenuPrincipal;
import com.formdev.flatlaf.FlatDarkLaf; 
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Principal {
    public static void main(String[] args) {
        
        try {
            FlatDarkLaf.setup();
            UIManager.put("TitlePane.unifiedBackground", true);    
        } catch (Exception ex) {
            System.err.println("Error crítico: No se pudo cargar FlatDarkLaf.");
        }

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                GestorCotizaciones gestor = new GestorCotizaciones();
                MenuPrincipal menu = new MenuPrincipal(gestor);
                menu.setVisible(true);
            }
        });
    }
}

//Version 2.0
