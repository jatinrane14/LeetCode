class Solution {
    public long maxProduct(int[] nums) {
        int largestIndex = -1;
        int secondLargestIndex = -1;
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for(int i =0;i<nums.length;i++){
            if(Math.abs(nums[i]) >= largest){
                secondLargest = largest;
                largest = Math.abs(nums[i]);
                secondLargestIndex = largestIndex;
                largestIndex = i;
            }else if(secondLargest < Math.abs(nums[i])){
                secondLargest = Math.abs(nums[i]);
                secondLargestIndex = i;
            }
        }
        long res = (long)nums[largestIndex] * nums[secondLargestIndex];
        if(res> 0){
            res*=100000; 
        }else{
            res*=(-100000);
        }
        return res;
    }
}