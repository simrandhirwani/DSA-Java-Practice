public class p1 {
    //bits- even or odd number
    public static void  bitevenodd(int n){
        if(n%2==0){
            System.out.println("even number: "+n);
        }else{
            System.out.println("odd number:"+n);
        }
    }
//purely for bit manuplation
public static void bitevenodd1(int n) {
    if ((n & 1) == 0) {
        System.out.println("even number: " + n);
    } else {
        System.out.println("odd number: " + n);
    }
}

//swapping the number by bit manuplation
public static void bitManipulationSwap(int a, int b) {
    System.out.println("Before swap: a = " + a + ", b = " + b);

    a = a ^ b;
    b = a ^ b; // here a is already a^b, so b = (a^b)^b = a
    a = a ^ b; // now a = (a^b)^a = b

    System.out.println("After swap: a = " + a + ", b = " + b);
}


//kernighans algorithm-- last bit becomes off always
//n = n & (n-1) while(n!=0) we get same result to check the number of set bits
public static int setbit(int n) {
    int count = 0;
    while (n != 0) {
        n = n & (n - 1); // remove the rightmost set bit
        count++;
    }
    return count;
}
//check if the ith bit is set or not
public static void checkbit(int num, int i) {
    int bitmask = 1 << i; // shift 1 to the ith position

    if ((num & bitmask) != 0) {
        System.out.println("The " + i + "th bit is 1");
    } else {
        System.out.println("The " + i + "th bit is 0");
    }
}
    public static void main(String[] args){
        int n = 20;
       // bitevenodd(n);
        checkbit(4, 1);
    }
}
