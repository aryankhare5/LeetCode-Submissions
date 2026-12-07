class Solution {
    public int maxScore(int[] arr, int k) {
        int left = 0;
        int right = 0;
        int maxSum = 0;
        int j = arr.length -1;

        for(int i=0; i<k; i++){
            left += arr[i];
        }

        maxSum = left;

        for(int i= k-1; i>=0; i--){
            left -= arr[i];
            right += arr[j];
            maxSum = Math.max(maxSum, left+right);
            j--;
        }

        return maxSum;
    }
}