class Solution {
    void printGfg(int n) {
        // code here
        if(n==0){
            return;
        }
        System.out.print("GFG" + " ");
        printGfg(n-1);
    }
}
