package arrays;

import java.util.HashSet;

public class containsduplicate {
    static void main() {
        int[] arr = {1, 2, 3, 4, 5,1};

        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            if(set.contains(arr[i])){
                System.out.println("true");
                break;
            }
            set.add(arr[i]);
        }

    }
}
