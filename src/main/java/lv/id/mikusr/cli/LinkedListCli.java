package lv.id.mikusr.cli;

import lv.id.mikusr.datatypes.LinkedList;
import lv.id.mikusr.datatypes.Node;

public class LinkedListCli {
    public static void main(String[] args) {
        LinkedList<Integer> linkedList = new LinkedList<>();
        LinkedList<String> slist = new LinkedList<>();
        printSize(linkedList);
        System.out.println(linkedList.values());
        Node<Integer> node1 = new Node<>();
        node1.setVal(3);
        System.out.println(linkedList.values());
        linkedList.setHead(node1);
        linkedList.getHead().setNext(new Node<>(2));
        linkedList.add(43);
        linkedList.add(42);
        System.out.println(linkedList.values());
        removeAndPrintValue(linkedList, 0);
        System.out.println(linkedList.values());
        printFindResult(linkedList, 2);
        printFindResult(linkedList, 52);
        printValueAtIndex(linkedList, 1);
        printSize(linkedList);
        System.out.println(linkedList.values());
        removeAndPrintValue(linkedList, 2);
        System.out.println(linkedList.values());

        printValueAtIndex(linkedList, 3);

        printSize(linkedList);
        System.out.println(linkedList.values());
        removeAndPrintValue(linkedList, linkedList.getSize()-1);
        System.out.println(linkedList.values());
        printSize(linkedList);
        slist.add("One");
        slist.add("Two");
        printSize(slist);
        System.out.println(slist.values());
        printFindResult(slist, "Two");
    }

    private static void printSize(LinkedList<?> list) {
        System.out.println("Size: " + list.getSize());
    }

    private static <T> void printFindResult(LinkedList<T> list, T value) {
        int result = list.find(value);
        if (result == -1) {
            System.out.println(value + " not found");
            return;
        }
        System.out.println(value + " found at " + result);
    }

    private static void printValueAtIndex(LinkedList<?> list, int index) {
        try {
            System.out.println("Element at index: " + index + " = " + list.get(index));
        } catch (IndexOutOfBoundsException error) {
            System.out.println("Print value at index error: " + error.getMessage());
        }
    }

    private static void removeAndPrintValue(LinkedList<?> list, int index) {
        try {
            System.out.println("removed: " + list.removeAt(index).getVal());
        } catch (IndexOutOfBoundsException error) {
            System.out.println("Removal Error: " + error.getMessage());
        }
    }
}
