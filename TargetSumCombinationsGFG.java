class Solution {
    
    public void fun(int i, int[] arr, int target, ArrayList<ArrayList<Integer>> ans, ArrayList<Integer> ds){
        if(i==arr.length){
            if(target==0){
                ans.add(new ArrayList(ds));
            }
            return;
        }
        // Pick
        if(arr[i]<=target){
            ds.add(arr[i]);
            fun(i, arr, target-arr[i], ans, ds);
            ds.remove(ds.size()-1);
        }
        fun(i+1, arr, target, ans, ds);
    }
    
    public ArrayList<ArrayList<Integer>> targetSumComb(int[] arr, int target) {
        // code here
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        fun(0, arr, target, ans, new ArrayList<>());
        return ans;
    }
}
