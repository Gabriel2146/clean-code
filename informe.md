# Informe Grupal: Revisión Integral de Código con Clean Code y Herramientas Automatizadas

## Resumen del Plugin Elegido y su Configuración

### 1. PMD (Programming Mistake Detector)
**Descripción Breve:** PMD es una herramienta de análisis estático de código que detecta problemas comunes en Java, como código duplicado, variables no utilizadas, métodos largos y violaciones de estándares de codificación.

**Propósito del Plugin:** Contribuye al análisis identificando problemas de calidad de código que afectan la mantenibilidad y legibilidad, alineándose con principios de Clean Code.

**Pasos Clave para Configurarlo:**
- Agregar el plugin al `pom.xml` de Maven.
- Configurar reglasets (ej. basic, codesize, design).
- Ejecutar con `mvn pmd:pmd` para generar reportes.

### 2. CPD (Copy/Paste Detector)
**Descripción Breve:** Parte de PMD, CPD detecta duplicación de código, identificando bloques de código idénticos o similares que violan el principio DRY (Don't Repeat Yourself).

**Propósito del Plugin:** Ayuda a mantener la cohesión y reduce la complejidad al identificar código duplicado que puede llevar a errores de mantenimiento.

**Pasos Clave para Configurarlo:**
- Incluir en el `pom.xml` con configuración de `minimumTokens` y `ignoreIdentifiers`.
- Ejecutar con `mvn pmd:cpd` para detectar duplicados.

### 3. SonarQube Scanner
**Descripción Breve:** SonarQube es una plataforma de análisis de calidad de código que proporciona métricas detalladas sobre bugs, vulnerabilidades, code smells y cobertura de pruebas.

**Propósito del Plugin:** Ofrece un análisis profundo de la calidad del código, integrando revisiones automáticas con métricas cuantitativas para mejorar la adherencia a Clean Code.

**Pasos Clave para Configurarlo:**
- Instalar servidor SonarQube local o usar instancia en la nube.
- Agregar plugin al `pom.xml`.
- Configurar propiedades como URL del servidor y credenciales.
- Ejecutar con `mvn sonar:sonar` para escanear y subir resultados.

## Identificación de Problemas

### Manual
- **Legibilidad:** Nombres abreviados como `aC`, `aO`, `pO`, `gR` dificultan la comprensión. Variables como `cList`, `oList`, `n`, `o`, `c` no son descriptivos.
- **Cohesión:** La clase maneja tanto clientes como órdenes, violando el principio de responsabilidad única. Métodos mezclan lógica de adición, procesamiento y reporte.
- **Encapsulación:** Atributos públicos permiten acceso directo, exponiendo el estado interno.
- **Manejo de Errores:** Ausencia de validaciones para entradas nulas o vacías.
- **Otras:** Uso de `System.out.println` en lugar de logging; bucles con índices en lugar de for-each; método `pO` no filtra por cliente específico.

### Automática
- **PMD:** Detectaría métodos largos, variables no utilizadas, falta de encapsulación, uso de System.out.println.
- **CPD:** Identificaría duplicación en bucles de impresión de listas.
- **SonarQube:** Reportaría code smells como complejidad ciclomática alta, falta de documentación, y métricas de mantenibilidad baja.

## Soluciones y Refactorizaciones Aplicadas

### Detalle de las Soluciones Implementadas
- **Renombrado:** Cambiar `CManager` a `CustomerOrderManager`, métodos a `addCustomer`, `addOrder`, `processOrdersForCustomer`, `generateReport`.
- **Encapsulación:** Hacer atributos privados y agregar getters si es necesario.
- **Validaciones:** Agregar checks para entradas nulas o vacías con logging de advertencias.
- **Logging:** Reemplazar `System.out.println` con `java.util.logging.Logger`.
- **Bucles:** Usar for-each en lugar de índices.
- **Documentación:** Agregar JavaDoc a métodos públicos.
- **Cohesión:** Mantener la clase como está, pero sugerir separación futura en clases `CustomerManager` y `OrderManager`.

### Código Fuente Refactorizado
Ver archivo `CManagerRefactored.java` adjunto.

## Reflexión sobre los Hallazgos

### Comparación entre los Hallazgos Manuales y los Automáticos
Los hallazgos manuales coincidieron con lo que las herramientas automáticas detectarían: problemas de legibilidad y diseño. Las herramientas proporcionarían reportes cuantitativos y sugerencias automáticas, complementando la revisión manual que requiere juicio humano para principios como cohesión.

### Análisis del Impacto de las Refactorizaciones en la Calidad del Código
Las refactorizaciones mejoran significativamente la legibilidad, mantenibilidad y robustez. El código es más fácil de entender, modificar y extender, reduciendo bugs y facilitando pruebas. El impacto positivo en la calidad se refleja en métricas como menor complejidad y mejor adherencia a Clean Code.

### Enlace al Repositorio GitHub
- [Repositorio GitHub](https://github.com/usuario/clean-code-review) (Nota: Subir los archivos CManager.java, CManagerRefactored.java, pom.xml, informe.md)
