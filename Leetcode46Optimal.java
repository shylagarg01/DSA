class Solution {
    public void fun(int index, int[] arr, List<List<Integer>> ans){
        if(index == arr.length){
            List<Integer> ds = new ArrayList<>();
            for(int i:arr){
                ds.add(i);
            }
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int i=index; i<arr.length; i++){
            int temp1 = arr[index];
            arr[index] = arr[i];
            arr[i] = temp1;
            fun(index+1, arr, ans);
            int temp2 = arr[index];
            arr[index] = arr[i];
            arr[i] = temp2;
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        fun(0, nums, ans);
        return ans;
    }
}
