class Solution {
    public String reverseVowels(String s) {
        StringBuilder res= new StringBuilder(s);
        int left =0 ;
        String vowels = "aeiouAEIOU";
        int right = s.length()-1;
        while(left<right){
            while (left < right && vowels.indexOf(res.charAt(left)) == -1) {
                left++;
            }
            while (left < right && vowels.indexOf(res.charAt(right)) == -1) {
                right--;
            }
            char c  = res.charAt(left);
            res.setCharAt(left,res.charAt(right));
            res.setCharAt(right,c);
            left++;
            right--;
        }
        return res.toString();
    }
}