class Solution {
    public int findDuplicate(int[] nums) {
        Arrays.sort(nums);
        for(int i = 0; i < nums.length; i++){
            int j = i + 1;
            if(nums[i] == nums[j]){
                return nums[i];
            } else j ++;
        }
        return -1;
    }
}