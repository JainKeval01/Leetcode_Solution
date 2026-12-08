class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double avg=Integer.MIN_VALUE;
        for(int i = 0 ; i <= nums.length-k;i++){
            int sum=0;
            int j=i;
            int it=0;
            while(it<k){
                sum+=nums[j];
                j++;
                it++;
            }
            if(avg<((sum)/(double)k)){
                avg = Math.max(avg, sum / (double) k);
            }

        }
        return avg;
    }
}