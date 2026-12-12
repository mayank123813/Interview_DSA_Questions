package arrays;

public class maxtimetosellstock {
    static void main() {
        int[] arr = {7, 1, 5, 3, 6, 4};
        int min = Integer.MAX_VALUE;
        int max = 0;

//        for (int i=0;i<arr.length;i++) {
//            min = Math.min(min,arr[i]);
//            max = Math.max(max,arr[i]-min);
//        }
//        System.out.println(max);
//    }

        //brute force
        for(int i =0;i<arr.length;i++) {
           int profit = 0;
            for (int j = i; j < arr.length; j++) {
                profit=arr[j]-arr[i];
                max=Math.max(profit,max);
            }
        }
        System.out.println(max);
    }
}