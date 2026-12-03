/*.  167. Two Sum II - Input Array Is Sorted

You are given a 1-indexed array of integers numbers that is already sorted in non-decreasing order.

Find two numbers such that they add up to a specific target number. Let these two numbers be numbers[index1] and numbers[index2] where 1 <= index1 < index2 <= numbers.length.

Return the indices of the two numbers index1 and index2 as an integer array [index1, index2] of length 2.

The tests are generated such that there is exactly one solution. You may not use the same element twice.

Your solution must use only constant extra space.

 

Example 1:

Input: numbers = [2,7,11,15], target = 9
Output: [1,2]
Explanation: The sum of 2 and 7 is 9. Therefore, index1 = 1, index2 = 2. We return [1, 2].

class Solution {
    public int[] twoSum(int[] nums, int target) {
       
    }
}


Me :Let me first make sure I understand the problem and what the question is actually asking before diving in.

The question says us to you have a num array and integer target my tesk is to add two such number their sum is equal to the target . And also question says us you have exactly one solution it means no such input where we add up and not found any target , and also not use same element twice  and return the element index that sum is equal to the target

Approach 1:

The first approach in my mind to check every possible pair in the array where I use two nested loop where outer loop picking index I and inner loop starting from I+1 index j
If nums[I]+nums[j]==target then I simply return that index I ,j  and I ensured I can not use same element twice  
And talking about the time complexity = is O(n^2) because I use two nested loop that iterates from first loop iterate from 0-n and another is o-n-1 ; if I calculate the overall time complexity is O(n2)
And I do not use any extra space then the space complexity is O(1);


Can I write this program

class Solution {
    public int[] twoSum(int[] nums, int target) {

     for(int i=0;i<nums.length-1;i++){
         for(int j=i+1;j<nums.length;j++){
            if(nums[i]+nums[j] ==target){
                return  new int []{i,j}l
               }
          }
        }
       return new int []{-1,-1};

       
    }
  
}
Approach 2:

Yes I can reduce the TC using two pointer , first I want to ask some questions this question is sorted / unsorted order  ,

It is sorted 

Ok then I think I can use two pointer approach to solve this problem	

My first pointer in the inthe index and another pointer is in last of the array element  then we check the sum is equal to the target or not if not the I check this sum is less than target
 Or greater than target if sum is less than target then I move the starting position  if more then I move ending position 

If any point of time starting and ending position is overlapping then I terminated  that loop
If you taking about time and space complexity  I use single for loop for the iteratiog this array 
Overall the TC is O(n) and we can use any extra space that why space >C is O(1)

*/
class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int start=0;
        int end=numbers.length-1;
        while(start<end){
            int sum=numbers[start]+numbers[end];
            if(sum==target){
                return new int[]{start+1,end+1};
            }
            else if(sum<target){
                start++;
            }
            else{
                end--;
            }
        }
        return new int []{-1,-1};
        
    }
}




























