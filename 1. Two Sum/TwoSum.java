import java.util.HashMap;

public class TwoSum {

    public static void main(String[] args) {

        int[] nums = {1, 2, 2, 3, 3, 3};

        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

        for (int n : nums) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }

        // Muestra Frecuencia

        System.out.println(map);









        HashMap<Integer, Integer> map2 = new HashMap<Integer, Integer>();
        int[] nums2 = {4, 1, 2, 1, 2};

        // Se repite 1 ves

        for (int n : nums2) {
            map2.put(n, map2.getOrDefault(n, 0) + 1);
        }

        for (int n : map2.keySet()) {
            if (map2.get(n) == 1) {
                System.out.println(n);
            }
        }

        // TwoSum?

        int[] nums3 = {7, 2, 15, 12, 13, 23, 11};
        int target = 23;

        HashMap<Integer, Integer> map3 = new HashMap<>();

        for (int i = 0; i < nums3.length; i++) {
            int complemento = target - nums3[i];

            if (map3.containsKey(complemento)) {
                System.out.println("Indices: " + map3.get(complemento) + ", " + i);

            }

            map3.put(nums3[i], i);

            System.out.println(map3);

            String hola = "hola nwn";



            System.out.println(hola.length());

        }

    }

}
