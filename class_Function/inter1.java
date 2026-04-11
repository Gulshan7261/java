
interface  inter1 {

    String Name = "TVS";
    int Speed = 100;

    void start();

    void stop();
}

class Customer implements inter1
{

    public void start() {
        System.out.println("start():insert key & press start button");
    }

    public void stop() {
        System.out.println("stop(): exit key");
    }

    public static void main(String[] args) {
        Customer c = new Customer();
        c.start();
        c.stop();
    }

}
