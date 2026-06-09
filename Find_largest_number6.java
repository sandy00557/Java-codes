//Find largest element in an array 

// public class Find_largest_number6 {
//     public static void main(String[] args) {
//         int[] arr = {5, 2, 9, 1, 5, 6};
//         int largest = arr[0];
//         for (int i = 1; i < arr.length; i++) {
//             if (arr[i] > largest) {
//                 largest = arr[i];
//             }
//         }
//         System.out.println("Largest number in the array: " + largest);
//     }
// }


import java.util.Scanner;
public class Find_largest_number6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        int max=arr[0];

        for(int i=1;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("Largest number in the array: "+max);
        sc.close();

    
    }
}