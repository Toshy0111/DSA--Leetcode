class Solution {
    public int longestSubarray(int[] arr) {
        
        int n = arr.length;
        if(n == 1) return 1;
        int[] pref = new int[n];
        int[] suff = new int[n];

        pref[0] = 1;
        suff[n-1] = 1;

        int maxp = 1;
        int maxs = 1;
        
        int lp = 1;
        for(int i=1; i<n; i++){
            if(arr[i-1] <= arr[i]){
                lp++;
            } 
            else {
                lp = 1;
            } 
            pref[i] = lp;
            if(maxp < lp) maxp = lp;  
        }

        int ls = 1;
        for(int i=n-2; i>=0; i--){
            if(arr[i+1] >= arr[i]){
                ls++;
            }
            else {
                ls = 1;
            }
            suff[i] = ls;
            if(maxs < ls) maxs = ls;
        }
    int max = Math.max(maxp, maxs);

    for(int i=0; i<n; i++){
       int left = (i>0) ? pref[i-1] : 0;
       int right =  (i<n-1) ? suff[i+1] : 0;

       if(i>0 && i<n-1 &&arr[i-1] <= arr[i+1]){
        max = Math.max(max, left + right +1);
       }
       else{
        max = Math.max(max, Math.max(left+1, right+1));
       }
    }

      return Math.min(n, max);
      
    }
}