// Problem: Second Largest
// Platform: GeeksforGeeks
// Language: Javaimport java.util.*;

class Second_Largest {

    // Function to find the second largest element in the array
    public int getSecondLargest(int[] arr) {
        // code here
        int fm = -1;
        int sm = -1;
        for(int num : arr){
            
            // Update first and second maximum
            if(num > fm){
                sm = fm;
                fm = num;
            }

            // Update second maximum if num is between first and second
            else if(num>sm && num!=fm){
                sm = num;
            }
        }
        return sm;
    }
}