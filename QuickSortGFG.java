class Solution {
    public void quickSort(int[] arr, int low, int high) {
        // code here
        if(low>=high){
            return;
        }
        int p = partition(arr, low, high);
        quickSort(arr, low, p-1);
        quickSort(arr, p+1, high);
        
    }

    private int partition(int[] arr, int low, int high) {
        // code here
        int pivot = low;
        int i = low;
        int j = high;
        while(i<j){
            while(i<=high && arr[i]<=arr[pivot]){
                i++;
            }
            while(j>=low && arr[j]>arr[pivot]){
                j--;
            }
            if(i<j){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp2 = arr[pivot];
        arr[pivot] = arr[j];
        arr[j] = temp2;
        return j;
        
    }
}
