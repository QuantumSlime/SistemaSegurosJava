package vista;

import controlador.GestorCotizaciones;
import javax.swing.*;
import java.awt.*;

public class Programadores extends JFrame {
    public Programadores(GestorCotizaciones gestor) {
        setTitle("Programadores");
        setSize(300, 350);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panelDatos = new JPanel(new GridLayout(4, 1));
        panelDatos.add(new JLabel(new ImageIcon("img/avatar.png")));
        panelDatos.add(new JLabel("Nombre : Mauricio Jimenez David", SwingConstants.CENTER));
        panelDatos.add(new JLabel("Código : 2651031", SwingConstants.CENTER));
        panelDatos.add(new JLabel("Correo: mauricio.david@correounivalle.edu.co", SwingConstants.CENTER));

        add(panelDatos, BorderLayout.CENTER);

        JButton btnVolver = new JButton("Volver al menú", new ImageIcon("img/volver.png"));
        btnVolver.addActionListener(e -> {
            this.dispose();
            new MenuPrincipal(gestor).setVisible(true);
        });
        add(btnVolver, BorderLayout.SOUTH);
    }
}