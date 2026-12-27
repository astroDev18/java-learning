
import java.util.HashMap;

public class MapWarmup {

    public static void main(String[] args) {
        HashMap<String, Integer> names = new HashMap<>();

        names.put("Alex", 13);

        System.out.println(names.containsKey("Alex"));
        System.out.println(names.get("Alex")); 
    }
}

