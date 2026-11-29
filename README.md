# 253432_253580_U3_CP

Caso práctico #7 de la Unidad 3 de Estructura de Datos: una oficina
gubernamental registra trámites de licencias de conducir, permisos para
negocios y pagos de predial. El programa guarda cada trámite en un árbol
binario de búsqueda ordenado por folio.

**Integrantes**

- Carlos de Jesús Martínez — 253432
- Carlos Adrián Alarcón Valencia — 253580

**Materia:** Estructura de Datos, grupo 4C
**Docente:** Diana Beatriz Vázquez Cruz
**Periodo:** septiembre - diciembre 2026

## Qué hace el programa

El menú permite:

1. Registrar un trámite (folio, nombre, tipo y estatus).
2. Consultar el estado de un trámite por folio.
3. Listar sólo las licencias de conducir.
4. Listar todos los trámites ordenados por folio.
5. Ver los recorridos preorden, inorden y postorden.
6. Ver cuántos trámites hay, la altura del árbol y cuántos están atendidos.
7. Cargar ocho trámites de ejemplo para probar sin capturar datos.

El folio es la clave. Si se intenta registrar un folio que ya existe, el
programa lo rechaza para no duplicar trámites.

## Cómo ejecutarlo

Se necesita JDK 17 o superior. El proyecto se compila sin Maven ni
dependencias externas.

En Windows:

```bat
ejecutar.bat
```

En Linux o macOS:

```bash
chmod +x ejecutar.sh
./ejecutar.sh
```

También se puede compilar a mano:

```bash
javac -encoding UTF-8 -d out src/tramites/*.java
java -cp out tramites.Main
```

## Pruebas

Las pruebas no usan JUnit; son comprobaciones con `assert` manual para que
el proyecto se pueda revisar sin instalar nada.

```bat
probar.bat
```

o

```bash
javac -encoding UTF-8 -d out src/tramites/*.java
javac -encoding UTF-8 -cp out -d out-test test/tramites/*.java
java -cp "out:out-test" tramites.PruebasArbolTramites
```

Al final debe imprimir `OK: 49 pruebas pasaron.`

## Organización del código

```
src/tramites/
  Main.java            arranca el programa
  MenuConsola.java     menú y lectura de datos
  ArbolTramites.java   inserción, búsqueda, recorridos y filtro
  NodoArbol.java       nodo con trámite, hijo izquierdo e hijo derecho
  Tramite.java         datos de un trámite
  TipoTramite.java     licencia, permiso o predial
  EstatusTramite.java  pendiente o atendido
```

La idea de separar `MenuConsola` del árbol es que la estructura se pueda
probar sin teclado y que un cambio en la presentación no obligue a tocar
la lógica.

## Cómo se relaciona con el árbol binario

| Acción del caso | Operación en el árbol |
| --- | --- |
| Insertar trámites organizados por folio | `insertar()` compara folios y baja por la izquierda o por la derecha |
| Consultar el estado de un trámite | `buscar()` compara folios y descarta una rama en cada paso |
| Ver sólo licencias de conducir | `listarPorTipo()` recorre en inorden y filtra por tipo |

El recorrido inorden (izquierda, raíz, derecha) devuelve los folios de menor
a mayor, así que el listado general ya sale ordenado sin volver a ordenar.

## Complejidad

| Operación | Caso promedio | Peor caso |
| --- | --- | --- |
| Insertar | O(log n) | O(n) |
| Buscar | O(log n) | O(n) |
| Recorrer todo | O(n) | O(n) |

El peor caso aparece cuando los folios se insertan ya ordenados y el árbol
se parece a una lista. En este caso los folios llegan en desorden, así que
el árbol queda balanceado de forma natural.

## Documentos

- `253432_253580_U3_CP.pdf`: informe técnico en la plantilla oficial de la
  materia (datos generales, enunciado, análisis y diseño, diagramas,
  codificación, ejecución y enlace al repositorio).
- `Guion_Exposicion_253432_253580.pdf`: guion de exposición y reparto.
- Los archivos `.docx` son las versiones editables en Word.
