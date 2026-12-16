class Solution {
    public int[] decimalRepresentation(int n) {
        ArrayList<Integer> ls = new ArrayList<>();
        int temp = n;
        int tens = 1;
        while(temp>0){
            int ld = temp%10;
            temp/=10;
            if(ld==0) {
                tens*=10;
                continue;
            };
            ls.add(ld*tens);
            tens*=10;
        }
        int size = ls.size();
        int[] res = new int[size];
        int i =size-1;
        for(Integer elem : ls){
            res[i--] = elem;
        }
        return res;
    }
}