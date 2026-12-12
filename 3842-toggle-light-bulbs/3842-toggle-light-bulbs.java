class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // List<Integer> res= new ArrayList<>();
        // for(int i =0;i<bulbs.size();i++){
        //     if(res.contains(bulbs.get(i))){
        //         res.remove(res.remove(bulbs.get(i)));
        //     }else{
        //         res.add(bulbs.get(i));
        //     }
        // }

        // Collections.sort(res);
        // return res;
        List<Integer> res = new ArrayList<>();
        int[] freq = new int[100+1];
        for(int i =0;i<bulbs.size();i++){
            freq[bulbs.get(i)]++;
        }
        for(int i =1;i<=100;i++){
            if(freq[i]%2!=0){
                res.add(i);
            }
        }
        Collections.sort(res);
        return res;
    }
}