class Solution {
    public double findMedian(int[] arr) {
        // Code here.
        Arrays.sort(arr);
        if(arr.length%2!=0){
            return arr[arr.length/2];
        } else{
            double a = arr[(arr.length/2) -1];
            double b = arr[arr.length/2];
            return (a+b)/2;
        }
    }
}
