class Solution {
    public int[] findErrorNums(int[] nums) {
       HashMap <Integer,Integer> map=new HashMap<>();
       int duplicate = -1;
       int missing=-1;
       for(int i=0;i<nums.length;i++){
        map.put(nums[i],map.getOrDefault(nums[i],0)+1);
       }
        for(int i=1;i<=nums.length;i++){
            int freq=map.getOrDefault(i,0);
            if(freq==2)
            duplicate=i;

            if(freq==0)
            missing=i;

    }
    return new int[]{duplicate,missing};

}}