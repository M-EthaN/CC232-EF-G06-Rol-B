package com.example.regiongraph;

import com.example.regiongraph.model.Region;

public class Tests {
    public static void main(String[] args) {
        testValidator();
        testRegionStrip();
        testRegionOrderDrop();
        testRegionKeys();
        testTileGraph();
        System.out.println("ROL_B_TESTS_OK");
    }

    private static void testValidator() {
        Region a = new Region("a", 0, 0, 4, 4);
        Region b = new Region("b", 4, 0, 8, 4);
        Region c = new Region("c", 4, 4, 8, 8);
        check(RegionValidator.areAdjacentByEdge(a, b), "borde vertical");
        check(!RegionValidator.areAdjacentByEdge(a, c), "solo esquina no es adyacente");
        check(RegionValidator.validateBounds("x", 2, 2, 2, 4, 8, 8) != null, "intervalo vacío");
        check(RegionValidator.validateBounds("x", 0, 0, 9, 4, 8, 8) != null, "fuera de rango");
    }

    private static void testRegionStrip() {
        RegionStrip.SinglyList sll = new RegionStrip.SinglyList();
        sll.append("a");
        sll.append("b");
        sll.append("c");
        check(sll.removeMark("b") && !sll.removeMark("z") && sll.size() == 2, "SLL removeMark");

        RegionStrip.DoublyList dll = new RegionStrip.DoublyList();
        dll.append("a");
        dll.append("b");
        dll.append("c");
        check(dll.removeMark("a") && dll.checkReciprocity(), "DLL remove head");
        check(dll.removeMark("c") && dll.checkReciprocity() && dll.size() == 1, "DLL remove tail");
    }

    private static void testRegionOrderDrop() {
        RegionOrder bst = new RegionOrder();
        String[] keys = { "m", "d", "t", "b", "f", "p", "x" };
        for (String k : keys) {
            bst.insert(k);
        }
        check(!bst.dropWindow("missing"), "baja ausente");
        check(bst.dropWindow("b") && !bst.findWindow("b"), "baja 0 hijos");
        check(bst.dropWindow("d") && !bst.findWindow("d") && bst.findWindow("f"), "baja 1 hijo");
        check(bst.dropWindow("m") && !bst.findWindow("m") && bst.findWindow("p"), "baja raíz 2 hijos");
        check(bst.size() == 4, "size final tras bajas");
    }

    private static void testRegionKeys() {
        RegionKeys map = new RegionKeys(2);
        check(map.registerWindow("r1"), "add r1");
        check(map.registerWindow("r2"), "add r2");
        check(map.registerWindow("r3"), "add r3");
        check(!map.registerWindow("r2"), "duplicado r2");
        check(map.collisions() > 0, "colisión esperada con capacidad 2");
        check(map.remove("r2") && !map.contains("r2"), "remove r2");
    }

    private static void testTileGraph() {
        TileGraph g = new TileGraph(5);
        g.addEdge(0, 1);
        g.addEdge(1, 2);
        g.addEdge(3, 4);
        int[] dist = g.levelsFromTile(0);
        check(dist[0] == 0 && dist[1] == 1 && dist[2] == 2 && dist[3] == -1, "BFS niveles");
        boolean[] low = { true, true, false, true, true };
        int[] rec = g.labelLowQuality(low);
        int[] itr = g.labelLowQualityIterative(low);
        for (int i = 0; i < 5; i++) {
            check(rec[i] == itr[i], "equivalencia DFS rec/iter en vértice " + i);
        }
    }

    private static void check(boolean cond, String msg) {
        if (!cond) {
            throw new AssertionError("Fallo: " + msg);
        }
    }
}
