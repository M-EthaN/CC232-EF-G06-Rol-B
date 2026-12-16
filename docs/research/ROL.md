# Ficha de Investigación CS166

## Tema revisado

Area Minimum Queries (AMQ) aplicado sobre regiones rectangulares válidas $[x_0, x_1) \times [y_0, y_1)$ generadas y conectadas por adyacencia de borde.

## Relación con el módulo de regiones

- El índice por bloques asume que las consultas están acotadas a $0 \le x_0 < x_1 \le W$ y $0 \le y_0 < y_1 \le H$, precondición garantizada por `RegionValidator`.
- La distinción entre contacto de borde y contacto de esquina evita aristas espurias en `TileGraph` al propagar componentes de baja calidad.

## Complejidad y limitación

- Construcción de `TileGraph` por pares de regiones: $O(R^2)$ en el caso general sobre $R$ regiones.
- BFS (`levelsFromTile`) y DFS (`labelLowQuality`) sobre lista de adyacencia: $O(R + E)$ con marcado al encolar o apilar para evitar revisitas.
- En regiones muy fragmentadas donde predominan bordes parciales, el grafo mantiene conectividad correcta aunque la ganancia de bloques disminuya.

## Referencias

- Brodal, Davoodi, Lewenstein, Raman y Satti (2012), *Two Dimensional Range Minimum Queries and Fibonacci Lattices*
- Pat Morin (2013), *Open Data Structures*
