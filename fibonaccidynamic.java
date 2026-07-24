public class fibonaccidynamic {
    public static void main(String[] args) {
        int n = 10; // Number of Fibonacci numbers to generate
        int[] fib = new int[n];
        
        // Base cases
        fib[0] = 0;
        fib[1] = 1;
        
        // Generate Fibonacci numbers using dynamic programming
        for (int i = 2; i < n; i++) {
            fib[i] = fib[i - 1] + fib[i - 2];
        }
        
        // Print the Fibonacci sequence
        System.out.println("Fibonacci Sequence:");
        for (int i = 0; i < n; i++) {
            System.out.print(fib[i] + " ");
        }
    }
}