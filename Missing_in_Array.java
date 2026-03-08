// Problem : Missing in array
// Platform: GeeksforGeeks
// Language: Java

import java.util.*;
class Missing_in_Array {

    // Function to find the missing number in array
    // Array contains numbers from 1 to n with one number missing

    int missingNum(int arr[]) {
        
        int n = arr.length + 1;

        // Expected sum of numbers from 1 to n
        long total = ((long)n*(n+1))/2;

        // Actual sum of elements in array
        long sum =0;
        for(int num : arr) sum+=num;
        
        // Missing number
        return (int)(total-sum) ;
    }
}