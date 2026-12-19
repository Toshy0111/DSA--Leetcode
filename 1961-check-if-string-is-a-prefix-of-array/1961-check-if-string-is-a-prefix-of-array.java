class Solution {
    public boolean isPrefixString(String s, String[] arr) {
        int n = arr.length;
        boolean res = true;

        int k = 0;
        int sum = 0;

        for(int i=0; i<n; i++){
            String x = arr[i];
            sum += x. length();
            if(k == s.length()) break;
            
            for(int j=0; j<x.length(); j++){
                if(k<s.length() && s.charAt(k) == x.charAt(j)){
                    k++; 
                }
                else{
                    res = false;
                }
            }

        }

        if(sum < s.length()) return false;

        return res;

    }
}