# Regiones y grafo de adyacencia

Este es el repositorio personal de Emanuelle Ethan Vitor Quispe (rol B) para el tema asignado al grupo 6: Exposure Fusion and Regional Queries.

El repositorio integrador del equipo con los estándares, datos y resultados completos se encuentra en [CC232-EF-G06](https://github.com/crydafan/CC232-EF-G06).

## Alcance

Este módulo implementa la validación de regiones rectangulares semiabiertas $[x_0, x_1) \times [y_0, y_1)$ y la detección de adyacencia únicamente por borde compartido (nunca solo por esquina). Sobre esa base incluye:

- `RegionValidator`: validación de formato, intervalos vacíos y límites dentro de la imagen, más el chequeo de adyacencia por borde.
- `RegionStrip`: listas enlazada simple (`SinglyList`) y doble (`DoublyList`) con nodo centinela y verificación de reciprocidad.
- `RegionOrder`: árbol binario de búsqueda con bajas `dropWindow` de 0, 1 y 2 hijos.
- `RegionKeys`: tabla hash con encadenamiento y conteo de colisiones.
- `TileGraph`: grafo no dirigido en lista y matriz de adyacencia, recorrido BFS por niveles (`levelsFromTile`) y DFS recursivo e iterativo para etiquetar componentes de baja calidad (`labelLowQuality`).

## Estructura del repositorio

- `src/main/java/`: código fuente del módulo (`com.example.regiongraph`)
- `src/test/java/`: pruebas unitarias y de verificación propias
- `docs/evidencia/ROL.md`: ficha de evidencia de las 13 semanas
- `docs/research/ROL.md`: ficha de investigación CS166
- `CONTRIBUTIONS.md`: registro de tareas, archivos, pruebas y SHA
- `DECLARACIONES.md`: declaración de originalidad, fuentes y uso de IA

## Compilación y ejecución

```bash
bash test.sh
```
