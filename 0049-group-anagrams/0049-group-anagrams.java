class Solution {
    public List<List<String>> groupAnagrams(String[] s) {
        HashMap<String, List<String>> map = new HashMap<>();
        
        for(int i=0; i<s.length; i++){
            char[] ch = s[i].toCharArray();
            Arrays.sort(ch);

            String key = new String(ch);

            if(map.containsKey(key)){
                map.get(key).add(s[i]);
            }else{
                ArrayList<String> list = new ArrayList<>();
                list.add(s[i]);
                map.put(key, list);
            }
        }

        return new ArrayList<>(map.values());
    }
}