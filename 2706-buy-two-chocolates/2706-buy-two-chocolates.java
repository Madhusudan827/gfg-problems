class Solution {
    public int buyChoco(int[] prices, int money) {
        int pocket=money;
        boolean firstChoco=false;
          boolean secondChoco=false;
          Arrays.sort(prices);
          for(int i=0;i<prices.length;i++){
              if(secondChoco && firstChoco){
                   return pocket;
                }
           
               if(pocket>=prices[i]){
                   if(!firstChoco){
                      firstChoco=true;
                   }else if(!secondChoco){
                       secondChoco=true;
                   }
                   pocket=pocket-prices[i];
               }
                
          }
           if(secondChoco && firstChoco){
                   return pocket;
                }
          
          return money;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna