// find the first number which is greater than 10 from the list.
package aditi;
import java.util.*;
import java.util.stream.*;
public class streamQss {
    public static void main(String[] args){
        //List<Integer>list= Arrays.asList(5,7,10,20,25,30);
        //List<Integer>list= Arrays.asList();
        List<Integer>list= Arrays.asList(30,5,7,10,20,25,35);
        Optional<Integer> result=list.stream() // we used optional because list may be empty and
                // it gives nullPointerException so for avoiding nullPointerException we use Optional.
                .filter(x->x>10)
                .sorted()
                .findFirst();
         System.out.println(result.orElse(null));
         //for printing we cant use forEach method beacuse with optional we does not use forEcah.
        // we use orElse or ifPresent.



    }
}
