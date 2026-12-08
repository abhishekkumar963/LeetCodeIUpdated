class Solution {
    public int minimumAverageDifference(int[] nums) {
        int arrayLength = nums.length;
      
        long prefixSum = 0;
        long suffixSum = 0;
      
        for (int num : nums) {
            suffixSum += num;
        }
      
        int resultIndex = 0;
        long minimumDifference = Long.MAX_VALUE;
      
        for (int i = 0; i < arrayLength; ++i) {
            prefixSum += nums[i];
            suffixSum -= nums[i];
          
            long leftAverage = prefixSum / (i + 1);
          
            long rightAverage = (arrayLength - i - 1 == 0) ? 0 : suffixSum / (arrayLength - i - 1);
          
            long currentDifference = Math.abs(leftAverage - rightAverage);
          
            if (currentDifference < minimumDifference) {
                resultIndex = i;
                minimumDifference = currentDifference;
            }
        }
      
        return resultIndex;
    }
}
