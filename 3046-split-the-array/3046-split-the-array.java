class Solution {
    public boolean isPossibleToSplit(int[] arr) {
        HashMap<Integer, Integer> m1 = new HashMap<>();
        HashMap<Integer, Integer> m2 = new HashMap<>();
        int n = arr.length;

        for(int i=0; i<n; i++){
            if(!m1.containsKey(arr[i])){
                m1.put(arr[i], 1);
            }else{
                if(!m2.containsKey(arr[i])){
                    m2.put(arr[i], 1);
                }else{
                    return false;
                }
                
            }
        }

        return (m1.size() + m2.size()) == arr.length;

    }
}