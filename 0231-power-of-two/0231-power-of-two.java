class Solution {
    private String convetToBase2(int n){
        StringBuilder res = new StringBuilder();
        while(n>0){
            int rem = n%2;
            res.append(String.valueOf(rem));
            n/=2;
        }
        return res.reverse().toString();
    }
    public boolean isPowerOfTwo(int n) {
        if(n<=0) return false;
        String binary = convetToBase2(n);
        int count = 0;
        for(int i =0;i<binary.length();i++){
            if(binary.charAt(i) == '1'){
                count++;
            }
        }
        if(count==1){
            return true;
        }
        return false;
    }
}