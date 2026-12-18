class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        ArrayList<Integer> al=new ArrayList<>();
        PriorityQueue <int []> pq=new PriorityQueue<>((a,b)->(b[0]-a[0]));
        for(int i=0;i<k;i++){
           pq.add(new int[]{nums[i],i});
        }
       al.add(pq.peek()[0]);
        
       for(int i=k;i<nums.length;i++){
        pq.add(new int[]{nums[i],i});
          while(!pq.isEmpty() &&pq.peek()[1]<=i-k){
            
            pq.poll();
          }
          if(!pq.isEmpty())
          al.add(pq.peek()[0]);
       }
       int a[]=new int[al.size()];
       for(int i=0;i<al.size();i++){
        a[i]=al.get(i);
       }
       return a;
      

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna