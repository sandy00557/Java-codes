/*
Count occurrence of each character.

Input:
hello

Output:
h=1
e=1
l=2
o=1
*/
public class Count_Occurence_4 {
    public static void main(String[] args) {
        String str = "hello world";
        HashMap<Character,Integer> map=new HashMap<>();
        for(char ch: str.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        System.out.println(map);


    }
}

/*
Why is HashMap Effective?
Suppose you don't use HashMap.
For every character, you must search whether it already exists.

Example:
hello

To find count of 'l':
Check h
Check e
Check l

Many comparisons are needed.

With HashMap
When you do:
map.get('l');

HashMap directly jumps to the value.
l -> 2
No need to search every element one by one.

Average Time Complexity:
get() = O(1)
put() = O(1)

Meaning:
Very fast

*/