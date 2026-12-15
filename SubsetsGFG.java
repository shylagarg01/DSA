class Solution {
    public void fun(int i, int[] arr, ArrayList<ArrayList<Integer>> ans, ArrayList<Integer> ds){
        if(i==arr.length){
            ans.add(new ArrayList<>(ds));
            return;
        }
        ds.add(arr[i]);
        fun(i+1, arr, ans, ds);
        ds.remove(ds.size()-1);
        fun(i+1, arr, ans, ds);
    }
    public ArrayList<ArrayList<Integer>> subsets(int arr[]) {
        // code here
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        fun(0, arr, ans, new ArrayList<>());
        return ans;
    }
}
