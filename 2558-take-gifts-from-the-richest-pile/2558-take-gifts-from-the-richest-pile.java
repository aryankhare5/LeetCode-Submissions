class Solution {
    public long pickGifts(int[] arr, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0; i<arr.length; i++){
            pq.offer(arr[i]);
        }

        for(int i=0; i<k; i++){
            int temp = pq.poll();
            temp = (int) Math.sqrt(temp);
            pq.offer(temp);
        }

        long ans =0;
        while(!pq.isEmpty()){
            ans+= pq.poll();
        }

        return ans;
    }
}