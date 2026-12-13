package arrays;

import java.util.HashMap;

public class twosum {
    static void main() {
        int[] arr={2,7,11,15};
        int target = 9;

        int[] ans = twosum(arr, target);

        for (int i : ans) {
            System.out.print(i+" ");
        }


    }
    public static int[] twosum(int[] arr, int target) {

        HashMap<Integer,Integer> map=new HashMap<Integer,Integer>();
        for(int i=0;i<arr.length;i++) {
            int complement = target-arr[i];
            if(map.containsKey(complement)) {
                return new int[]{map.get(complement),i};

            }
            map.put(arr[i],i);
        }
        return null;
    }
}


//  ans.add(Arrays.asList(map.get(complement), i)); remember
