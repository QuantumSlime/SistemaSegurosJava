package vista;

import controlador.GestorCotizaciones;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuPrincipal extends JFrame implements ActionListener {
    private GestorCotizaciones gestor;
    private JButton btnIngreso, btnListado, btnEstadisticas, btnProgramadores;

    public MenuPrincipal(GestorCotizaciones gestor) {
        this.gestor = gestor;
        setTitle("Sistema de Cotización Seguro Vehículo - Menú");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(2, 2, 10, 10)); 

        btnIngreso = new JButton("Ingreso de Datos", new ImageIcon("img/btn_ingreso.png"));
        btnListado = new JButton("Listado General", new ImageIcon("img/btn_listado.png"));
        btnEstadisticas = new JButton("Estadísticas", new ImageIcon("img/btn_estadisticas.png"));
        btnProgramadores = new JButton("Programadores", new ImageIcon("img/btn_programadores.png"));

        btnIngreso.addActionListener(this);
        btnListado.addActionListener(this);
        btnEstadisticas.addActionListener(this);
        btnProgramadores.addActionListener(this);

        add(btnIngreso); add(btnListado); add(btnEstadisticas); add(btnProgramadores);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        this.dispose(); 
        if (e.getSource() == btnIngreso) {
            new IngresoDatos(gestor).setVisible(true);
        } else if (e.getSource() == btnListado) {
            new ListadoGeneral(gestor).setVisible(true);
        } else if (e.getSource() == btnEstadisticas) {
            new Estadisticas(gestor).setVisible(true);
        } else if (e.getSource() == btnProgramadores) {
            new Programadores(gestor).setVisible(true);
        }
    }
}