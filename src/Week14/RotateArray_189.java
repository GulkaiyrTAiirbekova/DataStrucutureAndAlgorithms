package Week14;

import static java.util.Collections.reverse;

public class RotateArray_189 {
    public void rotate (int[] nums, int k){
        int n = nums.length;

        //Rotating k =p * n + q items is equivalent
        //to rotating q just q times. q =k% n.
        //Hence, replace k with q, i.e. k = k% n.
        k = k % n ;

        //let nums = [1,2,3,4,5,6,7]
        //and k = 3

        //Reverse the whole array.
        //nums = [ ** 7,6,5,4,3,2,1**]
        reverse(nums, 0, nums.length -1);

        //Reverse the first k elements of the array.
        //nums = [**5,6,7**,4,3,2,1]
        reverse(nums, 0, k-1);

        //Reverse the rest of the array.
        //nums = [5,6,7,**1,2,3,4**]

        reverse(nums, k, nums.length -1);

        //Final result = [5,6,7,1,2,3,4] as intended
    }

    //Simple (sub-) array reversing algorithm .
    public void reverse(int [] nums, int start, int end){
        while (start < end){
            //swap(nums[start], nums[end]);
            int temp = nums[start];
            nums[start] =nums[end];
        }
    }
}
