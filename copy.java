
// import java.io.*;

// public class copy {
//     public static void main(String[] args) throws IOException {

//         FileReader fis = new FileReader("A.txt");
//         FileWriter fos = new FileWriter("copied.txt");

//         int data;
//         while((data = fis.read()) != -1){
//               fos.write(data);
    //         }
//             fis.close();
//             fos.close();

//        
//         System.out.println("File copied SuccessFully");

//     }
// }

import java.io.*;

public class copy {
    public static void main(String[] args) throws IOException {

        FileReader fis = new FileReader("A.txt");
        FileWriter fos = new FileWriter("copied.txt");

        int data;
        while ((data = fis.read()) != -1) {
            fos.write(data);
        }

        fis.close();
        fos.close();

        System.out.println("File copied Successfully");
    }
}