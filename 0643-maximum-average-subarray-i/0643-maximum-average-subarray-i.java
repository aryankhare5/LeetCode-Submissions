class Solution {
    public double findMaxAverage(int[] arr, int k) {
        int n = arr.length;
        int sum = 0;

        for(int i=0; i<k; i++){
            sum+= arr[i];
        }

        int maxAvg = sum;
        int l =0;
        for(int j=k; j<n; j++){
            sum -= arr[l++];
            sum += arr[j];
            maxAvg = Math.max(maxAvg, sum);
        }

        return (double)maxAvg/k;
    }
}