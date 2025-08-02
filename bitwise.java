public class bitwise {
    //check if the no is odd or even
    //using bitwise and AND operator with 001-->bitwise mask

    public static void bitwiseodd(int n){
        int bitmask = 001;
        //int n;
        if((n & bitmask) ==0){
            //even number
            System.out.println("even number");
        }else{
            System.out.println("odd number");
        }
    }

    public static int getithbit(int n,int i){
        int bitmask = 1<<i;

        if((n & bitmask)== 0 ){
            return 0;
        }else{
            return 1;
        }
    }

    public static int setithbit(int n,int i ){
        int bitmask = 1<<i;
        return n| bitmask;
    }


    public static int clearithbit(int n,int i){
        int bitmask = ~(1<<i);
        return n & bitmask;
    }
   // public static int updateithbit(int n,int i, int newbit){
        // if(newbit==0){
        //     return clearithbit(n,i,);
        // }
        // else{
        //     return setithbit(n, i);
        // }
    
    public static int clearibits(int n,int i,int j){
        int a = (~(0)<<(j+1));
        int b = (1<<i)-1;
        int bitmask = a|b;
        return n & bitmask;
    }

    public static Boolean ispoweroftwo(int n){
        return (n&(n-1))==0;
    }

    //count the set bits 
    public static int countsetbit(int n){
        int count = 0;
        while(n>0){
            if((n&1)!=0){ //check our lsb
                count ++;
            }
            n= n>>1;
        }
        return count;
    }

    //fast exponentiation 
    public static int fastexpo(int a,int n){
        int ans = 1;

        while(n>0){
            if((n&1) != 0){
                //check lsb
                ans = ans * a;
            }
            a= a*a;
            n=n>>1;
        }
        return ans;
    }

    public static void main(String[] args) {
        // bitwiseodd(3);
        // bitwiseodd(5);
        // bitwiseodd(14);

       // System.err.println(getithbit(10,3));
       System.out.println(clearithbit(10, 1));
    }
}
