class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }
        for(int num:nums){
            if(!set.contains(reverse(num))){
                return num;
            }
        }
        return -1;
    }
    public int reverse(int n){
        int rev = 0;
        while(n>0){
            int dig = n%10;
            rev= rev*10+dig;
            n/=10;
        }
        return rev;
    }
}