class Solution {
    public boolean wordPattern(String p, String s) {
        Map<Character, String> m1 = new HashMap<>();
        Map<String, Character> m2 = new HashMap<>();

        String[] w = s.split(" ");

        if(p.length() != w.length) return false;

        for(int i=0; i<p.length(); i++){
            char a = p.charAt(i);
            String b = w[i];

            if(m1.containsKey(a) && !m1.get(a).equals(b)) return false;
            if(m2.containsKey(b) && !m2.get(b).equals(a)) return false;

            m1.put(a,b);
            m2.put(b,a);
        }

        return true;
    }
}