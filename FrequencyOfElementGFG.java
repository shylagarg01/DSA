class Solution {
    int findFrequency(int arr[], int x) {
        // code here
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int a:arr){
            map.put(a, map.getOrDefault(a,0) + 1);
        }
        return map.getOrDefault(x,0);
        
    }
}
