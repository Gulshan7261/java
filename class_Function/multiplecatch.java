
public class multiplecatch {
    public static void main(String[] args) {
        int c;

        try {
            c = Integer.parseInt(args[1]);
            System.out.println(c);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array related exception");
        }
        catch (ArithmeticException ae) {
            System.out.println("Arithmetic Exception handled");
        }

        System.out.println("Hello");
        System.out.println("400%");
    }
}


/*public class multiplecatch {
    public static void main(String[] args) {
        int c;

        try {
            c = Integer.parseInt(args[1]);
            System.out.println(c);
        }
         System.out.println("Hello");
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array related exception");
        }
        catch (ArithmeticException ae) {
            System.out.println("Arithmetic Exception handled");
        }

        System.out.println("400%");
    }
}
    output -> CTE*/


