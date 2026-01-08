//find the sum/product of all numbers from the list

package aditi;
import java.util.*;
public class streamques {
    public static void main(String[] args){
        List<Integer>list= Arrays.asList(10,20,30,40,50);
        System.out.println("print the list"+ list);

        int result= list.stream()
                .mapToInt(Integer::intValue) // int is a primitive type (value only),
                //Integer is a wrapper class (object with methods).
                //Streams often require converting Integer to int for primitive operations like sum().
                .sum();
        System.out.println(result);

//        int result= list.stream()
//                .reduce(0,(a,b)->a+b);
//        System.out.println(result);
//        int result= list.stream()
//                .reduce(1,(a,b)->a*b);
//        System.out.println(result);

    }
}
//We convert Stream<Integer> to IntStream using mapToInt() because sum()
//is available only on primitive streams,
//and it avoids boxing overhead.