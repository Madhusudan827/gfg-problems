class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String word="";
        for(int i=0;i<words.length;i++){
            String temp=word+words[i];
            if(temp.length()<=s.length())
                   word+=words[i];
            else
               break;
           
        }
        if(word.equals(s))
        return true;
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna