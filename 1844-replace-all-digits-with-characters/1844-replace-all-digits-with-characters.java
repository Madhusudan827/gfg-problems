class Solution {
    public String replaceDigits(String s) {
        String str="";
        for(int i=0;i<s.length();i++){
            if(i%2!=0){
                int prev= s.charAt(i-1);
                int curr=s.charAt(i)-48;
            
                str+=(char)(prev+(char)curr);
            }else{
                str+=s.charAt(i);
            }
        }
        return str;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna