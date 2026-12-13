public class MainFile {

    public static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println("Hello from Jenkins!");
        System.out.println("Application started successfully.");

        int result = add(10, 20);

        if (result != 30) {
            throw new RuntimeException("Test failed!");
        }

        System.out.println("Test passed!");
        System.out.println("Build completed successfully.");
    }
}
