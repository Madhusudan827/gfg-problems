class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {


        while(x<70 && t>=fastRate && x<=100){
            x=x+1;
            t=t-fastRate;
        }

        while(x>=70 && t>=slowRate && x<=100){
            x=x+1;
            t=t-slowRate;
        }
        if(x>100){
            return 100;
        }
        return x;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna