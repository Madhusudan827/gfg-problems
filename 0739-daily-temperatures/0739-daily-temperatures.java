class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        
        int arr[]=new int[temperatures.length];
        Stack<Integer> s=new Stack<>();
        arr[temperatures.length-1]=0;
        s.push(temperatures.length-1);
      for(int i=temperatures.length-2;i>=0;i--){
           int ele=temperatures[i];
        while(!s.isEmpty() && temperatures[s.peek()]<=ele){
            s.pop();
        }
        if(s.isEmpty()){
            s.push(i);
            arr[i]=0;
        }else{
            arr[i]=s.peek()-i;
            s.push(i);
           
        }
      }
        return arr;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna