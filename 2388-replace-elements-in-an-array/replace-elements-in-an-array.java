class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<nums.length;i++)
            hm.put(nums[i],i);
        for(int i[]: operations)
        {
            int ind=hm.get(i[0]);
            nums[ind]=i[1];
            hm.remove(i[0]);
            hm.put(i[1],ind);
        }
        return nums;
    }
}