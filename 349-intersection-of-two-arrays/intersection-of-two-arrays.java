class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> hs = new HashSet<>();
        HashSet<Integer> rs = new HashSet<>();
        for(int i=0;i<nums1.length;i++)
        {
            hs.add(nums1[i]);
        }
        for(int i=0;i<nums2.length;i++)
        {
            if(hs.contains(nums2[i]))
            {
                rs.add(nums2[i]);
            }
        }
        int arr[]=new int[rs.size()];
        int i=0;
        for(int it:rs)
        {
            arr[i++]=it;
        }
        return arr;
    }
}