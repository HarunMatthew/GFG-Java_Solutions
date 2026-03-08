// Problem: Indexes of Subarray Sum
// Platform: GeeksforGeeks
// Language: Java


import java.util.ArrayList;
class Indexes_of_Subarray_Sum {

    // Function to find the first subarray whose sum equals target
    // Uses Sliding Window technique (works for positive integers)

    static ArrayList<Integer> subarraySum(int[] arr, int target) {
        
        ArrayList<Integer> lst = new ArrayList<>();
        int left = 0;
        int sum = 0;
        for(int right = 0;right < arr.length;right++){
            sum+=arr[right];
            
            // Shrink window if sum becomes greater than target
             while(target<sum ){
                sum-=arr[left];
                left++;
            }
            
            // If target sum is found
            if(target == sum){
                lst.add(left+1);  // 1-based indexing
                lst.add(right+1);
                return lst;
            }
           
        }

         // If no subarray found
        lst.add(-1);
        return lst;
    }
}