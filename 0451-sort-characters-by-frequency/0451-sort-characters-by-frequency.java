class Solution {
    class Pair implements Comparable<Pair>{
        char ch;
        int f;
        Pair(char ch, int f){
            this.ch = ch;
            this.f = f;
        }
        public int compareTo(Pair that){
            return that.f - this.f;
        }
    }

    public String frequencySort(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(char c : s.toCharArray()){
            map.put(c, map.getOrDefault(c, 0)+1);
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>();
        
        for(char c: map.keySet()){
            pq.offer(new Pair(c, map.get(c)));
        }

        StringBuilder sb = new StringBuilder();

        while(!pq.isEmpty()){
            Pair obj = pq.poll();
            while(obj.f-- != 0){
                sb.append(obj.ch);
            }
        }

        return sb.toString();

    }
}