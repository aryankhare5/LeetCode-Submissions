class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();

        Set<Integer> s1 = new HashSet<>();
        Set<Integer> s2 = new HashSet<>();

        for(int x : nums1){
            s1.add(x);
        }

        for(int y : nums2){
            s2.add(y);
        }

        for(int i : s1){
            if(!s2.contains(i)){
                list1.add(i);
            }
        }

        for(int j : s2){
            if(!s1.contains(j)){
                list2.add(j);
            }
        }

        ans.add(list1);
        ans.add(list2);

        return ans;
    }
}