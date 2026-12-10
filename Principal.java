package mx.com.cuh.tendak.app;
import mx.com.cuh.tendak.adaptador.AdaptadorUltrasonico;
import mx.com.cuh.tendak.objetivo.MedidorDistancia;
import mx.com.cuh.tendak.proveedor.SensorEcoExistente;
/** Cliente que conoce únicamente la interfaz objetivo para realizar la medición. */
public class Principal {
    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACIÓN ADAPTER - TENDAK 2WD ===");
        SensorEcoExistente proveedor = new SensorEcoExistente();
        MedidorDistancia medidor = new AdaptadorUltrasonico(proveedor);
        System.out.println("[Cliente] Solicitando distancia mediante MedidorDistancia...");
        double distancia = medidor.medirEnCentimetros();
        System.out.println("[Cliente] Distancia recibida: " + distancia + " cm.");
        System.out.println("=== FIN DE LA DEMOSTRACIÓN ===");
    }
}
