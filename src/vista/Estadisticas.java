package vista;

import controlador.GestorCotizaciones;
import javax.swing.*;
import java.awt.*;

public class Estadisticas extends JFrame {
    public Estadisticas(GestorCotizaciones gestor) {
        setTitle("Estadísticas del Sistema");
        setSize(300, 250);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 1, 10, 10));

        add(new JLabel("Total Cotizaciones: " + gestor.getTotalCotizaciones(), SwingConstants.CENTER));
        add(new JLabel("Monto Proyectado Total: $" + gestor.getMontoTotalProyectado(), SwingConstants.CENTER));
        add(new JLabel("Seguros Cobertura Amplia: " + gestor.getCantidadCoberturaAmplia(), SwingConstants.CENTER));

        JButton btnVolver = new JButton("Volver al menú", new ImageIcon("img/volver.png"));
        btnVolver.addActionListener(e -> {
            this.dispose();
            new MenuPrincipal(gestor).setVisible(true);
        });
        add(btnVolver);
    }
}