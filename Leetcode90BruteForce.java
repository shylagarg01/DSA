class Solution {
    public void fun(int i, int[] arr, Set<List<Integer>> ans, List<Integer> ds){
        if(i==arr.length){
            ans.add(new ArrayList<>(ds));
            return;
        }
        ds.add(arr[i]);
        fun(i+1, arr, ans, ds);
        ds.remove(ds.size()-1);
        fun(i+1, arr, ans, ds);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Set<List<Integer>> ans = new HashSet<>();
        Arrays.sort(nums);
        fun(0, nums, ans, new ArrayList<>());
        List<List<Integer>> list = new ArrayList<>();
        for(List<Integer> i:ans){
            list.add(i);
        }
        return list;
    }
}
