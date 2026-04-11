


abstract class a {

    abstract void m1();
        void m2 ()
        {
            System.out.println("1");

        }
        void m3()
        {
            System.out.println("3");

        }
    abstract class B extends a {

        void m4() {
            System.out.println("3");
        }

        void m2() {
            System.out.println("m2/B");
        }
    }

    class C extends B {

        void m1() {
            System.out.println("In subclass");
        }

        void m5() {
            System.out.println("m5");
        }

        public static void main(String[] args) {
        C c1 = new C();
            c1.m5();
            c1.m1();
            c1.m4();
            c1.m2();
        }
    }
}
