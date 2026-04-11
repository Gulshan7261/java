
import java.util.Scanner;




/*import java.util.Scanner;

public class condition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        if(age>18){
            System.out.println("Adult");
        }
        else{
            System.out.println("non Adult");
        }

    }
}*/
// duble inpute vala condition 

/*public class  condition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        if(a == b){
            System.out.println("Equasl");
        }
        if(a>b){
            System.out.println("a is grater");
        }
        else{
            System.out.println("a is lesser");

        }
    }
}*/

// ++++++++++++++++++ Switch Statement +++++++++++
public  class condition{
    public static void main(String args[]) {

        Scanner sc = new  Scanner(System.in);
        int day = sc.nextInt();

       switch(day){
        case 1:System.out.println("hello");
        break;
        case 2:
        System.out.println("namaste");
        break;
        case 3:
        System.out.println("Bojur");
        break;
        default: System.out.println("invalid");

       }
    }
}



