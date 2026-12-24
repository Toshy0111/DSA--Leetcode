class Solution {
    public int bulbSwitch(int n) {

        int count = 0;

        for(int i = 1; i * i <= n; i++){
            count++;
        }

        return count;

    //   boolean[] arr = new boolean[n+1];
    //   Arrays.fill(arr, false);

    //   for(int i=1; i<=n; i++){
    //     for(int j=i; j<=n; j+=i){
    //        arr[j] = !arr[j];
    //     }
    //   }

    //   int count = 0;
    //   for(int i=1; i<=n; i++){
    //     if(arr[i]) count++;
    //   }

    //   return count;
    }
}