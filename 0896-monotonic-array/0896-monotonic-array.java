class Solution {
    public boolean isMonotonic(int[] arr) {
        int n = arr.length;

        boolean mi = true;
        for(int i = 0; i < n-1; i++) {
            if(arr[i] > arr[i+1]) {
                mi = false;
                break;
            }
        }

        boolean md = true;
        for(int i = 0; i < n-1; i++) {
            if(arr[i] < arr[i+1]) {
                md = false;
                break;
            }
        }

        return (mi || md);
    }
}