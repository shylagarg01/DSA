class Solution {
    public void fun(int[] arr, List<List<Integer>> ans, boolean[] freq, List<Integer>ds){
        if(ds.size()==arr.length){
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int i=0; i<arr.length; i++){
            if(!freq[i]){
                ds.add(arr[i]);
                freq[i] = true;
                fun(arr, ans, freq, ds);
                ds.remove(ds.size()-1);
                freq[i] = false;
            }
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        boolean[] freq = new boolean[nums.length];
        fun(nums, ans, freq, new ArrayList<>());
        return ans;
    }
}
