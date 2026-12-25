class Solution {
    public int maxScore(int[] cardPoints, int k) {
        if(cardPoints.length == 1) return cardPoints[0];
        int max = 0;
        int maxCardPoint = 0;
        for(int i =0;i<k;i++){
            maxCardPoint+=cardPoints[i];
        }
        max = maxCardPoint;
        int right = cardPoints.length-1;
        for(int i = k-1;i>=0;i--,right--){
            maxCardPoint-=cardPoints[i];
            maxCardPoint+=cardPoints[right];
            max  = Math.max(maxCardPoint,max);
        }
        return max;
    }
}