# Flujo de trabajo asistido - Adapter TendaK

## Objetivo
Integrar un proveedor existente que entrega tiempo de eco en microsegundos con un cliente que necesita distancia en centímetros, sin modificar el proveedor.

## Entradas
- Enunciado y criterios de aceptación del patrón Adapter.
- Contexto del proyecto personal TendaK 2WD y sensor ultrasónico.
- Requisitos de código, README, documentación, UML SVG e infografía PNG.

## Pasos
1. Se identificó la incompatibilidad entre microsegundos y centímetros.
2. Se definió `MedidorDistancia` como interfaz objetivo.
3. Se creó `SensorEcoExistente` como proveedor con su interfaz original.
4. Se implementó `AdaptadorUltrasonico`, que recibe al proveedor y convierte la unidad.
5. Se hizo que `Principal` dependa únicamente de la interfaz objetivo.
6. Se probó el caso con 1160 microsegundos, equivalentes a 20.0 cm con la fórmula demostrativa.
7. Se generaron README, diagramas SVG e infografía.
8. Se compiló y ejecutó el proyecto.

## Agentes o herramientas utilizadas
- Asistente de IA: apoyo en análisis, diseño, código y documentación inicial.
- JDK (`javac`, `java`): compilación y ejecución.
- Editor o IDE: revisión de clases y paquetes.
- Git y GitHub: control de versiones y publicación del equipo.

## Archivos generados
- `src/mx/com/cuh/tendak/objetivo/MedidorDistancia.java`
- `src/mx/com/cuh/tendak/proveedor/SensorEcoExistente.java`
- `src/mx/com/cuh/tendak/adaptador/AdaptadorUltrasonico.java`
- `src/mx/com/cuh/tendak/app/Principal.java`
- `README.md`
- `docs/uml/diagrama_clases.svg`
- `docs/uml/diagrama_secuencia.svg`
- `docs/infografia_patron.png`

## Validación humana
El equipo debe verificar que `Principal` depende solo de `MedidorDistancia`, que el adaptador implementa esa interfaz y delega al proveedor, que el proveedor permanece sin modificar, que 1160 µs se convierten en 20.0 cm, que ambos SVG abren correctamente y que el programa compila y ejecuta en el equipo de entrega.

La IA apoyó la elaboración inicial; la revisión, comprensión y aprobación final corresponden al equipo.
