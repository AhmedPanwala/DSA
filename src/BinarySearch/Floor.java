package BinarySearch;

public class Floor {

    static void main(String[] args) {
        int[] arr={2,5,8,9,10,13,19};
        int target= 11;

        int ans = Flooring(arr,target);

        System.out.println(ans);

    }

    static int Flooring(int[] arr,int target){
        int start =0;
        int end = arr.length-1;

        while(start<=end){
            int mid = start +(end -start)/2;

            if (target == arr[mid]) {
                return mid;
            }

            if (target > arr[mid]) {
                start = mid + 1;
            }

            if (target < arr[mid]) {
                end = mid -1;
            }
        }
        return end;
    }

}
