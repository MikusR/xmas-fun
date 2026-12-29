package lv.id.mikusr.datatypes;

import java.util.Arrays;

public class ArrayList {
    private Object[] data;
    private int size;

    public ArrayList() {
        this.size = 0;
        this.data = new Object[7];
    }

    public void add(Object value) {
        if (this.size >= this.data.length) {
            grow();
        }
        this.size += 1;
        data[this.size - 1] = value;
    }

    private void grow() {
        int newSize = this.size + (this.size / 2);
        this.data = Arrays.copyOf(this.data, newSize);
    }

    public String values() {
        StringBuilder values = new StringBuilder();
        for (int i = 0; i < this.size; i++) {
            values.append("[").append(i).append("]=").append(this.data[i]);
        }
        return values.toString();
    }

    public int getSize() {
        return this.size;
    }
}
