
class Solution {
    public int firstMissingPositive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int a:nums){
            if(a > 0) set.add(a);
        }
        int mis = 1;
        while(mis <= nums.length){
            if(!set.contains(mis)){
                return mis;
            }
            mis++;
        }
        return nums.length+1;
    }
}