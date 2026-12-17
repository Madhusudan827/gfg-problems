class Solution {
    static List<Integer> firstNegInt(int arr[], int k) {
       ArrayList<Integer> al=new ArrayList<>();
       PriorityQueue<Integer> pq=new PriorityQueue<>();
       for(int i=0;i<k;i++){
           if(arr[i]<0){
               pq.add(i);
           }
       }
       if(!pq.isEmpty() && arr[pq.peek()]<0){
           al.add(arr[pq.peek()]);
       }
       if(pq.isEmpty()){
           al.add(0);
       }
       for(int i=k;i<arr.length;i++){
           if(pq.contains(i-k)){
               pq.remove(i-k);
           }
           if(arr[i]<0){
               pq.add(i);
           }
           if(pq.isEmpty()){
               al.add(0);
           }else{
               al.add(arr[pq.peek()]);
           }
           
       }
       return al;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna