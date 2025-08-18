public class BODMAS {
    public static void main(String[] args) {
        System.out.println(10 + 20 * 2);      // 50 (20*2=40, +10=50)
        System.out.println((10 + 20) * 2);    // 60 (brackets first)
        int a = 5, b = 10, c = 2;
        System.out.println(a + b * c);        // 25
        int x = 100, y = 5, z = 2;
        System.out.println((x / y) - z * 2);  // 16
    }
}

