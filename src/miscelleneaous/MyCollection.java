package miscelleneaous;

import java.util.Iterator;

public class MyCollection implements Iterable<String>{

    private String[] arr = new String[10];

    @Override
    public Iterator<String> iterator() {
        return new MyIterator();
    }

    class MyIterator implements Iterator<String> {
        private int index = 0;
        @Override
        public boolean hasNext() {
              return index < arr.length && arr[index] != null;
        }

        @Override
        public String next() {
            return arr[index++];
        }
    }

    public static void main(String[] args) {
        MyCollection collection = new MyCollection();
        collection.arr[0] = "abc";
        collection.arr[1] = "efw";
        collection.arr[2] = "ads";
        collection.arr[3] = "hkk";
        collection.arr[4] = "bnm";
        collection.arr[5] = "gsa";
        collection.arr[6] = "mxn";
        collection.arr[7] = "sha";
        collection.arr[8] = "asd";
        collection.arr[9] = "dsd";

        Iterator<String> iterator= collection.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
