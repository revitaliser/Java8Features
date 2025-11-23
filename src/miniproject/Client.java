package miniproject;

public class Client {

    public static void main(String[] args) {
        KeyAnalyzer analyzer = new HashMapKeyAnalyzer();
        analyzer.storeKey("pen");
        analyzer.storeKey("pencil");
        analyzer.storeKey("pen");
        analyzer.storeKey("laptop");
        analyzer.storeKey("charger");
        analyzer.storeKey("charger");
        analyzer.storeKey("mobile");
        analyzer.storeKey("table");
        analyzer.storeKey("chair");
        analyzer.storeKey("pillow");
        analyzer.storeKey("bedsheet");
        analyzer.storeKey("ac");
        analyzer.storeKey("paper");
        analyzer.storeKey("pen");
        analyzer.storeKey("paper");


//        System.out.println(analyzer.fetchKey());
        System.out.println(analyzer.fetchKeysWithCount());
    }

}

// do some changes, get the sorted element in desc by using treeset
