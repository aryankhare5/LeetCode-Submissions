class Solution {
    public int[] transformArray(int[] arr) {
        int n = arr.length;
        for(int i=0; i<n ; i++){
            if(arr[i]%2 == 0){
                arr[i] = 0;
            }else{
                arr[i] =1;
            }
        }

        int j=n-1;

        for(int i=n-1; i>=0; i--){
            if(arr[i] != 0){
                swap(arr, i, j);
                j--;
            }
        }
        return arr;
    }

    public void swap(int arr[],int a,int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}