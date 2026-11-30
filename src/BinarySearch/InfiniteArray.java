package BinarySearch;

public class InfiniteArray {

    static void main(String[] args) {

        int[] arr = {1,3,4,6,7,9,10,13,14,15,18,20,21,24,26};
        int target = 26;

        int result = ans(arr,target);
        System.out.println(result);

    }

    static int ans (int[] arr, int target){
        int start=0;
        int end = 1;

        while (target>arr[end]){
            int newStart = end+1;
            end = end + (end-start+1)*2;
            start=newStart;
        }
        return BinarySearch(arr,target,start,end);

    }

    static int BinarySearch(int[] arr, int target, int start, int end){

        while (start<=end){
            int mid = start + (end-start)/2;
            if (target>arr[mid]){
                start=mid+1;
            }
            else if (target<arr[mid]){
                end=mid-1;
            }
            else  {
                return mid;
            }
        }
        return -1;
    }
}
