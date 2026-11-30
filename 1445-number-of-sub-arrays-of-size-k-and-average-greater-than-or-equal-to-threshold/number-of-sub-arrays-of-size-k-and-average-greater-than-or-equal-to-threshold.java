class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int count=0,currsum=0;
        int n=arr.length;
        for(int i=0;i<k;i++){
           currsum+=arr[i];
        }
           if((currsum/k)>=threshold){
            count++;
           }

        
        for(int i=k;i<n;i++){
            currsum+=arr[i];
            currsum-=arr[i-k];
            if((currsum/k)>=threshold){
                count++;
            }
        }
        return count;
    }
}