class Solution {
    public long subArrayRanges(int[] arr) {
        int n = arr.length;
        long res = 0;
        Stack<Integer> st = new Stack<>();

        for(int i=0; i<n; i++){
            st.push(i);
        }

        while(!st.empty()){
            int idx = st.pop();
            int min = arr[idx];
            int max = arr[idx];
            
        for(int i=idx; i<n; i++){
            min = Math.min(min, arr[i]);
            max = Math.max(max, arr[i]);
            long diff = max - min;
            res += diff;
        }
        }

     return res;
        
    }
}