class Solution {
    public static void fun(int[] arr, boolean[] freq, ArrayList<ArrayList<Integer>> ans, ArrayList<Integer> ds){
        if(ds.size() == arr.length){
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
    public static ArrayList<ArrayList<Integer>> permuteDist(int[] arr) {
        // code here
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        boolean[] freq = new boolean[arr.length];
        fun(arr, freq, ans, new ArrayList<>());
        return ans;
    }
};
