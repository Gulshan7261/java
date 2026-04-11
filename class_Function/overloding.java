// Rule for overloding:

public class overloding {
    int x = 10;
    void  m1(int ram)
    {
        System.out.println("1");
    }
    void m2()
    {
        System.out.println("2");
    }
    public static void main(String[] args) {
        overloding a = new overloding();
        a.m1(5);
        a.m1(500);
        a.m2();
    }
}
