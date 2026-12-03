// using sort i solve this problem but the time complexity is O(nlogn) 
// and space complexity is O(1) but the question is saying T.C should less than O(nlogn) 
// and S.C should be O(1)


class Solution {
    public void sortColors(int[] nums) {
        // Arrays.sort(nums); 

        // they are number the colors is
        // red=0;
        // white=1;
        // blue=2;

// Approach-1:

// we iterrate this array and count each zeros , ones, each two and stored in the same array we just modify that same  array  according to this approach  T.C O(n) and s.c O(1)

// int r=0;
// int w=0;
// int b=0;
//         for(int i=0;i<nums.length;i++){
//             if(nums[i]==0){
//                 r++;
//             }
//             else if(nums[i]==1){
//                 w++;
//             }
//             else{
//                 b++;
//             }

//         }
//         for(int i=0;i<r;i++){
//             nums[i]=0;
            
//         }
//          for(int i=r;i<r+w;i++){
//             nums[i]=1;
            
//         }
//          for(int i= r+w;i<nums.length;i++){
//             nums[i]=2;
            
//         }
//Approach-2;

// i can solve this problem using three pointer approach this approach is also known as Duch National Flag 
// we just place threee pointer s ,m ,e pointers

int s=0;
int m=0;
int e=nums.length-1;
for(int i=0;i<nums.length;i++){
    if(nums[m]==0){
        int temp=nums[m];
        nums[m]=nums[s];
        nums[s]=temp;
        s++;
        m++;
    }
    else if(nums[m]==1){
        m++;
    }
    else{
        int temp=nums[m];
        nums[m]=nums[e];
        nums[e]=temp;
        e--;
    }
}



        
    }
}