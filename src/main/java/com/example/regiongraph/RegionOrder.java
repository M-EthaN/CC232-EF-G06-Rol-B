package com.example.regiongraph;

public class RegionOrder {
    static final class Node {
        String key;
        Node left;
        Node right;
        Node parent;

        Node(String key, Node parent) {
            this.key = key;
            this.parent = parent;
        }
    }

    private Node root;
    private int size;

    public boolean insert(String key) {
        if (key == null || key.isEmpty()) {
            throw new IllegalArgumentException("La clave no puede ser null ni vacía");
        }
        if (root == null) {
            root = new Node(key, null);
            size = 1;
            return true;
        }
        Node cur = root;
        while (true) {
            int cmp = key.compareTo(cur.key);
            if (cmp == 0) {
                return false;
            }
            if (cmp < 0) {
                if (cur.left == null) {
                    cur.left = new Node(key, cur);
                    size++;
                    return true;
                }
                cur = cur.left;
            } else {
                if (cur.right == null) {
                    cur.right = new Node(key, cur);
                    size++;
                    return true;
                }
                cur = cur.right;
            }
        }
    }

    public boolean findWindow(String key) {
        return findNode(key) != null;
    }

    Node findNode(String key) {
        if (key == null) {
            return null;
        }
        Node cur = root;
        while (cur != null) {
            int cmp = key.compareTo(cur.key);
            if (cmp == 0) {
                return cur;
            }
            cur = cmp < 0 ? cur.left : cur.right;
        }
        return null;
    }

    public int size() {
        return size;
    }
}
