class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxOnes=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
              if(nums[i]==0){
                maxOnes=Math.max(count,maxOnes);
                count=0;
            }
            if(nums[i]==1){
                count++;
            }
           

        }
            return maxOnes=Math.max(count,maxOnes);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna