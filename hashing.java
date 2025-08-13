import java.util.HashMap;

public class hashing {
    
    public static void main(String[] args) {
        //create
        HashMap<String,Integer>hm = new HashMap<>();

        //insert
        hm.put("india", 100);
        hm.put("indonesia", 150);
        hm.put("america", 909);

        System.out.println(hm);
        //get= o(1)
        int population = hm.get("india");
        System.out.println(population);

        //containskey
        System.out.println(hm.containsKey("india")); //true return

        //remove operation
        hm.remove("india");

        //Iterate
        // Set<String> keys = hm.keySet();
        // System.out.println(keys);

        // for (String k : keys) {
        //     System.out.println(k, "value="+hm.get(k));
        // }
    }
}
