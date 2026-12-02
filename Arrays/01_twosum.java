//. Leetcode :     https://leetcode.com/problems/two-sum/description/ 

class Solution {
    public int[] twoSum(int[] nums, int target) {
//Approch-1

        // time complexcity is O(n2) but question is saying T.C should less than O(n2)


        // for(int i=0;i<nums.length;i++){
        //     for(int j=i+1;j<nums.length;j++){
        //     if(nums[i]+nums[j]==target){
        //         return new int []{i,j};
        //     }
        //     }
        // }
        // return new int[]{-1,-1};

//Approch-2

    //   using two pointer approach


    // Arrays.sort(nums);
        // int i=0;
        // int j=nums.length-1;

        // while(i<j){
        //     int sum=nums[i]+nums[j];
        //     if(sum==target){
        //         return new int[]{i,j};
        //     }
        //      if(sum>target){
        //          j--;
        //     }
        //     else{
              
        //          i++;
        //     }

        // }
        // return new int []{-1,-1};


//Approch-3
        
        Map<Integer, Integer> numMap = new HashMap<>();
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            int needednum = target - nums[i];
            if (numMap.containsKey(needednum)) {
                return new int[]{numMap.get(needednum), i};
            }
            numMap.put(nums[i], i);
        }

        return new int[]{}; // Not reachable
        


    }
}