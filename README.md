# Adapter - Sensor ultrasónico TendaK 2WD

## Problema y caso de uso
El cliente del carrito TendaK necesita una distancia en centímetros, pero un componente existente entrega el tiempo de ida y vuelta del eco en microsegundos. `SensorEcoExistente` simula ese proveedor heredado y no se modifica. `AdaptadorUltrasonico` adapta su interfaz al contrato `MedidorDistancia`.

Esta es una simulación Java; no controla físicamente Arduino ni realiza mediciones reales.

## Patrón aplicado y responsabilidades
- **Cliente (`Principal`):** utiliza solamente `MedidorDistancia`.
- **Objetivo (`MedidorDistancia`):** define `medirEnCentimetros()`.
- **Adaptador (`AdaptadorUltrasonico`):** implementa el objetivo, recibe el proveedor, traduce la unidad y delega la llamada.
- **Proveedor (`SensorEcoExistente`):** componente existente que devuelve microsegundos; no conoce al cliente ni se modifica.

Conversión usada: `distancia_cm = tiempo_microsegundos / 58.0`. El proveedor simula `1160 µs`, que se traduce a `20.0 cm`.

## Limitación principal
La capa adicional introduce código y mantenimiento. Si cambia la interfaz del proveedor o se acumulan muchas conversiones, el adaptador deberá actualizarse y puede volverse complejo.

## Estructura
```text
src/mx/com/cuh/tendak/
├── app/Principal.java
├── objetivo/MedidorDistancia.java
├── adaptador/AdaptadorUltrasonico.java
└── proveedor/SensorEcoExistente.java
docs/
├── flujo_agentico.md
├── infografia_patron.png
└── uml/
    ├── diagrama_clases.svg
    └── diagrama_secuencia.svg
README.md
```

## Requisitos
JDK 17 o posterior. Sin bibliotecas externas.

## Compilar y ejecutar
```bash
mkdir out
javac -encoding UTF-8 -d out src/mx/com/cuh/tendak/objetivo/*.java src/mx/com/cuh/tendak/proveedor/*.java src/mx/com/cuh/tendak/adaptador/*.java src/mx/com/cuh/tendak/app/*.java
java -cp out mx.com.cuh.tendak.app.Principal
```

## Salida esperada
```text
=== DEMOSTRACIÓN ADAPTER - TENDAK 2WD ===
[Cliente] Solicitando distancia mediante MedidorDistancia...
[Proveedor existente] Tiempo de eco entregado: 1160 microsegundos.
[Adaptador] Conversión: 1160 microsegundos -> 20.0 cm.
[Cliente] Distancia recibida: 20.0 cm.
=== FIN DE LA DEMOSTRACIÓN ===
```
