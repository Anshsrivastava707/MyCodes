class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> curr=new ArrayList<>();

        backtrack(0,nums,curr,ans);
        return ans;
    }
    void backtrack(int index,int[]nums, List<Integer> curr, List<List<Integer>> ans){
        if(index==nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }

        curr.add(nums[index]);
        backtrack(index+1,nums,curr,ans);

        curr.remove(curr.size()-1);
        backtrack(index+1,nums,curr,ans);
    }
}