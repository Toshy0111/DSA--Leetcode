class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        char[] arr = s.toCharArray();

        for(int i=1; i<n; i++){
          if(i % 2 != 0){
           int num = arr[i] - '0';
           int ch = arr[i-1];
           arr[i] = (char)(num + ch);
          }
           else {
            continue;
           }
        }

        return new String(arr);
    }
}