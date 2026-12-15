class Solution {

    public void fun(int i, int k, int n, List<List<Integer>> ans, List<Integer> ds){
        if(i==10){
            if(n==0 && ds.size()==k){
                ans.add(new ArrayList<>(ds));
            }
            return;
        }
        // pick
        if(i<=n && ds.size()<k){
            ds.add(i);
            fun(i+1, k, n-i, ans, ds);
            ds.remove(ds.size()-1);
        }
        fun(i+1, k, n, ans, ds);


    }

    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        fun(1, k, n, ans, new ArrayList<>());
        return ans;
    }
}
