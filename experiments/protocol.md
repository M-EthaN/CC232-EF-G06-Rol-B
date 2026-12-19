# Protocolo experimental

## Ejecución reproducible (JDK 17, `-Xmx512m`)

```bash
bash test.sh
```

La campaña completa y la corrida externa $128 \times 128$ se ejecutan en [CC232-EF-G06](https://github.com/crydafan/CC232-EF-G06):

```bash
bash benchmark.sh results/raw
bash run.sh \
  --exp0 data/external/exp0.ppm \
  --exp1 data/external/exp1.ppm \
  --exp2 data/external/exp2.ppm \
  --regions data/external/regions.csv \
  --out results/external
```

## Diseño

- Validación de regiones semiabiertas $[x_0, x_1) \times [y_0, y_1)$ en `RegionValidator`: formato, intervalo vacío y límites de imagen, devolviendo `REJECTED_*` sin mutar el estado válido.
- Adyacencia únicamente por borde compartido de longitud $\ge 1$; contacto por esquina no genera arista.
- Estructuras del rol: `RegionStrip` (S02, listas simple y doble con centinela), `RegionOrder` (S05, bajas `dropWindow` de 0, 1 y 2 hijos), `RegionKeys` (S08, hash encadenado y colisiones) y `TileGraph` (S11 BFS por niveles `levelsFromTile`, S12 DFS recursivo e iterativo `labelLowQuality` con umbral `0.05`).

## Observaciones

- `bash test.sh` verifica los rechazos sin corrupción de estado, la reciprocidad en `RegionStrip`, las bajas en el BST y la conectividad del grafo.
- En el integrador, este módulo genera `results/external/adjacency.csv` (vecinos en orden lexicográfico separados por `;` o `NONE`, y `component_id` determinista) y los conteos de regiones válidas, rechazadas y componentes en `report.csv`.
