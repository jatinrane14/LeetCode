class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        int j =1;
        StringBuilder res = new StringBuilder();
        for(int i =0;i<n;i+=2){
            char ithLetter = s.charAt(i);
            // char jthNum = Integer.parseInt(s.charAt(j));
            res.append(ithLetter);
            if(j<n){
                int jthNum = Integer.parseInt(String.valueOf(s.charAt(j)));
                res.append((char)(ithLetter+jthNum));
            }
            j+=2;
        }
        return res.toString();
    }
}