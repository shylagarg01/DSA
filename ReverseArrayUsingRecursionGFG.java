class Solution {
    public void reverse(int i, int n, int arr[]){
        if(i>=n/2){
            return;
        }
        int temp = arr[i];
        arr[i] = arr[n-i-1];
        arr[n-i-1] = temp;
        reverse(i+1, n, arr);
    }
    public void reverseArray(int arr[]) {
        // code here
        reverse(0, arr.length, arr);
        
    }
}
