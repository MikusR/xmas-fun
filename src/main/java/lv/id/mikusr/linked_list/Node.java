package lv.id.mikusr.linked_list;

public class Node {
    int val;
    Node next;

    public Node() {
    }

    public Node(int val) {
        setVal(val);
    }

    public void setVal(int val) {
        this.val = val;
    }

    public int getVal() {
        return this.val;
    }

    public void setNext(Node next) {
        this.next = next;
    }

    public Node getNext() {
        return this.next;
    }
}
