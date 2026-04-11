
/*class Inheritance 
{
    int x = 10;
    public static void main(String[] args) {
        Inheritance  a=new Inheritance ();
        System.out.println(a.x);
    }
    class B extends Inheritance  
    {
        int y = 20;
        public static void main(String[] args) {
            Inheritance  a=new Inheritance ();
        }
    }
}*/


/*class Inheritance 
{
    int x = 10;
    public static void main(String[] args) {
        Inheritance  a=new Inheritance ();
        System.out.println(a.x);
    }
   static class B extends Inheritance  
    {
        int y = 20;
        public static void main(String[] args) {
            Inheritance  a=new Inheritance ();
            B b =new B();
            System.out.println(a.x);
            System.out.println(b.x);
            // System.out.println(a.y);
        }
    }
}*/


class Inheritance 
{
    int x = 10;
    public static void main(String[] args) {
        Inheritance  a=new Inheritance ();
        System.out.println(a.x);
    }
   static class B extends Inheritance  
    {
        int y = 20;
        public static void main(String[] args) {
            Inheritance  a=new Inheritance ();
            B b =new B();
            System.out.println(a.x);
            System.out.println(b.x);
        }
    }
     static class C extends B 
    {
        public static void main(String[] args) {
            C c=new C();
            System.out.println(c.x);
        }
    }
}