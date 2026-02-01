public class Demo {

    public static int Add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) throws Exception {
        System.out.println("🎮 Welcome to the Add Function Demo! 🎮\n");
        
        // Fun examples
        int[] numbers1 = {10, 42, 99, 7};
        int[] numbers2 = {5, 8, 1, 13};
        
        for (int i = 0; i < numbers1.length; i++) {
            int sum = Add(numbers1[i], numbers2[i]);
            System.out.println(numbers1[i] + " + " + numbers2[i] + " = " + sum);
        }
        
        System.out.println("\n✨ Grand total: " + Add(Add(Add(10, 42), 99), 7) + " ✨");
    }
}
