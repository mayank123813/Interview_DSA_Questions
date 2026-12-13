package arrays;

public class maximumsubarray {
    static void main() {
        int[] arr = {-1,2,-8,0,1,9,-11,12,7};
        int n = arr.length;

        int max = Integer.MIN_VALUE;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
            max = Math.max(max, sum);
            if(sum<0){
                sum = 0;
            }
        }
        System.out.println(max);
    }
}

/*
kadane algo
 */
