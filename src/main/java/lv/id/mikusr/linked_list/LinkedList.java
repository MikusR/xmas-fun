package lv.id.mikusr.linked_list;

import java.util.Objects;

public class LinkedList<T> {
    private Node<T> head;

    public LinkedList() {
        this.head = null;
    }

    public void setHead(Node<T> head) {
        this.head = head;
    }

    public Node<T> getHead() {
        return this.head;
    }

    public void add(T val) {
        Node<T> newNode = new Node<T>(val);
        if (this.getHead() == null) {
            this.setHead(newNode);
            return;
        }
        Node<T> node = getHead();
        while (node.getNext() != null) {
            node = node.getNext();
        }
        node.setNext(newNode);
    }

    public Node<T> removeAt(int index) {
        if (index < 0) {
            throw new IndexOutOfBoundsException("Index < 0");
        }
        Node<T> node = getHead();
        int counter = 0;
        if (node == null) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        if (index == 0) {
            this.setHead(node.getNext());
            node.setNext(null);
            return node;
        }
        Node<T> previous = node;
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

    public Node<T> removeLast() {
        Node<T> node = getHead();
        if (node == null) {
            return null;
        }
        Node<T> previous = node;
        while (node.getNext() != null) {
            previous = node;
            node = node.getNext();
        }
        previous.setNext(null);
        return node;
    }

    public String values() {
        Node<T> node = getHead();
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

    public T get(int index) {
        Node<T> node = getHead();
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

    public int find(T value) {
        Node<T> node = getHead();
        int index = 0;

        while (node != null) {
            if (Objects.equals(node.getVal(), value)) {
                return index;
            }
            index += 1;
            node = node.getNext();
        }
        return -1;
    }

    public int getSize() {
        int size = 0;
        Node<T> node = getHead();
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
