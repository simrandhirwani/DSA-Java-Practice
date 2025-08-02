public class substring {
    public static String substring(String str,int si, int ei){
        String substr = "";
        for(int i = si; i<=ei;i++){
            substr +=str.charAt(i);
        }
        return substr;
    }

    //largest string in the lexicographic way
    //compare and comparetoignorecase


    public static void main(String[] args) {
        String str = "Hellow world";
        String fruits[]={"aaple","banana","mango"};

        String largest = fruits[0];

        // for(int i = 0;i<fruits.length;i++){
        //     if(largest.compareTo(fruits[i])<0){
        //         largest=fruits[i];
        //     }
        // }

        System.out.println(largest);
        System.out.println(substring(str,2,8));
    }
}
