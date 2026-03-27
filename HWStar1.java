public class HWStar1 {
    public static void main(String[] args) {
        // int n = 5;

        // Advanced pattern Rhombus1

        // for(int i=n; i>=1; i--) {
        //     for(int j=1; j<i; j++) {
        //         System.out.print(" ");
        //     }
        //     for (int j=0; j<=n-1; j++) {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        //Rhombus2
        // for(int i=1; i<=n; i++) {
        //     //Spaces
        //     for(int j=i; j<=n; j++) {
        //         System.out.print(" ");
        //     } 
        //     //Stars
        //     for(int j=1; j<=(2*(n-1)); j++) {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        // for(int i=1; i<=n; i++) {
        //     //Spaces
        //     for(int j=1; j<=n; j++) {
        //         System.out.print(" ");
        //     } 
        //     //Stars
        //     for(int j=1; j<=(2*(n-1)); j++) {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        //New Type Concept

        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=i; j++) {
        //         System.out.print(j);
        //     }
        //     for(int j=0; j<=1; j++) {
        //    System.out.println(); 
        //    }
        // }

        //Advanced Pattern Butterfly Effect
          //Uppper Part
        // for(int i=1; i<=n; i++) {
        //     for(int j=1; j<=i; j++) {
        //         System.out.print("*");
        //     }
        //     int spaces = 2*(n-i);
        //     for(int j=0; j<=spaces; j++) {
        //         System.out.print(" ");
        //     }
        //     for(int j=1; j<=i; j++) {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        // //Lower Part
        // for(int i=n; i>=1; i--) {
        //     for(int j=1; j<=i; j++) {
        //         System.out.print("*");
        //     }
        //     int spaces = 2*(n-i);
        //     for(int j=0; j<=spaces; j++) {
        //         System.out.print(" ");
        //     }
        //     for(int j=1; j<=i; j++) {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        //Advanced Patterns Pyramid

        // for(int i=1; i<=n; i++) {
        //     //Spaces
        //     for(int j=1; j<=(n-i); j++) {
        //         System.out.print(" ");
        //     }
        //     //Numbers
        //     for(int j=1; j<=i; j++) {
        //         System.out.print(i+" ");
        //     }
        //     System.out.println();
        // }

        //Advanced Pattern Pallindromic Effect

        // for(int i=1; i<=n; i++) {
        //     //Spaces 
        //     for(int j=1; j<=(n-i); j++) {
        //         System.out.print(" ");
        //     } 
        //     //First Part
        //     for(int j=i; j>=1; j--) {
        //         System.out.print(j);
        //     }
        //     //Second Part
        //     for(int j=2; j<=i; j++) {
        //         System.out.print(j);
        //     }
        //     System.out.println();
        // }

        //Advanced Pattern Diamond
            //Upper Part     
        // for(int i=1; i<=n; i++) {
        //     //Spaces
        //     for(int j=1; j<=n-i; j++) {
        //         System.out.print(" ");
        //     } 
        //     //Stars
        //     for(int j=1; j<=(2*i-1); j++) {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
        //     //Lower Part
        // for(int i=n; i>=1; i--) {
        //     //Spaces
        // for(int j=1; j<=n-i; j++) {
        //         System.out.print(" ");
        //     } 
        //     //Stars
        //     for(int j=1; j<=(2*i-1); j++) {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
    }
}
