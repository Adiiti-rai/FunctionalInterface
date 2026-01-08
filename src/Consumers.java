//import java.util.function.Consumer;
//
//public class Consumers {
//    public  static void main(String[] args){
//        Consumer<String> consumer= (String s)-> System.out.println(s);
//        consumer.accept("Aditi");
//    }
//}
//..............................................................
// normal way to write consumer........
//       Consumer<String> aditi = new Consumer<String>() {
//           @Override
//           public void accept(String s) {
//               System.out.println(s);
//           }
//       }
//       aditi.accept("Aditi");
      // ..............................................

//...........................................................
/////Consumer Chaining....andThen()
///// consumer chaining means bringing more than one consumers in a sequence.
//import java.util.function.Consumer;
//
//public class Consumers{
//    public static void main(String[] args){
//        Consumer<String>c1= (String s)-> System.out.println("Aditi"+s);
//        Consumer<String>c2=(String s)-> System.out.println("Rai"+s);
//        c1.andThen(c2).accept("Anshu");
//    }
//} ..........................................................................
