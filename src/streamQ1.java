///Q1----- return a list of square of even number from the list.
//import java.util.*;
//import java.util.stream.*;
//
//public class streamQ1 {
//    public static void main(String[] args){
//        List<Integer>l= new ArrayList<>();
//        l.add(1);
//        l.add(2);
//        l.add(3);
//        l.add(4);
//        System.out.println("print the list:" + l);
//        List<Integer>result= l.stream()
//                             .filter(x->x%2==0)
//                             .map(x->x * x)
//                             .collect(Collectors.toList());
//        System.out.println(result);
//    }
//}

/// Q2..Given a List<String>, use Java Stream API to filter all strings whose length is greater than 3 and convert them to uppercase.
/// Finally, print the resulting strings.

//import java.util.*;
//import java.util.stream.*;
//public class streamQ1{
//    public static void main(String[] args){
//        List<String>l= new ArrayList<>();
//        l.add("java");
//        l.add("is");
//        l.add("very");
//        l.add("cool");
//        l.add("programming");
//        System.out.println("print the list:"+l);
//                 l.stream()
//                .filter(n->n.length()>3)
//                .map(n->n.toUpperCase())
//                .forEach(n-> System.out.println(n));
//
//
//    }
//}

///Q3...count the even number of an list

//import java.util.*;
//import java.util.stream.*;
//public class streamQ1{
//    public static void main(String[] args){
//        List<Integer>l= new ArrayList<>();
//        l.add(1);
//        l.add(2);
//        l.add(3);
//        l.add(4);
//        l.add(5);
//        System.out.println("print the list:"+l);
//
//          long c= l.stream()
//                .filter(x->x%2==0)
//                  .count();
//        System.out.println(c);
//        }
//    }

/// q4.... collect the elemnets which is greater than 5 from the list;

//import java.util.*;
//import java.util.stream.*;
//
//public class streamQ1{
//    public static void main(String[] args){
//        List<Integer>l= new ArrayList<>();
//        l.add(5);
//        l.add(15);
//        l.add(50);
//        l.add(05);
//        l.add(500);
//        System.out.println("print the list:"+l);
//
//        List<Integer>result= l.stream()
//                             .filter(x->x>5)
//                             .collect(Collectors.toList());
//        System.out.println(result);
//    }
//}
///