class Solution {
    public int lastStoneWeight(int[] arr) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0; i<arr.length; i++){
            pq.offer(arr[i]);
        }

        while(pq.size() > 1){
            int f = pq.poll();
            int s = pq.poll();
            int diff = Math.abs(f-s);
            if(diff != 0) pq.offer(diff);
        }

        if(pq.size() == 0) return 0;
        return pq.poll();
    }
}