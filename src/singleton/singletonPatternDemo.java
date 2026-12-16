package singleton;

public class singletonPatternDemo {
    public static void main(String[] args) {
        SingleObject instance = SingleObject.getInstance();

        instance.showMessage();
    }
}
