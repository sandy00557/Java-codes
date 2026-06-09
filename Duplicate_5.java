//Find Duplicate characters in a string
// public class Duplicate_5{
//     public static void main(String[] args) {
//         String str = "hello world";
//         HashSet<Character> set=new HashSet<>();
//         System.out.println("Duplicate characters in the string:");
//         for(char ch: str.toCharArray()){
//             if(set.contains(ch)){
//                 System.out.println(ch);
//             }
//             else{
//                 set.add(ch);
//             }
//         }
//     }
// }



public class Duplicate_5{
    public static void main(String[] args){
        String str="hello world";
        HashSet<Character> set=new HashSet<>();
        HashSet<Character> duplicates=new HashSet<>();
        
        
        for(char ch:str.toCharArray()){
            if(set.contains(ch)){
                duplicates.add(ch);
            }
            else{
                set.add(ch);
            }
        }




        System.out.println("Duplicate characters in the string:");
        System.out.println(duplicates);

    }
}