/*
Why the before solution not efficient?
Because String is immutable.
Every concatenation creates a new object. 

Better approach is given below*/

public class Reverse_String_2{
    public static void main(String[] args){
        String str="Hello";
        StringBuilder rev=new StringBuilder();
        for(int i=str.length()-1;i>=0;i--){
            rev.append(str.charAt(i));
        }
        String reversedString = rev.toString();
        System.out.println(reversedString);
    }
}