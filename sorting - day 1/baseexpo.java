public class baseexpo {
    //function that takes two parameters base and exponent

    public static double expo(int base, int power){
        double num = 1;
        for(int i = 0;i<power;i++){
             num = num*base;
        }
        return num;
    }
    public static void main(String[] args) {
        System.out.println(expo(5, 4));
    }
}
