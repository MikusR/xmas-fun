package lv.id.mikusr.linked_list;

public class Cli {
    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList();
        Node node1 = new Node();
        node1.setVal(3);
        linkedList.setHead(node1);
        linkedList.getHead().setNext(new Node(2));
        System.out.println(linkedList.getHead().getVal());
    }
}
