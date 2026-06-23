# Software Patterns Design

Proyecto Java (Maven) que resuelve un set de problemas de diseño de software,
identificando el patrón GoF adecuado para cada uno e implementándolo con un
ejemplo funcional y ejecutable.

## Cómo ejecutar

Requiere JDK 17+.

```bash
# Compilar
javac -d out $(find src -name "*.java")

# Ejecutar
java -cp out com.patterns.Main
```

O con Maven:

```bash
mvn compile exec:java -Dexec.mainClass="com.patterns.Main"
```

## Patrones aplicados y justificación

| # | Problema | Patrón | Paquete | Justificación |
|---|----------|--------|---------|----------------|
| 0 | Pool de conexiones costoso, compartido por todos los módulos | **Singleton** | `com.patterns.singleton.ConnectionPool` | Se necesita una única instancia, creada una sola vez (lazy + thread-safe), accesible globalmente. |
| 1 | Promociones de tienda que cambian por temporada, sin tocar el checkout | **Strategy** | `com.patterns.strategy.promotion` | El cálculo del precio final es un algoritmo intercambiable; nuevas promos = nuevas clases que implementan `PromotionStrategy`, sin modificar `Checkout`. |
| 2 | Integrar servicio tributario del gobierno con firma/formato distinto, sin modificarlo | **Adapter** | `com.patterns.adapter.tax` | `GovTaxAdapter` traduce la interfaz propia (`TaxValidator`) hacia la interfaz incompatible del servicio externo (`GovernmentTaxService`). |
| 3 | Despliegue en AWS o Azure sin mezclar piezas de proveedores | **Abstract Factory** | `com.patterns.abstractfactory.cloud` | `CloudProviderFactory` crea una familia coherente de productos (`Storage`, `MessageQueue`, `Database`) por proveedor; nunca se mezclan AWS con Azure. |
| 4 | Editor que crea distintos documentos con el mismo flujo crear/configurar/abrir | **Factory Method** | `com.patterns.factorymethod.document` | `DocumentCreator.createNewDocument()` define el flujo fijo; el método abstracto `createDocument()` es el factory method que cada subclase (`LetterCreator`, `InvoiceCreator`, `ResumeCreator`) implementa. |
| 5 | Enemigos cuyo comportamiento cambia mientras la partida está en curso | **Strategy** | `com.patterns.strategy.enemy` | `Enemy` delega en `EnemyBehavior`; el comportamiento (algoritmo de decisión) se puede reemplazar en caliente con `setBehavior()`. |
| 6 | Registro central de métricas, único punto de verdad accesible globalmente | **Singleton** | `com.patterns.singleton.MetricsRegistry` | Misma necesidad que el pool de conexiones: instancia única y acceso global. |
| 7 | Reusar librería gráfica vieja (`drawLine`/`drawCircle`) en app que usa `render()` | **Adapter** | `com.patterns.adapter.graphics` | `GraphicsAdapter` implementa `Renderable` y traduce internamente a las llamadas de `LegacyGraphicsLibrary`, sin modificarla. |
| 8 | Elegir transportista (terrestre/marítimo/aéreo) según ruta, planificación idéntica | **Strategy** | `com.patterns.strategy.logistics` | `LogisticsPlanner` siempre planifica igual; solo cambia el `TransportStrategy` inyectado. |
| 9 | Controles de UI nativos por SO, sin mezclar estilos | **Abstract Factory** | `com.patterns.abstractfactory.gui` | `GUIFactory` (Windows/Mac/Linux) crea una familia coherente de widgets (`Button`, `Checkbox`, `Menu`) por plataforma. |

## Estructura del proyecto

```
src/main/java/com/patterns/
├── Main.java                      # Demo de los 10 escenarios
├── singleton/                     # Pool de conexiones, registro de métricas
├── strategy/
│   ├── promotion/                 # Promociones de tienda
│   ├── enemy/                     # Comportamiento de enemigos
│   └── logistics/                 # Transportistas
├── adapter/
│   ├── tax/                       # Validación tributaria del gobierno
│   └── graphics/                  # Librería gráfica legada
├── abstractfactory/
│   ├── cloud/                     # AWS vs Azure
│   └── gui/                       # Windows / macOS / Linux
└── factorymethod/
    └── document/                  # Editor de documentos
```

## Autor

Bryan — Universidad Católica de Cuenca (UCCA)
