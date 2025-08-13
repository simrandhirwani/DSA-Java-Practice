import java.util.HashMap;
import java.util.HashSet;

public class HashmapB {
    //frequency wale sawal == hashmap implementations

    //hash set - no duplicates unordered and null is allowed, implemented by hashmaps
    //basic kaam is to store unique values

    //valid anagrams
    public static boolean isAnagram(String s, String t){
        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }

        for(int i = 0;i<t.length();i++){
            char ch = t.charAt(i);
            if(map.get(ch)!=null){
                if(map.get(ch)==1){
                    map.remove(ch);
                }else{
                    map.put(ch,map.get(ch)-1);
                }
            }else{
                return false;
            }
        }
    return map.isEmpty(); 
    }

    //count distinct elements questions - O(n) 
    //with netsted loops it was o(n2)

    // public static void main(String[] args) {
    //     int num[]={4,3,2,5,6,7,3,4,2,1};
    //     HashSet<Integer> set = new HashSet<>();

    //     for(int i = 0;i<num.length;i++){
    //         set.add(i);
    //     }
    //     System.out.println("ans = "+set.size());
    // }

    //Union and intersection of two arrays
    // public static void main(String[] args) {
    //     int arr1[] ={7,3,9};
    //     int arr2[] ={6,3,9,2,9,4};

    //     HashSet<Integer> set = new HashSet<>();

    //     //union
    //     for(int i = 0;i<arr1.length;i++){
    //         set.add(arr1[i]);
    //     }
    //     for(int i = 0;i<arr2.length;i++){
    //         set.add(arr2[i]);
    //     }

    //     System.out.println("union = "+set.size());

    //     //intersection
    //     set.clear();
    //     for(int i = 0;i<arr1.length;i++){
    //         set.add(arr1[i]);
    //     }

    //     int count = 0;
    //     for(int i = 0;i<arr2.length;i++){
    //         if(set.contains(arr2[i])){
    //             count++;
    //             set.remove(arr2[i]);
    //         }
    //     }
    // }

    //Find Itenary of tickets

    public static String getStart(HashMap<String,String> tickets){
        HashMap<String,String> revMap = new HashMap<>();

        for(String key: tickets.keySet()){
            revMap.put(tickets.get(key), key);
        }

        for(String key : tickets.keySet()){
            if(!revMap.containsKey(key)){
                return key; // starting point
            }
        }
        return null;
    }

    //largest subarray with 0 sum
    // public static void main(String[] args) {
    //     int arr[] = {15,-2,2,-8,1,7,10,23};

    //     HashMap<Integer, Integer>map = new HashMap<>();
    //     //sum, idx

    //     int sum = 0;
    //     int len = 0;

    //     for(int j = 0;j<arr.length;j++){
    //         sum+= arr[j];
    //         if(map.containsKey(sum)){
    //             len = Math.max(len, j-map.get(sum));
    //         }else{
    //             map.put(sum,j);
    //         }
    //     }
    //     System.out.println(len);
    // }

    //subarray sum equal to K -- 0(n) is tc
    // public static void main(String[] args) {
    //     int arr[]= {10,2,-2,-20,10};
    //     int k = 10;

    //     HashMap<Integer,Integer> map = new HashMap<>();
    //     //sum, count

    //     map.put(0,1);

    //     int sum = 0;
    //     int ans = 0;

    //     for(int j = 0;j<arr.length;j++){
    //         sum+= arr[j];
    //         if(map.containsKey(sum-k)){
    //             ams+= map.get(sum-k);
    //         }
    //         map.put(sum,map.getOrDefault(sum, 0)+1);
    //     }
    //     System.out.println(ans);
    // }
    

 //q1 - integer array find all elements that appear more then n/3 times n =arr.length

    public static void main(String[] args) {
        int arr[] = {1,3,2,5,1,3,1,5,1};

        HashMap<Integer,Integer> map = new HashMap<>();

         for(int i = 0;i<arr.length;i++){
        //     if(map.containsKey(arr[i])){
        //         map.put(arr[i], map.get(arr[i])+1);
        //     }else{
        //         map.put(arr[i],1);
        //     }

            map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
        }

        //Set<Integer> keySet = map.keySet();
        for(Integer key: map.keySet()){
            if(map.get(key)>arr.length/3){
                System.out.println(key);
            }
        }
    }
}
