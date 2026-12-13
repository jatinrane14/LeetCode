class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
        Map<Integer,Integer> map = new HashMap<>();
        for(int i =0 ;i<n;i++){
            map.put(nums[i],i);
        }
        for(int i =0;i<m;i++){
            if(map.containsKey(operations[i][0])){
                int index = map.get(operations[i][0]);
                int key = nums[index];
                nums[index] = operations[i][1];
                map.put(nums[index],index);
                map.remove(key);
            }
        }
        return nums;
    }
}