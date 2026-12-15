class Solution {
    static boolean fun(int i, int[] arr, int target){
        if(target==0){
            return true;
        }
        if(i==arr.length){
            return false;
        }
        // pick
        if(arr[i]<=target){
            if(fun(i+1, arr, target-arr[i])){
                return true;
            }
        }
        // not pick
        return fun(i+1, arr, target);
    }
    static boolean isSubsetSum(int arr[], int sum) {
        // code here
        return fun(0, arr, sum);
    }
}
