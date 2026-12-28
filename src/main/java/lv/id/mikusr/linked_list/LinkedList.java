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

    public Node removeAt(int index) {
        if (index < 0) {
            throw new IndexOutOfBoundsException("Index < 0");
        }
        Node node = getHead();
        int counter = 0;
        if (node == null) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        if (index == 0) {
            this.setHead(node.getNext());
            node.setNext(null);
            return node;
        }
        Node previous = node;
        while (node != null) {
            if (counter == index) {
                previous.setNext(node.getNext());
                node.setNext(null);
                return node;
            }
            counter += 1;
            previous = node;
            node = node.getNext();
        }
        throw new IndexOutOfBoundsException("No node at index: " + index);
    }

//    can be simplified to
//            return removeAt(getSize()-1);
//    at the cost of walking the list twice
    public Node removeLast() {
        Node node = getHead();
        if (node == null) {
            return null;
        }
        Node previous = node;
        while (node.getNext() != null) {
            previous = node;
            node = node.getNext();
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
