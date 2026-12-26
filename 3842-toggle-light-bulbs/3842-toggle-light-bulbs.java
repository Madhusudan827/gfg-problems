class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> map=new HashMap<>();
        ArrayList<Integer> res=new ArrayList<>();
        for(Integer bulb:bulbs){
           map.put(bulb,map.getOrDefault(bulb,0)+1);
        }
        Iterator<Integer> i=map.keySet().iterator();
        while(i.hasNext()){
               int temp=i.next();
               if(map.get(temp)%2==1){
                res.add(temp);
               }
        }
        Collections.sort(res);
        return res;
         
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna