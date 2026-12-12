class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> trace = new HashSet<>();
        for(int i =0;i<bulbs.size();i++){
            if(trace.contains(bulbs.get(i))){
                trace.remove(trace.remove(bulbs.get(i)));
            }else{
                trace.add(bulbs.get(i));
            }
        }
        List<Integer> res= new ArrayList<>();
        for(Integer elem : trace){
            res.add(elem);
        }
        Collections.sort(res);
        return res;
    }
}