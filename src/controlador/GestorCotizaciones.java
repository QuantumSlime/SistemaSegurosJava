package controlador;

import java.util.ArrayList;
import modelo.CotizacionSeguro;

public class GestorCotizaciones {
    private ArrayList<CotizacionSeguro> lista;

    public GestorCotizaciones() {
        lista = new ArrayList<>();
    }

    public void agregar(CotizacionSeguro cot) {
        lista.add(cot);
    }
    
    public boolean existeId(String idBuscado) {
        for (CotizacionSeguro c : lista) {
            if (c.getIdCotizacion().equalsIgnoreCase(idBuscado)) {
                return true; 
            }
        }
        return false; 
    }

    public ArrayList<CotizacionSeguro> getLista() {
        return lista;
    }

    public int getTotalCotizaciones() {
        return lista.size();
    }

    public double getMontoTotalProyectado() {
        double total = 0;
        for (CotizacionSeguro c : lista) {
            total += c.getTotalPagar();
        }
        return total;
    }

    public int getCantidadCoberturaAmplia() {
        int contador = 0;
        for (CotizacionSeguro c : lista) {
            if (c.getTipoCobertura().equals("Amplia")) {
                contador++;
            }
        }
        return contador;
    }
}