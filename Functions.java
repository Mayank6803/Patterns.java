import java.util.*;

public class Functions {
    public static void printMyName(String name) {
        System.out.println(name);
        return;
    }

    public static void main(String[] args) {
        System.out.println("Enter your name: ");
        Scanner sc  = new Scanner(System.in);
        String name = sc.nextLine();

        printMyName(name);
    }
}


// import java.util.*; 
// public class Functions { 
//     //Multiply 2 numbers 
//      public static int multiply(int a, int b) {
//          return a*b; 
//         } 
//         public static void main(String args[]) { 
//             Scanner sc = new Scanner(System.in);
//             int a = sc.nextInt(); 
//             int b = sc.nextInt();
//              int result = multiply(a, b);
//               System.out.println(result); 
//             }
//          }