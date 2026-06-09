public class Find_second_largest7 {
    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 5, 6};
        Set<Integer> set=new LinkedHashSet<>();
        for(int num:arr){
            set.add(num);
        }

        System.out.println(set);

    }
}

/*
Follow-up Question

Why LinkedHashSet?

HashSet        -> No order
LinkedHashSet  -> Maintains insertion order
TreeSet        -> Sorted order
*/