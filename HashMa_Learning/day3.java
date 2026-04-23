package HashMa_Learning;

import java.util.HashMap;

public class day3 {
    public static void main(String[] args) {


        int[] nums3 = {7, 2, 15, 12, 13, 23, 11};
        int target = 23;

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums3.length; i++) {
            map.put(nums3[i], i);
            int pair = target - nums3[i];
            if (map.containsKey(pair)) {
                System.out.println("Pair indexes are: " + map.get(pair) + " , " + i);
            }

        }


    }

}
