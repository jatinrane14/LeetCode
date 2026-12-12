class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res= new ArrayList<>();
        for(int i =0;i<bulbs.size();i++){
            if(res.contains(bulbs.get(i))){
                res.remove(res.remove(bulbs.get(i)));
            }else{
                res.add(bulbs.get(i));
            }
        }

        Collections.sort(res);
        return res;
    }
}