package lv.id.mikusr.linked_list;

public class Cli {
    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList();
        System.out.println("Size: " + linkedList.getSize());
        linkedList.printValues();
        Node node1 = new Node();
        node1.setVal(3);
        linkedList.printValues();
        linkedList.setHead(node1);
        linkedList.getHead().setNext(new Node(2));
        linkedList.add(43);
        linkedList.add(42);
        linkedList.find(2);
        linkedList.find(52);
        linkedList.printValues();
        System.out.println("Size: " + linkedList.getSize());
        System.out.println("removed: " + linkedList.removeLast().getVal());
        linkedList.printValues();
        System.out.println("Size: " + linkedList.getSize());
        System.out.println("removed: " + linkedList.removeLast().getVal());
        linkedList.printValues();
        System.out.println("Size: " + linkedList.getSize());
    }
}
