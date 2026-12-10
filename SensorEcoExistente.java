package mx.com.cuh.tendak.proveedor;
/** Proveedor existente: su interfaz original devuelve microsegundos. */
public class SensorEcoExistente {
    public long obtenerTiempoEcoMicrosegundos() {
        long tiempoEco = 1160L;
        System.out.println("[Proveedor existente] Tiempo de eco entregado: " + tiempoEco + " microsegundos.");
        return tiempoEco;
    }
}
