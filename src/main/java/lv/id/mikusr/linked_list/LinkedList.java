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

    public String values() {
        Node node = getHead();
        StringBuilder values = new StringBuilder();
        int index = 0;
        if (node == null) {
            return "Empty";
        }
        while (node != null) {
            if (index > 0) {
                values.append(", ");
            }
            values.append("[").append(index).append("]=").append(node.getVal());
            index += 1;
            node = node.getNext();
        }
        return values.toString();
    }

    public int get(int index) {
        Node node = getHead();
        int counter = 0;

        if (index < 0) {
            throw new IndexOutOfBoundsException("Index < 0");
        }

        while (node != null) {
            if (counter == index) {
                return node.getVal();
            }
            counter += 1;
            node = node.getNext();
        }
        throw new IndexOutOfBoundsException("No node at index: " + index);
    }

    public int find(int value) {
        Node node = getHead();
        int index = 0;

        while (node != null) {
            if (node.getVal() == value) {
                return index;
            }
            index += 1;
            node = node.getNext();
        }
        return -1;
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
