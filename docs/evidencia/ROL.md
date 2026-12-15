# Ficha de Evidencia

**Integrante:** Emanuelle Ethan Vitor Quispe  
**Repositorio:** `CC232-EF-G06-Rol-B`  
**Semanas coordinadas:** S02, S05, S08, S11, S12

## Resumen de módulos y verificación

| Semana | Estructura / Operación | Archivo | Prueba en `src/test/java/com/example/regiongraph/Tests.java` | SHA |
| --- | --- | --- | --- | --- |
| S02 | `RegionStrip.removeMark` (lista simple y lista doble con nodo dummy y reciprocidad) | `src/main/java/com/example/regiongraph/RegionStrip.java` | `testRegionStrip` | `d187df6730c2a2ade4581b7f66e628c0e18b8594` |
| S05 | `RegionOrder.dropWindow` (bajas BST de $0$, $1$ y $2$ hijos, raíz, sucesor y ausente) | `src/main/java/com/example/regiongraph/RegionOrder.java` | `testRegionOrderDrop` | `9656654b8875c8841b2e3d773962a7622c243e9f` |
| S08 | `RegionKeys.registerWindow` (tabla hash con encadenamiento y conteo de colisiones) | `src/main/java/com/example/regiongraph/RegionKeys.java` | `testRegionKeys` | `414d1d3988087925d4285434e0372b8e16171a3c` |
| S11 | `TileGraph.levelsFromTile` (lista y matriz de adyacencia, BFS marcando al encolar) | `src/main/java/com/example/regiongraph/TileGraph.java` | `testTileGraph` | `d802df7d8e4a18ce63f04a54d6613b7ff3150b62` |
| S12 | `TileGraph.labelLowQuality` (DFS recursivo e iterativo con estados WHITE/GRAY/BLACK) | `src/main/java/com/example/regiongraph/TileGraph.java` | `testTileGraph` | `b71f96949bb9ffe25abfde4a0ca1b29336a329c2` |

## Validación de regiones

- `RegionValidator`: intervalos semiabiertos $[x_0, x_1) \times [y_0, y_1)$, rechazo de intervalos vacíos o fuera de rango y adyacencia solo por borde compartido (`0ba6f149cd988c1d7b93c30acbc86ccee93e80b1`).

## Ejecución

```bash
bash test.sh
# Salida esperada: ROL_B_TESTS_OK
```
