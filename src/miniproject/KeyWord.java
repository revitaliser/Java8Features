package miniproject;

public class KeyWord {
    private String key;

    @Override
    public String toString() {
        return "keyWord{" +
                "key='" + key + '\'' +
                ", count=" + count +
                '}';
    }

    private int count;

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public KeyWord(String key, int count) {
        this.key = key;
        this.count = count;
    }


}
