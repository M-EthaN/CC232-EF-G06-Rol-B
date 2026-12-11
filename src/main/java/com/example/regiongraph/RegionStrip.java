package com.example.regiongraph;

public class RegionStrip {

    public static final class SinglyList {
        private static final class Node {
            final String id;
            Node next;

            Node(String id) {
                this.id = id;
            }
        }

        private Node head;
        private Node tail;
        private int size;

        public void append(String id) {
            Node node = new Node(id);
            if (head == null) {
                head = node;
                tail = node;
            } else {
                tail.next = node;
                tail = node;
            }
            size++;
        }

        public boolean removeMark(String id) {
            if (id == null || head == null) {
                return false;
            }
            if (id.equals(head.id)) {
                head = head.next;
                if (head == null) {
                    tail = null;
                }
                size--;
                return true;
            }
            Node prev = head;
            Node cur = head.next;
            while (cur != null) {
                if (id.equals(cur.id)) {
                    prev.next = cur.next;
                    if (cur == tail) {
                        tail = prev;
                    }
                    size--;
                    return true;
                }
                prev = cur;
                cur = cur.next;
            }
            return false;
        }

        public int size() {
            return size;
        }

        public String[] toArray() {
            String[] out = new String[size];
            Node cur = head;
            int i = 0;
            while (cur != null) {
                out[i++] = cur.id;
                cur = cur.next;
            }
            return out;
        }
    }
}
