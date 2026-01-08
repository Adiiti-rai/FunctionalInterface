//find the maximum number of the list

package aditi;
import java.util.*;
public class stream5 {
    public static void main(String[] args){
      List<Integer>list= Arrays.asList(2,3,5,9,7);
        System.out.println(list);
//        Optional<Integer> maximum_number= list.stream()
//                .max((a,b)-> a-b);
//        System.out.println(maximum_number);
        Optional<Integer> maxNumber = list.stream()
                .max(Integer::compareTo);

        System.out.println(maxNumber.orElse(null));
    }
}
//max() returns an Optional because the stream may be empty. Always handle it using orElse, orElseThrow, or ifPresent.