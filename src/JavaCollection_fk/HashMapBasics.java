package JavaCollection_fk;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapBasics {
    static void main(String[] args) {

        Map<String, String> mapping = new HashMap<>();
        {


            // insertion
            mapping.put("in", "India");
            mapping.put("en", "England");
            mapping.put("us", "United States");
            System.out.println(mapping);

        }
        Map<String, String> table = new HashMap<>();
        {
            table.put("br", "brazil");

            System.out.println("Before:" + table);
            table.putAll(mapping);
            System.out.println("After:" + table);

            // deletion
            table.remove("en");
            System.out.println(table);
//            System.out.println(table.size());
           // table.clear();
            System.out.println(table.get("br"));

            System.out.println(table.getOrDefault("usa","NONE"));

            System.out.println(table.containsKey("in"));

            System.out.println(table.containsValue("United States"));
            System.out.println(table);

            table.replace("in","Indonesia");
            System.out.println(table);

            Set<String> keyset = table.keySet();

            System.out.println(keyset);

            Collection<String>valueSet = table.values();
            System.out.println(valueSet);

            // get all the entries from the map

            Set<Map.Entry<String,String>>entrySet = table.entrySet();
            System.out.println("Printing entries : "+entrySet);

        }

    }

}