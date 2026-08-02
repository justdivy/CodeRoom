//find the doublet in the Array whose sum is equal to the target value x.(Two Sum)
package Questions;

class Solution{
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        int[] ans = new int[2];

        for(int i=0; i<n; i++){
            for(int j=i; j<n; j++){
                if(nums[i] + nums[j] == target){
                    ans[0] = i;
                    ans[1] = j;
                    break;
                }
            }
        }
        return ans;
    }
}
