public class tiling {

    public static int tilingproblem(int n){
        //2 x n --> floor size

        //base case
        if(n==0 || n==1){
            return 1;
        }
        //vertical choice 
        int fnm1 = tilingproblem(n-1);

        //horizontal choice
        int fnm2 =tilingproblem(n-2);

        int toways = fnm1 + fnm2;
        return toways;
    } 
    //remove duplicates in the string 
    public static void removeduplicates(String str,int idx, StringBuilder newstr, boolean map){
        if(idx == str.length()){
            System.out.println(newstr);
            return;
        }

    //     //kaam
    //     char currchar = str.charAt(idx);
    //     if(map[currchar-'a']==true){
    //         //duplicate
    //         removeduplicates(str, idx+1, newstr, map);
    //     }else{
    //         map[currchar-'a']= true;
    //         removeduplicates(str, idx+1, newstr.append(currchar), map);
    //     }
    }

    //pairing friends problem
    public static int friendspairing(int n){
        if(n==1 || n==2){
            return n;
        }
        //choices 
        //single
        int fnm1 = friendspairing(n-1);
        //pair
        int fnm2 = friendspairing(n-2);
        int pairways = (n-1)*fnm2;

        //total ways
        int totalways = fnm1 + pairways;
        return totalways;
    }

    //binary strings
    public static void printbinarystrings(int n,int lastplace,String str){
        //basecase
        if(n==0){
            System.out.println(str);
            return;
        }

        //kaam
        // if(lastplace==0){
        //     //sit zero on the last chair
        //     printbinarystrings(n-1, 0, str.append("0"));
        //     printbinarystrings(n-1, 1, str.append("1"));
        // } else{
        //     printbinarystrings(n-1, 0, str.append("0"));
        // }

        printbinarystrings(n-1, 0, str+"0");
        if(lastplace == 0){
            printbinarystrings(n-1, 1, str+"1");
        }
    }


    public static void main(String[] args) {
        System.out.println(friendspairing(3));
        
    }
}
