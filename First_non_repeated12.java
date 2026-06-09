public class First_non_repeated12 {
    public static void main(String[] args) {
        String str = "swiss";
        HashMap<Character, Integer> map=new LinkedHashMap<>();//using linkedhashmap bcoz it follows insertion order

        for(char ch:str.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        for(Character ch:map.keySet()){
            if(map.get(ch)==1){
                System.out.println("First non-repeated Character:"+ch);
                break;
            }
        }
    }
}