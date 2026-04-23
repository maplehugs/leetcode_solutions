package HashMa_Learning;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class simplehash {

    public static void main(String[] args) {

        int[] array = {2,2,3,3,4};

        Map<Integer,Integer> map = new HashMap<Integer,Integer>();

        for (int n : array) {
            map.put(n, map.getOrDefault(n, 0) + 1);

        }

        for (int n : map.keySet()) {
            if (map.get(n) == 1) {
                System.out.println(n);
            }
        }


    }
}