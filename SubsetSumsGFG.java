class Solution {
    public void fun(int i, int[] arr, ArrayList<Integer> ans, int sum){
        if(i==arr.length){
            ans.add(sum);
            return;
        }
        fun(i+1, arr, ans, sum+arr[i]);
        fun(i+1, arr, ans, sum);
    }
    public ArrayList<Integer> subsetSums(int[] arr) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();
        fun(0, arr, ans, 0);
        Collections.sort(ans);
        return ans;
    }
}
