package vista;

import controlador.GestorCotizaciones;
import modelo.CotizacionSeguro;
import utilidades.Dialogo;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class IngresoDatos extends JFrame implements ActionListener {
    private GestorCotizaciones gestor;
    private JTextField txtId, txtNombre;
    private JComboBox<String> cbTipoVehiculo;
    private JRadioButton rbBasica, rbAmplia;
    private ButtonGroup bgCobertura;
    private JToggleButton tbUsoComercial;
    private JCheckBox chkAsistencia, chkAutoSustituto;
    private JDateChooser dateChooser;
    private JTextArea taObservaciones;
    private JButton btnGuardar, btnLimpiar, btnVolver;

    public IngresoDatos(GestorCotizaciones gestor) {
        this.gestor = gestor;
        setTitle("Ingreso de Datos del Sistema");
        setSize(450, 600);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null); 

        int x = 20, y = 20, w = 150, h = 25;

        add(new JLabel("ID Cotización:")).setBounds(x, y, w, h);
        txtId = new JTextField();
        txtId.setBounds(x + 160, y, 200, h);
        add(txtId);

        y += 35;
        add(new JLabel("Nombre Cliente:")).setBounds(x, y, w, h);
        txtNombre = new JTextField();
        txtNombre.setBounds(x + 160, y, 200, h);
        add(txtNombre);

        y += 35;
        add(new JLabel("Tipo Vehículo:")).setBounds(x, y, w, h);
        cbTipoVehiculo = new JComboBox<>(new String[]{"Sedán", "Camioneta", "Deportivo"});
        cbTipoVehiculo.setBounds(x + 160, y, 200, h);
        add(cbTipoVehiculo);

        y += 35;
        add(new JLabel("Cobertura:")).setBounds(x, y, w, h);
        rbBasica = new JRadioButton("Básica", true);
        rbBasica.setBounds(x + 160, y, 80, h);
        rbAmplia = new JRadioButton("Amplia");
        rbAmplia.setBounds(x + 250, y, 100, h);
        bgCobertura = new ButtonGroup();
        bgCobertura.add(rbBasica); bgCobertura.add(rbAmplia);
        add(rbBasica); add(rbAmplia);

        y += 35;
        add(new JLabel("Uso:")).setBounds(x, y, w, h);
        tbUsoComercial = new JToggleButton("Particular");
        tbUsoComercial.setBounds(x + 160, y, 200, h);
        tbUsoComercial.addItemListener(e -> {
            if(tbUsoComercial.isSelected()) tbUsoComercial.setText("Comercial");
            else tbUsoComercial.setText("Particular");
        });
        add(tbUsoComercial);

        y += 35;
        chkAsistencia = new JCheckBox("Asistencia en Viaje");
        chkAsistencia.setBounds(x, y, 150, h);
        chkAutoSustituto = new JCheckBox("Auto Sustituto");
        chkAutoSustituto.setBounds(x + 160, y, 150, h);
        add(chkAsistencia); add(chkAutoSustituto);

        y += 35;
        add(new JLabel("Fecha Inicio:")).setBounds(x, y, w, h);
        dateChooser = new JDateChooser();
        dateChooser.setBounds(x + 160, y, 200, h);
        add(dateChooser);

        y += 35;
        add(new JLabel("Observaciones:")).setBounds(x, y, w, h);
        taObservaciones = new JTextArea();
        JScrollPane scroll = new JScrollPane(taObservaciones);
        scroll.setBounds(x, y + 25, 360, 60);
        add(scroll);

        y += 100;
        btnGuardar = new JButton("Guardar", new ImageIcon("img/guardar.png"));
        btnGuardar.setBounds(x, y, 110, 40);
        btnLimpiar = new JButton("Limpiar", new ImageIcon("img/limpiar.png"));
        btnLimpiar.setBounds(x + 120, y, 110, 40);
        btnVolver = new JButton("Volver", new ImageIcon("img/volver.png"));
        btnVolver.setBounds(x + 240, y, 110, 40);

        btnGuardar.addActionListener(this);
        btnLimpiar.addActionListener(this);
        btnVolver.addActionListener(this);
        
        add(btnGuardar); add(btnLimpiar); add(btnVolver);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnGuardar) {
            guardarDatos();
        } else if (e.getSource() == btnLimpiar) {
            limpiarFormulario();
        } else if (e.getSource() == btnVolver) {
            this.dispose();
            new MenuPrincipal(gestor).setVisible(true);
        }
    }

private void guardarDatos() {
        try {
            if (txtId.getText().trim().isEmpty() || dateChooser.getDate() == null) {
                Dialogo.mostrarError(this, "Debe llenar ID y Fecha");
                return;
            }

            String id = txtId.getText().trim(); 

            if (gestor.existeId(id)) {
                Dialogo.mostrarError(this, "El ID '" + id + "' ya está registrado.\nPor favor ingrese un ID diferente.");
                return; 
            }

            String nombre = txtNombre.getText();
            String tipo = cbTipoVehiculo.getSelectedItem().toString();
            String cobertura = rbAmplia.isSelected() ? "Amplia" : "Básica";
            boolean comercial = tbUsoComercial.isSelected();
            
            CotizacionSeguro nueva = new CotizacionSeguro(id, nombre, tipo, cobertura, 
                    comercial, chkAsistencia.isSelected(), chkAutoSustituto.isSelected(), 
                    dateChooser.getDate(), taObservaciones.getText());

            gestor.agregar(nueva);
            Dialogo.mostrarInformacion(this, "Cotización guardada.\nValor a pagar: $" + nueva.getTotalPagar());

            // Preguntamos si desea ingresar otro
            int res = Dialogo.confirmar(this, "¿Desea ingresar otro registro?");
            if (res == JOptionPane.YES_OPTION) {
                limpiarFormulario();
            } else {
                btnVolver.doClick(); 
            }
        } catch (Exception ex) {
            Dialogo.mostrarError(this, "Error al guardar:\n" + ex.getMessage());
        }
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtNombre.setText("");
        cbTipoVehiculo.setSelectedIndex(0);
        rbBasica.setSelected(true);
        tbUsoComercial.setSelected(false);
        tbUsoComercial.setText("Particular");
        chkAsistencia.setSelected(false);
        chkAutoSustituto.setSelected(false);
        dateChooser.setDate(null);
        taObservaciones.setText("");
    }
}