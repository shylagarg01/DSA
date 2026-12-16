class Solution {
    public void fun(int[] arr, boolean[] freq, List<List<Integer>> ans, List<Integer> ds){
        if(ds.size()==arr.length){
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int i=0; i<arr.length; i++){
            if(!freq[i]){
                ds.add(arr[i]);
                freq[i] = true;
                fun(arr, freq, ans, ds);
                ds.remove(ds.size()-1);
                freq[i] = false;
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        boolean[] freq = new boolean[nums.length];
        fun(nums, freq, ans, new ArrayList<>());
        return ans;   
    }
}
