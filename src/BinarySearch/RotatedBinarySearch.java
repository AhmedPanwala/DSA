package BinarySearch;

public class RotatedBinarySearch {

    static void main(String[] args) {
        int[] nums = new int[]{1};
        int target = 0;
        int ans = search(nums,target);

        System.out.println(ans);

    }



    static int Findpivot (int[] arr){
        int start=0;
        int end = arr.length-1;

        while (start<=end){
            int mid = start + (end-start)/2;

            if (mid<end && arr[mid]>arr[mid+1]){
                return mid;
            }
            else if (mid>start && arr[mid]<arr[mid-1]){
                return mid-1;
            } else if (arr[mid]<=arr[start]) {
                end = mid-1;
            }
            else {
                start = mid +1;
            }

        }
        return -1;
    }

    //2,4,6,8,10,11,16

    static int BinarySearch (int[] arr, int target,int start, int end){
        while (start<=end){
            int mid = start + (end-start)/2;

            if (arr[mid]==target){
                return mid;
            } else if (arr[mid]>target) {
                end = mid-1;
            }
            else {
                start = mid+1;
            }

        }
        return -1;
    }

    public static int search(int[] nums, int target) {
        int pivot = Findpivot(nums);

        if (pivot==-1){
            return BinarySearch(nums,target,0,nums.length-1);
        }
        //4,5,6,7,0,1,2
        else {
            if (nums[pivot]==target){
                return pivot;
            } else if (target>nums[0]) {
                return BinarySearch(nums,target,0,pivot-1);
            }
            return BinarySearch(nums,target,pivot+1,nums.length-1);
        }
    }
}
