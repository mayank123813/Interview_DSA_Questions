package Queue;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;

public class maximumwindow {
    static void main() {
        int[] arr = {1,2,3,1,2,8,0,9,11,3,32};
        int k = 3;

        Deque<Integer> deque = new ArrayDeque<>();
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0; i < arr.length; i++){

            if(!deque.isEmpty() && deque.peekFirst() <=i-k){
                deque.pollFirst();
            }
            while(!deque.isEmpty() && arr[deque.peekLast()]<=arr[i]){
                deque.pollLast();
            }
            deque.offerLast(i);
            if(i>=k-1){
                list.add(arr[deque.peekFirst()]);
            }
        }

        for(int i : list){
            System.out.print(i+" ");
        }

    }
}

//o(k) ->space because dequeue is storing k at a time
