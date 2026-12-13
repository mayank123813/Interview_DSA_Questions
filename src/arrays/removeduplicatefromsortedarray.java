package arrays;

import java.util.ArrayList;

public class removeduplicatefromsortedarray {

    static void main() {
        int[] arr = {1,1,1,1,2,2,2,2,3,3};
        int n  = arr.length;
        ArrayList<Integer> list = new ArrayList<>();
        int i = 0;
        int j = 0;
        while(j<arr.length){

            while(j<arr.length && arr[j]==arr[i]){
                j++;
            }
            if(j<arr.length && arr[i]!=arr[j]){
                list.add(arr[i]);
                i=j;
            }
            else{
                list.add(arr[i]);
                break;
            }

        }
        for(int ele:list){
            System.out.print(ele+" ");
        }
    }
}
/*
rememeber that if there exist duplicate in last then if dont use that else then we would have got it
 */