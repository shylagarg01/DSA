class Solution {
    public void fun(int i, int[] arr, List<List<Integer>> ans, List<Integer> ds){
        if(i==arr.length){
            ans.add(new ArrayList<>(ds));
            return;
        }
        ds.add(arr[i]);
        fun(i+1, arr, ans, ds);
        ds.remove(ds.size()-1);
        fun(i+1, arr, ans, ds);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        fun(0, nums, ans, new ArrayList<>());
        return ans;
    }
}
