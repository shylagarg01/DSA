class Solution {
    public void fun(int index, int[] arr, int target, ArrayList<ArrayList<Integer>> ans, ArrayList<Integer> ds){
        if(target==0){
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int i=index; i<arr.length; i++){
            if(i>index && arr[i]==arr[i-1]){
                continue;
                
            }
            if(arr[i]>target){
                break;
            }
            ds.add(arr[i]);
            fun(i+1, arr, target-arr[i], ans, ds);
            ds.remove(ds.size()-1);
        }
    }
    public ArrayList<ArrayList<Integer>> uniqueCombinations(int[] arr, int target) {
        // code here
        Arrays.sort(arr);
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        fun(0, arr, target, ans, new ArrayList<>());
        return ans;
        
    }
}
