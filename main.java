import java.util.*;

class Main {
 public static void main(String[] args) { 
    for(int i=10;i>1;i--) {
        System.out.println("The value of i is:"+ i);  
    }
    int j = 10;
    while (j > 1) {
        System.out.println("The value of j is:" + j);
        j--;
    }
    Scanner sc = new Scanner(System.in);   
   System.out.println("Please enter your name:"); 
   String name = sc .nextLine();
    System.out.println(name);
}
}
    

