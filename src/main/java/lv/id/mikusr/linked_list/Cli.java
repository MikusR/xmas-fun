package lv.id.mikusr.linked_list;

public class Cli {
    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList();
        printSize(linkedList);
        System.out.println(linkedList.values());
        Node node1 = new Node();
        node1.setVal(3);
        System.out.println(linkedList.values());
        linkedList.setHead(node1);
        linkedList.getHead().setNext(new Node(2));
        linkedList.add(43);
        linkedList.add(42);
        System.out.println(linkedList.values());
        linkedList.removeAt(0);
        System.out.println(linkedList.values());
        printFindResult(linkedList, 2);
        printFindResult(linkedList, 52);
        printValueAtIndex(linkedList, 3);
        printSize(linkedList);
        System.out.println(linkedList.values());
        System.out.println("removed: " + linkedList.removeLast().getVal());
        System.out.println(linkedList.values());

        printValueAtIndex(linkedList, 3);

        printSize(linkedList);
        System.out.println(linkedList.values());
        System.out.println("removed: " + linkedList.removeLast().getVal());
        System.out.println(linkedList.values());
        printSize(linkedList);
    }

    private static void printSize(LinkedList list) {
        System.out.println("Size: " + list.getSize());
    }

    private static void printFindResult(LinkedList list, int value) {
        int result = list.find(value);
        if (result == -1) {
            System.out.println(value + " not found");
            return;
        }
        System.out.println(value + " found at " + result);
    }

    private static void printValueAtIndex(LinkedList list, int index) {
        try {
            System.out.println("Element at index: " + index + " = " + list.get(index));
        } catch (IndexOutOfBoundsException error) {
            System.out.println("Error: " + error.getMessage());
        }
    }
}
