class Solution {
    public int maxProduct(int[] nums) {
        if(nums.length == 0){
            return 0;
        }

        int min = nums[0]; //1
        int max = nums[0]; //1
        int result = max; //1

        for(int i=1; i<nums.length; i++) {
            int cur = nums[i]; //2
            int temp = Math.max(cur, Math.max(max*cur, min* cur)); // 2, 1*2, 1*2
            min = Math.min(cur, Math.min(max*cur, min*cur));
            max = temp;

            result = Math.max(result, max);
        }
    return result;
    }
}
