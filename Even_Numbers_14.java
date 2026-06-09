import java.util.Arrays;
import java.util.List;

public class Even_Numbers_14 {
    public static void main(String[] args) {
        List<Integer> numbers= Arrays.asList(1,2,3,4,5,6);

        List<Integer> evenNumbers=numbers.stream()
                .filter(num->num%2==0)
                .collect(Collectors.toList());


        List<Integer> evenNumbers2=numbers.stream()
            .filter(num->num%2==0)
            .collect(Collectors.toList());


        System.out.println("Even numbers: "+evenNumbers);

    }
}