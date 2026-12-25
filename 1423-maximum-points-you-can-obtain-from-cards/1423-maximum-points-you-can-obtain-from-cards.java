class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int max = 0;
        int maxCardPoint = 0;
        int pointer = k-1;
        int leftSum = 0;
        for(int i =0;i<k;i++){
            maxCardPoint+=cardPoints[i];
            leftSum+=cardPoints[i];
            max = Math.max(leftSum,max);
        }
        int right = cardPoints.length-1;
        for(int i = k-1;i>=0;i--,right--){
            maxCardPoint-=cardPoints[i];
            maxCardPoint+=cardPoints[right];
            max  = Math.max(maxCardPoint,max);
        }
        return max;
    }
}