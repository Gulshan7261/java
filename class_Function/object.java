public class object {
    public static void main(String[] args) {
        int a,b=10,c=0;
        try {
            a=b/c;
            System.out.println(a);    
        } 
        catch (Exception ae) {
            System.out.println("Exception Handle");
        }
        System.out.println("100% output");
    }
}
    
