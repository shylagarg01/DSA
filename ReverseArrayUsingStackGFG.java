class Solution {
    public void reverseArray(int[] arr) {
        // code here
        Stack<Integer> st = new Stack<>();
        for(int a:arr){
            st.push(a);
        }
        int i=0;
        while(!st.isEmpty()){
            arr[i] = st.pop();
            i++;
        }
    }
}
