//using third variable
// public class Swap_Two_numbers9 {
//     public static void main(String[] args) {
//         int a=5;
//         int b=10;

//         System.out.println("Before swapping: a = "+a+", b = "+b);

//         // Swapping using a temporary variable
//         int temp=a;
//         a=b;
//         b=temp;

//         System.out.println("After swapping: a = "+a+", b = "+b);
//     }
// }


//without using third variable
public class Swap_Two_numbers9 {
    public static void main(String[] args) {
        int a=5;
        int b=10;

        System.out.println("Before swapping: a = "+a+", b = "+b);

        a=a+b; // a now becomes 15
        b=a-b; // b now becomes 5 (15-10)
        a=a-b; // a now becomes 10 (15-5)

        System.out.println("After swapping: a = "+a+", b = "+b);
    }
}

/*
Problem with this approach? Integer overflow possible. 
Safer: int temp = a; a = b; b = temp;
*/