import java.util.*;
class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        ArrayList<Integer> ar=new ArrayList();
        ArrayList<Integer> ar2=new ArrayList();
        for(int i=0; i<nums2.length; i++)
        {
            ar.add(nums2[i]);
        }
        for(int i=0; i<nums1.length; i++)
        {
            if(ar.contains(nums1[i]))
            {
                ar2.add(nums1[i]);
                ar.remove(Integer.valueOf(nums1[i]));
            }
        }
        int [] arr=new int[ar2.size()];
        for(int i =0; i<ar2.size();i++)
        {
            arr[i]=ar2.get(i);
        }
        return arr;
    }
}