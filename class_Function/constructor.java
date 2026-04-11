public class constructor{
    int x=10;

    constructor() {
        System.out.println("1");

    }
    public static void main(String[] args) {
        System.out.println("2");
        constructor con = new constructor();
        System.out.println(con.x);
    }
    
}


/*public class constructor {
    int id;
    String name;

    public constructor(int i,String n) {
        id=i;
        name=n;
    }
    void display(){
        System.out.println(id + " "+ name);
    }
    public static void main(String[] args) {
        constructor con = new constructor(101,"Gulshan");
        con.display();
    }
    
}
*/