// Controlling the main thread 

/*public class mainThred {

    public static void main(String[] args) {
        Thread t = Thread.currentThread();

        System.out.println("CurrentThread:" + t);

        // Change the name of the thread
        t.setName("My Thread");
        System.out.println("After name change:" + t);

        try {
            for (int n = 5; n > 0; n--) {
                System.out.println(n);;
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
    }
}*/

// Implementing Runnable 
// Create a second thread.

class mainThred{
    Thread t;
    NewThread(){
// Create a new, second thread
t = new Thread(this, "Demo Thread");
System.out.println("child thread:" + t);
t.start(); // Start the thread 
    }

    // This is the entry point for the second thread. 
    public void run(){
        for(int i=5; i>0; i--){
            System.out.println("Child Thread:" + t);
            t.threadId();
        }
    }
}



