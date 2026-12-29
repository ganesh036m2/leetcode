class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;

        int[] res = new int[n];

        int maxTemp = temperatures[n-1];
        for(int i=n-2;i>=0;i--){
            int curr = temperatures[i];
            if(curr >= maxTemp){
                maxTemp = curr;
                continue;
            }

            int days = 1;
            while( temperatures[i+days] <= curr){
                days += res[i+days];
            }
            res[i] = days;
        }

        return res;
    }
}
