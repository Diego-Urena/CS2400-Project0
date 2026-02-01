public class Demo {

    public static int Add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) throws Exception {
        Object result = Add(5, 10);
        Add(2, 3);
    }
}
