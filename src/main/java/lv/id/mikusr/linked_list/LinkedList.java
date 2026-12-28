package lv.id.mikusr.linked_list;

public class LinkedList {
    private Node head;

    public LinkedList() {
        this.head = null;
    }

    public void setHead(Node head) {
        this.head = head;
    }

    public Node getHead() {
        return this.head;
    }

    public void add(int val) {
        Node newNode = new Node(val);
        if (this.getHead() == null) {
            this.setHead(newNode);
            return;
        }
        Node node = getHead();
        while (node.getNext() != null) {
            node = node.getNext();
        }
        node.setNext(newNode);
    }

    public Node removeLast() {
        Node node = getHead();
        if (node == null) {
            return null;
        }
        Node previous = node;
        Node next = node.getNext();
        while (next != null) {
            previous = node;
            node = next;
            next = node.getNext();
        }
        previous.setNext(null);
        return node;
    }

    public void printValues() {
        Node node = getHead();
        if (node == null) {
            System.out.println("no head");
            return;
        }
        while (node != null) {
            System.out.println(node.getVal());
            node = node.getNext();
        }
    }

    public void find(int value) {
        Node node = getHead();
        if (node == null) {
            System.out.println("no head");
            return;
        }
        while (node != null) {
            if (node.getVal() == value) {
                System.out.println("Value: " + value + " found in node: " + node.hashCode());
                return;
            }
            node = node.getNext();
        }
        System.out.println("Value: " + value + " not found");
    }

    public int getSize() {
        int size = 0;
        Node node = getHead();
        if (node == null) {
            return size;
        }
        while (node != null) {
            size += 1;
            node = node.getNext();
        }
        return size;
    }
}
