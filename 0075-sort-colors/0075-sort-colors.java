class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;
        int low = 0, mid =0, high = n-1;
        while(mid <= high){
            if(nums[mid] == 0){
                nums[mid] =  nums[low];
                nums[low] = 0 ;
                low++;
                mid++;
            } else if(nums[mid] == 1){
                mid++;
            } else{
                nums[mid] = nums[high];
                nums[high] = 2;
                high--;
            }
        }
        // int z = 0;
        // int o = 0;
        // int t = 0;
        // for (int num : nums) {
        //     if (num == 0) {
        //         z++;
        //     } else if (num == 1) {
        //         o++;
        //     } else {
        //         t++;
        //     }
        // }
        // int i = 0;
        // while(z > 0){
        //     nums[i] = 0;
        //     i++;
        //     z--;
        // }
        //  while(o > 0){
        //     nums[i] = 1;
        //     i++;
        //     o--;
        // }
        //  while(t > 0){
        //     nums[i] = 2;
        //     i++;
        //     t--;
        // }
    }
}