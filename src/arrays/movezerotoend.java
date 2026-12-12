package arrays;

public class movezerotoend {
    static void main() {
        int[] arr={1,2,0,5,0,11,0};
        int pos = 0;

        for(int j=0;j<arr.length;j++){
            if(arr[j]==0 && arr[pos]==0){
                continue;
            }
            else if (arr[pos]==0 && arr[j]!=0) {
                int temp = arr[j];
                arr[j] = arr[pos];
                arr[pos] = temp;
                pos++;
            }
            else{
                pos++;
            }
        }
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
}
