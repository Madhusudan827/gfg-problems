class Solution {
    public int findCenter(int[][] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            map.put(nums[i][0],map.getOrDefault(nums[i][0],0)+1);
            map.put(nums[i][1],map.getOrDefault(nums[i][1],0)+1);
        }
        System.out.println(map);
       Set<Integer> keys=map.keySet();
        for(Integer key:keys){
            if(map.get(key)>=nums.length)
            return key;
        }
        return 0;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna