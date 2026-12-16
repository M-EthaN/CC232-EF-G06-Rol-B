# Contribuciones

| Fecha | Tarea realizada | Archivos afectados | Prueba / Verificación | SHA (personal / integrado) |
| --- | --- | --- | --- | --- |
| 2026-12-03 | Inicialización del repositorio con plantilla base JDK 17 | `.gitignore`, `pom.xml`, `src/main/java/com/example/regiongraph/Main.java` | `javac --release 17` | `f3fee7417c780909dabf6143978e6c081a3db3ff` |
| 2026-12-03 | Definición de DTOs base `Region` y `QueryResult` | `src/main/java/com/example/regiongraph/model/Region.java`, `src/main/java/com/example/regiongraph/model/QueryResult.java` | `javac --release 17` | `62bb0ecafeac06baadaf0e009a94c59f0fef46d3` |
| 2026-12-09 | Validador de regiones semiabiertas y adyacencia por borde | `src/main/java/com/example/regiongraph/RegionValidator.java` | `javac --release 17` | `0ba6f149cd988c1d7b93c30acbc86ccee93e80b1` |
| 2026-12-11 | Lista enlazada simple `SinglyList` en `RegionStrip` | `src/main/java/com/example/regiongraph/RegionStrip.java` | `javac --release 17` | `d00245694b332911fa243df1ff136d88cc3f6a87` |
| 2026-12-11 | Lista doble `DoublyList` con nodo dummy y reciprocidad | `src/main/java/com/example/regiongraph/RegionStrip.java` | `javac --release 17` | `d187df6730c2a2ade4581b7f66e628c0e18b8594` |
| 2026-12-11 | Estructura base BST en `RegionOrder` | `src/main/java/com/example/regiongraph/RegionOrder.java` | `javac --release 17` | `0543690dccf49d612dd30d87c5df9657f7212ea6` |
| 2026-12-12 | Baja `dropWindow` de 0/1/2 hijos en BST | `src/main/java/com/example/regiongraph/RegionOrder.java` | `javac --release 17` | `9656654b8875c8841b2e3d773962a7622c243e9f` |
| 2026-12-12 | Tabla hash `RegionKeys` con encadenamiento y colisiones | `src/main/java/com/example/regiongraph/RegionKeys.java` | `javac --release 17` | `414d1d3988087925d4285434e0372b8e16171a3c` |
| 2026-12-12 | Grafo base `TileGraph` con lista y matriz de adyacencia | `src/main/java/com/example/regiongraph/TileGraph.java` | `javac --release 17` | `74d9703286adc8bd3611e621f77bd4a321d369d1` |
| 2026-12-13 | Recorrido BFS por niveles marcando al encolar | `src/main/java/com/example/regiongraph/TileGraph.java` | `javac --release 17` | `d802df7d8e4a18ce63f04a54d6613b7ff3150b62` |
| 2026-12-13 | DFS recursivo e iterativo para componentes | `src/main/java/com/example/regiongraph/TileGraph.java` | `javac --release 17` | `b71f96949bb9ffe25abfde4a0ca1b29336a329c2` |
| 2026-12-14 | Pruebas unitarias falsables y script `test.sh` | `src/test/java/com/example/regiongraph/Tests.java`, `test.sh` | `bash test.sh` (`ROL_B_TESTS_OK`) | `e254f99865f689b235cb25749382fc6e29104f63` |
| 2026-12-14 | `README.md` del repositorio personal | `README.md` | Revisión de entregables | `3aad8156116b7c1f4efdc4304d27062be61efb38` |
| 2026-12-14 | Script `run.sh` compatible con JDK 17 | `run.sh` | `javac --release 17` | `5adc2f090d79f6f7e301d93298b58cf656b80b54` |
| 2026-12-14 | Ficha de evidencia `docs/evidencia/ROL.md` | `docs/evidencia/ROL.md` | Revisión de SHA largos | `d808086c2b86e3efc9df8ef91bfa73891969a7c8` |
| 2026-12-15 | Ficha de investigación CS166 `docs/research/ROL.md` | `docs/research/ROL.md` | Revisión de contenido | `0c3f2f8f3149fbc6b64e0de76d4b6a261cd61329` |
