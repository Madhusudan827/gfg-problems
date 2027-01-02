class Solution {
    public int secondHighest(String s) {
        int Fmax=Integer.MIN_VALUE;
         int Smax=Integer.MIN_VALUE;
        for(int i=0;i<s.length();i++){
               if(Character.isDigit(s.charAt(i))){
                   int num=s.charAt(i)-'0';
                   if(Fmax<num){
                     Smax=Fmax;
                     Fmax=num;
                   }else if(Smax<num && Fmax!=num){
                    Smax=num;
                   }
               }
        }
        if(Fmax==Smax || Smax==Integer.MIN_VALUE){
            return -1;
        }
        return Smax;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna