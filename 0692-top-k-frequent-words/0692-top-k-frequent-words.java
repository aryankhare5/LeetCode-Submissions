class Solution {
    class Pair implements Comparable<Pair>{
        String word;
        int f;

        Pair(String word, int f){
            this.word = word;
            this.f = f;
        }

        public int compareTo(Pair that){
            if(this.f == that.f){
                return that.word.compareTo(this.word);
            }
            return this.f - that.f;
        }
    }
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        for(String s : words){
            map.put(s, map.getOrDefault(s, 0) +1);
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>();
        for(String key : map.keySet()){
            pq.offer(new Pair(key, map.get(key)));
            if(pq.size() > k){
                pq.poll();
            }
        }

        List<String> l = new ArrayList<>();
        String[] ans = new String[k];

        for(int i = k-1; i >= 0; i--){
            Pair obj = pq.poll();
            ans[i] = obj.word;
        }

        for(int i=0; i<ans.length; i++){
            l.add(ans[i]);
        }

        return l;
    }
}