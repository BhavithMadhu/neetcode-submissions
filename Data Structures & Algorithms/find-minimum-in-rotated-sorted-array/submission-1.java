class Solution {
    public int findMin(int[] nums) {
        int low = 0;
        int high = nums.length -1 ;
        int ans = nums[0];
        while(low<high){
            int diff = 1;
            int mid = (low+high)/2;
            if(nums[mid]>nums[high]){
                low = mid + 1;
            }
            else {
                ans = nums[mid];
                high = mid ;
            }
            
            

            
        }
        return nums[low];
    }
}
