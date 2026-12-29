package lv.id.mikusr.linked_list;

public class Node<T> {
    private T val;
    private Node<T> next;

    public Node() {
    }

    public Node(T val) {
        setVal(val);
    }

    public void setVal(T val) {
        this.val = val;
    }

    public T getVal() {
        return this.val;
    }

    public void setNext(Node<T> next) {
        this.next = next;
    }

    public Node<T> getNext() {
        return this.next;
    }
}
