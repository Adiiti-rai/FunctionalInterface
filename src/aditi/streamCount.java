
//count how many numbers are greater than 5 in the list.
package aditi;
import java.util.*;

public class streamCount {
 public static void main(String[] args) {
        List<Integer>list= Arrays.asList(2,4,6,8,10,20,30);
     System.out.println("print the list"+list);
     long result= list.stream()// we use long beacuse count return long datatype in stream api
             // if we use int so it will give compilation error.
             .filter(x->x>5)
             .count();
     System.out.println(result);
    }
}
