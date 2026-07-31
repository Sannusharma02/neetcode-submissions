class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<List<Integer>>();
        List<Integer> combination = new ArrayList<>();

        backTrack(target, res, combination, 0, nums);
        return res;    
    }

    public void backTrack(int target, List<List<Integer>> res, 
                        List<Integer> combination, int start,
                        int[] nums) {
        if(target == 0){
            res.add(new ArrayList<Integer>(combination));
        }                    
        else if(target < 0){
            return;
        }

        for(int i = start; i < nums.length; i++){
            combination.add(nums[i]);
            backTrack(target-nums[i], res, combination, i, nums);
            combination.remove(combination.size()-1);
        }
                        }

}
