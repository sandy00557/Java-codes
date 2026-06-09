/*
Find Missing Number
Question
1 2 3 5

Missing:
4
*/

// public class find_missing_number10 {
//     public static void main(String[] args) {
//         int[] arr = {1, 2, 4, 5, 6};
//         int n = arr.length + 1; // Since one number is missing
//         int totalSum = n * (n + 1) / 2; // Sum of first n natural numbers
//         int arraySum = 0;

//         for (int num : arr) {
//             arraySum += num;
//         }

//         int missingNumber = totalSum - arraySum;
//         System.out.println("The missing number is: " + missingNumber);
//     }
// }



public class find_missing_number10 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5, 6};
        int n=arr.length+1;

        int totalSum=n*(n+1)/2;

        int arraySum=0;
        for(int num:arr){
            arraySum+=num;
        }
        

        int missingNumber=totalSum-arraySum;

        System.out.println("The missing number is: "+missingNumber);

    }
}