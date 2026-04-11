
import java.io.File;
public class delets {
    public static void main(String[] args) {
        File folder = new File(".");

        File[] files =folder.listFiles();
        for(int i=0; i<files.length;i++){
            if(files[i].getName().endsWith(".class")){
                files[i].delete();
            }
        }
        System.out.println("All .class files deleted successful");
    }
}
