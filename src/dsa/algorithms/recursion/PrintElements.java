package dsa.algorithms.recursion;

public class PrintElements {
    public static void main(String[] args) {
        System.out.println("--- Print Descending---------");
        print(5);
        System.out.println("---- Print Ascending--------");
        printRev(5);
        System.out.println("-----Print Both-------");
        printBoth(5);
    }

    // recursive relation f(x)=f(x-1) ==> x=x-1
    static void print(int n){
        //base condition
        if(n==0){
            return;
        }
        // body statements
        System.out.println(n);
      
        // recursive function
        print(n-1);
    }

    // recursive relation f(x)=f(x-1) ==> x=x-1
    static void printRev(int n){
        //base condition
        if(n==0){
            return;
        }

        // recursive function
        printRev(n-1);

        // body statements
        System.out.println(n);
    }

    // recursive relation f(x)=f(x-1) ==> x=x-1
    static void printBoth(int n){
        //base condition
        if(n==0){
            return;
        }
        // body statements 1
        System.out.println(n);

        // recursive function
        printBoth(n-1);

        // body statement 2
        System.out.println(n);
    }
}
