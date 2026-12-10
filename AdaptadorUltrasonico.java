package mx.com.cuh.tendak.adaptador;
import mx.com.cuh.tendak.objetivo.MedidorDistancia;
import mx.com.cuh.tendak.proveedor.SensorEcoExistente;
/** Adapta el tiempo de eco del proveedor a centímetros. */
public class AdaptadorUltrasonico implements MedidorDistancia {
    private final SensorEcoExistente sensorExistente;
    public AdaptadorUltrasonico(SensorEcoExistente sensorExistente) {
        if (sensorExistente == null) throw new IllegalArgumentException("El sensor existente no puede ser nulo.");
        this.sensorExistente = sensorExistente;
    }
    @Override
    public double medirEnCentimetros() {
        long tiempo = sensorExistente.obtenerTiempoEcoMicrosegundos();
        double distancia = tiempo / 58.0;
        System.out.println("[Adaptador] Conversión: " + tiempo + " microsegundos -> " + distancia + " cm.");
        return distancia;
    }
}
