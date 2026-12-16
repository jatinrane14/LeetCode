class Solution {
    public long removeZeros(long n) {
        long prev = 0 ;
        long curr = 0;
        int power = 0;
        while(n>0){
            long ld = n%10;
            n/=10;
            if(ld == 0) continue;
            curr  = ld *(long) Math.pow(10,power);
            prev = curr+prev;
            power++;
        }
        return prev;
    }
}