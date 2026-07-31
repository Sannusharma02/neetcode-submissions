class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i<nums.length; i++){
            int remaining = target - nums[i];
            if(map.containsKey(remaining)) {
                return new int[]{map.get(remaining), i};
            } else {
                map.put(nums[i],i);
            }
        }
        return new int[]{0,0};
    }
}

// class Solution {
//     public int[] twoSum(int[] nums, int target) {
//         int n = nums.length;
//         for(int i = 0; i < n; i++){
//             for(int j = 0; j < n; j++){
//             if(i==j) continue;
//             if(nums[i] + nums[j] == target ){
//                 return new int[]{i,j};
//             }
//         }
//         }
//             return new int[]{};
//     }
// }
