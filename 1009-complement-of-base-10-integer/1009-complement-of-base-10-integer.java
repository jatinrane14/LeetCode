class Solution {
    private String convertToBase2(int n){
        StringBuilder binary = new StringBuilder();
        while(n>0){
            int rem = n%2;
            n/=2;
            binary.append(rem);
        }
        return binary.reverse().toString();
    }
    private int binaryToBase10(String s){
        int decimal = 0;
        int power = 0;
        for(int i =s.length()-1;i>=0;i--){
            if(s.charAt(i) == '1'){
                decimal+=(1*Math.pow(2,power));
            }
            power++;
        }
        return decimal;
    }
    public int bitwiseComplement(int n) {
        if(n==0){
            return 1;
        }
        StringBuilder binary = new StringBuilder(convertToBase2(n));
         for (int i = 0; i < binary.length(); i++) {
            binary.setCharAt(i, binary.charAt(i) == '1' ? '0' : '1');
        }
        int res = binaryToBase10(binary.toString());
        return res;
    }
}