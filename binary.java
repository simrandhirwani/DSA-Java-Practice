public class binary {
    public static int toDecimal(int n) {
        int ans = 0;
        int i = 0;

        while (n > 0) {
            int lastDigit = n % 10;
            ans += lastDigit * Math.pow(2, i);  // typecast later
            n = n / 10;
            i++;
        }

        return (int) ans; 
    }

    public static void main(String[] args) {
        int n = 100;  // binary 100 = decimal 4
        int decimal = toDecimal(n);
        System.out.println("Decimal of binary " + n + " is: " + decimal);
    }
}
