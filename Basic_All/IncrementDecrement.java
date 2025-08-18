public class IncrementDecrement {
    public static void main(String[] args) {
        int i = 5;
        System.out.println("Initial value of i: " + i); // Initial value
        i++; // Post-increment(means the value is increased after the statement is executed)
        System.out.println("After incrementing: " + i);
        ++i; // Pre-increment(means the value is increased before the statement is executed)    
        System.out.println("After incrementing: " + i);
        --i; // Pre-decrement(means the value is decreased before the statement is executed)    
        System.out.println("After decrementing: " + i);
        i--; // Post-decrement(means the value is decreased after the statement is executed)
        System.out.println("After decrementing: " + i);

    }
}
