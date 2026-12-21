package lv.id.mikusr.linked_list;

public class LinkedList {
    Node head;

    public LinkedList(Node head) {
        this.head = head;
    }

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

    public void printValues() {
        Node node = getHead();
        if (node == null) {
            System.out.println("no head");
        }
        while (node != null) {
            System.out.println(node.getVal());
            node = node.getNext();
        }
    }
}
