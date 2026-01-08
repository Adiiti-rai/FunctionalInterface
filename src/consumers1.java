
//Q1--- write a consumer that clears the list it consumers.

//import java.util.*;
//import java.util.function.Consumer;
//public class consumers1 {
//    public static void main(String[] args){
//        List<Integer>list= new ArrayList<>();
//        list.add(1);
//        list.add(11);
//        list.add(111);
//        list.add(1111);
//        list.add(111111);
//
//        Consumer<List<Integer>>consumess= l->l.clear();
//        consumess.accept(list);
//        System.out.println(list);
//    }
//}

///q2... write the consumer that first consumes the list with the consumer c1,
///and then consumers it with the second consumer c2.

//import java.util.*;
//import java.util.function.Consumer;
// public class consumers1{
//     public static void main(String[] args){
//         List<String>list1=new ArrayList<>();
//         list1.add("a");
//         list1.add("b");
//         Consumer<List<String>>c1= s1-> System.out.println(s1);
//         Consumer<List<String>>c2= s1-> System.out.println(s1);
//         c1.andThen(c2).accept(list1);
//
//     }
//         }
// dekho hamne do consumer banane h es question mein diiferent type jo alg alg kam kre
//par maine jo likha vo bhi shi but vo kam same hi kar rha h esliye do
//   diiferent work karayenge..which will show in next code.

import java.util.*;
        import java.util.function.Consumer;
public class consumers1{
    public static void main(String[] args){
        List<String>list1=new ArrayList<>();
        list1.add("a");
        list1.add("b");
        Consumer<List<String>>c1= s1-> System.out.println(s1);
        Consumer<List<String>>c2= s1->s1.clear();
        c1.andThen(c2).accept(list1);
        System.out.println(list1);

    }
}