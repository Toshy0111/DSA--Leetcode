class Solution {

    public int[] arrayChange(int[] arr, int[][] operations) {

      Map <Integer, Integer> mp = new HashMap<>();

     for(int i=0; i<arr.length; i++){
        mp.put(arr[i], i);
     }

      for(int i=0; i<operations.length; i++){
        int x = operations[i][0];
        int y = operations[i][1];
        int idx = mp.get(x);
       if(mp.containsKey(x)){
        arr[idx] = y;
        mp.remove(x);
        mp.put(y, idx);
       }
      }
       return arr;
    }
}