package lv.id.mikusr.cli;

import lv.id.mikusr.datatypes.ArrayList;

public class ArrayListCli {
    public static void main(String[] args) {
        ArrayList list = new ArrayList();
        System.out.println(list.getSize());
        list.add(41);
        list.add(14);
        list.add(41);
        list.add(14);
        list.add(41);
        list.add(14);
        list.add("41");
        System.out.println(list.getSize());
        list.add("Fourteen");
        System.out.println(list.getSize());
        System.out.println(list.values());
    }
}
