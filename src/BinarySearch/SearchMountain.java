package BinarySearch;

public class SearchMountain {

    static void main(String[] args) {

        int[] mountainArr = new int[]{0, 1, 2, 4, 2, 1};
        int target = 3;

        int ans = answer(mountainArr,target);
        System.out.println(ans);

    }

    static int answer (int[] arr, int target){
        int peak = peakElement(arr);
        int firstTry = search(arr,target,0,peak);

        if (firstTry!=-1){
           return firstTry;
        }
        return search(arr,target,peak+1,arr.length-1);

    }

    static int search(int[] arr, int target, int start, int end){

        boolean isAsc = arr[start]<arr[end];

        while(start<=end){
            int mid = start + (end-start)/2;

            if (arr[mid]==target){
                return mid;
            }

            if (isAsc){
              if (target>arr[mid]){
                  start = mid+1;
              }
              else {
                  end = mid - 1;
              }
            }else {
                if (target<arr[mid]){
                    start = mid+1;
                }
                else {
                    end=mid-1;
                }

            }
        }
        return -1;

    }

    static int peakElement(int[] arr){
        int startIndex=0;
        int end = arr.length-1;

        while (startIndex<end){
            int mid = startIndex + (end-startIndex)/2;

            if (arr[mid]>arr[mid+1]){
                //1,4,6,7,9,6,4,3,1
                end = mid;
            }
            else {
                startIndex = mid+1;
            }

        }
        return startIndex;
    }


}
