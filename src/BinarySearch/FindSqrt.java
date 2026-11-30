package BinarySearch;

public class FindSqrt {

    static void main(String[] args) {
        int ans = mySqrt(64);
        System.out.println(ans);
    }

    public static int mySqrt(int x) {

        if (x<2){
            return x;
        }

        int left = 1;
        int right=x/2;
        int ans =1;

        while (left<=right){
            int mid = left + (right-left)/2;

            if (mid==x/mid){
                return mid;
            } else if (mid < x / mid) {
                ans = mid ;
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }
    return ans;
    }

}
