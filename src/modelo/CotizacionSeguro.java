package modelo;

import java.util.Date;

public class CotizacionSeguro {
    private String idCotizacion; // PK (Primary Key)
    private String nombreCliente;
    private String tipoVehiculo;
    private String tipoCobertura;
    private boolean esUsoComercial;
    private boolean incluyeAsistencia;
    private boolean incluyeAutoSustituto;
    private Date fechaInicio;
    private String observaciones;
    private double totalPagar; // Valor calculado

    public CotizacionSeguro(String idCotizacion, String nombreCliente, String tipoVehiculo, 
                            String tipoCobertura, boolean esUsoComercial, boolean incluyeAsistencia, 
                            boolean incluyeAutoSustituto, Date fechaInicio, String observaciones) {
        this.idCotizacion = idCotizacion;
        this.nombreCliente = nombreCliente;
        this.tipoVehiculo = tipoVehiculo;
        this.tipoCobertura = tipoCobertura;
        this.esUsoComercial = esUsoComercial;
        this.incluyeAsistencia = incluyeAsistencia;
        this.incluyeAutoSustituto = incluyeAutoSustituto;
        this.fechaInicio = fechaInicio;
        this.observaciones = observaciones;
        this.totalPagar = calcularTotal(); // Se calcula al instanciar
    }

    // Lógica del valor calculado
    private double calcularTotal() {
        double base = 500000; // Tarifa base
        if (tipoVehiculo.equals("Camioneta")) base += 200000;
        if (tipoCobertura.equals("Amplia")) base += 300000;
        if (esUsoComercial) base *= 1.5; // Recargo del 50%
        if (incluyeAsistencia) base += 50000;
        if (incluyeAutoSustituto) base += 80000;
        return base;
    }

    // Getters necesarios para la tabla y estadísticas
    public String getIdCotizacion() { return idCotizacion; }
    public String getNombreCliente() { return nombreCliente; }
    public String getTipoVehiculo() { return tipoVehiculo; }
    public String getTipoCobertura() { return tipoCobertura; }
    public Date getFechaInicio() { return fechaInicio; }
    public double getTotalPagar() { return totalPagar; }
}