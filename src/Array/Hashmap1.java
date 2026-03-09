package Array;
import java.util.*;
public class Hashmap1 {
    public static void main(String[] args) {
        Map<String,Integer> mp= new HashMap<>();
        mp.put("Aakash",21);
        mp.put("Yash",18);
        mp.put("Hammy",22);
        System.out.println(mp); // {Yash=18, Hammy=22, Aakash=21}
        System.out.println(mp.get("Yash"));   // 18 // Getting the value  of a key from the hashmap
        System.out.println(mp.get("Rahul"));  // null
        mp.put("Aakash",25);
        System.out.println(mp.get("Aakash")); //25
        System.out.println(mp.remove("Aakash"));  // 21 // remove a pair from the Hashmap
        System.out.println(mp.remove("Riya"));   // null
        System.out.println(mp);  //{Yash=18, Hammy=22}
        System.out.println(mp.containsKey("Aakash"));  // false // check if a key present in a hashmap or not
        System.out.println(mp.containsKey("Yash")); // true
        // Adding a new entry only if the new key does not exist already
        mp.putIfAbsent("Yashika",34); // will enter
        mp.putIfAbsent("Yash",30);  // will not enter
        // get all keys in the hashmap
        System.out.println(mp.keySet());
        //get all the values in the Hashmap
        System.out.println(mp.values());
        // get all entries in the hashmap
        System.out.println(mp.entrySet());
  // traversing all entries of hashmap - multiple method
        for(String key:mp.keySet()){
            System.out.printf("Age of %s is %d\n", key,mp.get(key));
        }
        for(Map.Entry<String,Integer>e:mp.entrySet()){
            System.out.printf("Age of %s is %d\n",e.getKey(),e.getValue());
        }
        for(var e :mp.entrySet()){
            System.out.printf("Age of %s is %d\n",e.getKey(),e.getValue());
        }
    }
}
