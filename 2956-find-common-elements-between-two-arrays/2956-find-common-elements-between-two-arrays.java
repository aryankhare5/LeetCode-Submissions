class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;

        List<Integer> l1 = new ArrayList<>();
        List<Integer> l2 = new ArrayList<>();

        for(int x : nums1){
            l1.add(x);
        }
        for(int x : nums2){
            l2.add(x);
        }

        int c1=0;
        int c2=0;

        for(int a : l1){
            if(l2.contains(a)){
                c1++;
            }
        }
        for(int a : l2){
            if(l1.contains(a)){
                c2++;
            }
        }

        return new int[]{c1, c2};
    }
}