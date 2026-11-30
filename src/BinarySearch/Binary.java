package BinarySearch;

public class Binary {

    static void main(String[] args) {

        int[] arr = {1,4,6,8,10,13,16,18};
        int target= 10;

        int ans = BinarySearch(arr, target);
        System.out.print(ans);


    }

    static int BinarySearch(int[] arr,int target){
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
        return -1;
    }









}

