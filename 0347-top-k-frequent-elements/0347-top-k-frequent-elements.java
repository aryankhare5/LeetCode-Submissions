class Solution {
    class Pair implements Comparable<Pair>{
        int ele, freq;

        Pair(int ele, int freq){
            this.ele = ele;
            this.freq = freq;
        }

        public int compareTo(Pair that){
            return this.freq - that.freq;
        }
    }

    public int[] topKFrequent(int[] arr, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int x : arr){
            map.put(x, map.getOrDefault(x, 0) +1);
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>();

        for(int key : map.keySet()){
            pq.offer(new Pair(key, map.get(key)));
            if(pq.size() > k){
                pq.poll();
            }
        }

        int[] ans = new int[pq.size()];
        for(int i=0; i<k; i++){
            Pair obj = pq.poll();
            ans[i] = obj.ele;
        }

        return ans;
    }
}