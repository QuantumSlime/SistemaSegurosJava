package vista;

import controlador.GestorCotizaciones;
import modelo.CotizacionSeguro;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ListadoGeneral extends JFrame {
    public ListadoGeneral(GestorCotizaciones gestor) {
        setTitle("Listado General");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Modelo de la tabla
        String[] columnas = {"ID", "Cliente", "Vehículo", "Cobertura", "Total"};
        DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0);

        for (CotizacionSeguro c : gestor.getLista()) {
            Object[] fila = {c.getIdCotizacion(), c.getNombreCliente(), c.getTipoVehiculo(), c.getTipoCobertura(), c.getTotalPagar()};
            modeloTabla.addRow(fila);
        }

        JTable tabla = new JTable(modeloTabla);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JButton btnVolver = new JButton("Volver al menú", new ImageIcon("img/volver.png"));
        btnVolver.addActionListener(e -> {
            this.dispose();
            new MenuPrincipal(gestor).setVisible(true);
        });
        add(btnVolver, BorderLayout.SOUTH);
    }
}