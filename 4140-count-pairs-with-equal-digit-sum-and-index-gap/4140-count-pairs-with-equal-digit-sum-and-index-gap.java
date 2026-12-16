class Solution {
    public long countPairs(int[] nums, int d) {
        int[] digSum = new int[nums.length];
        int length = nums.length;
        for(int i=0;i<nums.length;i++){
            digSum[i] = sumOfDigits(nums[i]);
        }
        long count=0;
        int[] seenCountByDigitSum = new int[91];
        for (int rightIndex = d; rightIndex < length; rightIndex++) {
            int leftIndex = rightIndex - d;
            seenCountByDigitSum[digSum[leftIndex]]++;
            count += seenCountByDigitSum[digSum[rightIndex]];
        }
        return count;
    }
    public int sumOfDigits(int num){
        int sum = 0;
        while(num>0){
            sum+=num%10;
            num/=10;
        }
        return sum;
    }
}