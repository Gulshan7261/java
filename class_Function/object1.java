/*public class object1 {
    int z=2;
    void m1(){
        int x=10;
        System.out.println(x);
    }
    void m2(){
        int y=20;
        System.out.println(y);
    }
    public static void main(String[] args) {
        object1 a=new object1();
        object1 b=new object1();
        System.out.println(a.z);
    }
    
}*/


// Non-static and non-static
class object1 {
    static int c=100;
    int z=2;
    void  m1(){
        int x=10;
        System.out.println(x);
    }
    public static void main(String[] args) {
        object1 a= new object1();
        object1 b= new object1();
        a.c=400;
        System.out.println(a.c);
        System.out.println(b.c);
        b.c=500;
        System.out.println(b.c);
        System.out.println(a.c);
    }
}
