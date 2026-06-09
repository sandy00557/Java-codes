public class Find_Duplicates_15 {
    public static void main(String[] args) {
        List<Integer> list=Arrays.asList(1,2,3,2,4,1);
        Set<Integer> set=new HashSet<>();


        list.stream()
            .filter(num->!set.add(num))
            .forEach(System.out::println);

            /*
            How does this work?
            First if you consider "1" it is not available in the set . So it will get added in the set and return true. But there is !true(false) so it will not reach the next step.

            Consider the second "1" it is already available in the set. So it will not get added in the set and return false. But there is !false(true) so it will reach the next step and print "1".

            System.out::println -> this will just print the coming values.
            */

    }
}