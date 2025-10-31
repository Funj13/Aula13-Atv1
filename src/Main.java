public class Main {
    static class Node {
        int value;
        Node prev, next;
        Node(int v) { value = v; }
    }

    static class DoublySortedList {
        private Node head;
        private Node tail;

        public void insertInOrder(int v) {
            Node n = new Node(v);
            if (head == null) {
                head = tail = n;
                return;
            }

            Node cur = head;
            while (cur != null && cur.value <= v) {
                cur = cur.next;
            }

            if (cur == head) {
                n.next = head;
                head.prev = n;
                head = n;
            } else if (cur == null) {
                tail.next = n;
                n.prev = tail;
                tail = n;
            } else {
                Node p = cur.prev;
                p.next = n;
                n.prev = p;
                n.next = cur;
                cur.prev = n;
            }
        }

        public String toAscendingString() {
            StringBuilder sb = new StringBuilder();
            Node cur = head;
            boolean first = true;
            while (cur != null) {
                if (!first) sb.append(", ");
                sb.append(cur.value);
                first = false;
                cur = cur.next;
            }
            return sb.toString();
        }

        public String toDescendingString() {
            StringBuilder sb = new StringBuilder();
            Node cur = tail;
            boolean first = true;
            while (cur != null) {
                if (!first) sb.append(", ");
                sb.append(cur.value);
                first = false;
                cur = cur.prev;
            }
            return sb.toString();
        }
        public int removePrimesByAbsoluteValue() {
            int removed = 0;
            Node cur = head;
            while (cur != null) {
                Node next = cur.next;
                int a = Math.abs(cur.value);
                if (isPrime(a)) {
                    removeNode(cur);
                    removed++;
                }
                cur = next;
            }
            return removed;
        }

        private void removeNode(Node n) {
            if (n.prev != null) n.prev.next = n.next; else head = n.next;
            if (n.next != null) n.next.prev = n.prev; else tail = n.prev;
            n.next = n.prev = null;
        }

        private boolean isPrime(int n) {
            if (n <= 1) return false;
            if (n <= 3) return true;
            if (n % 2 == 0) return false;
            int r = (int)Math.sqrt(n);
            for (int i = 3; i <= r; i += 2) {
                if (n % i == 0) return false;
            }
            return true;
        }
    }

    public static void main(String[] args) {
        final int SIZE = 1000;
        final int MIN = -9999;
        final int MAX = 9999;

        int[] vetor = new int[SIZE];

        for (int i = 0; i < SIZE; i++) {
            vetor[i] = (int)(Math.random() * (MAX - MIN + 1)) + MIN; 
        }

        System.out.println("Vetor (ordem de geração):");
        printArray(vetor);

        DoublySortedList list = new DoublySortedList();
        for (int v : vetor) list.insertInOrder(v);

        System.out.println();
        System.out.println("Lista em ordem crescente:");
        System.out.println(list.toAscendingString());

        System.out.println();
        System.out.println("Lista em ordem decrescente:");
        System.out.println(list.toDescendingString());

        int removed = list.removePrimesByAbsoluteValue();
        System.out.println();
        System.out.println("Removidos (números primos por valor absoluto): " + removed);

        System.out.println();
        System.out.println("Lista após remoção de primos (crescente):");
        System.out.println(list.toAscendingString());

        System.out.println();
        System.out.println("Lista após remoção de primos (decrescente):");
        System.out.println(list.toDescendingString());
    }

    private static void printArray(int[] arr) {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) sb.append(", ");
            sb.append(arr[i]);
            if ((i + 1) % 20 == 0 && i + 1 < arr.length) sb.append("\n");
        }
        sb.append(']');
        System.out.println(sb.toString());
    }
}
