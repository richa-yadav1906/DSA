// class Solution {
//     public void moveZeroes(int[] nums) {
//         for(int i=0;i<nums.length;i++){
//             for(int j=nums.length-1;j>0;j++){
//                 if((nums[i]==0 && nums[j]!=0)||(nums[i]!=0 && nums[j]==0)){
//                     int swap=nums[i];
//                     nums[i]=nums[j];
//                     nums[j]=nums[i];
//                 }
//             }
       
//         }
//         return nums;
//     }
// }

class Solution {
    public void moveZeroes(int[] nums) {
        int j = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;

                j++;
            }
        }
    }
}