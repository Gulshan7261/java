
// Exceptionhelading
import java.lang.*;
public class Box{
    double w,h,l,voi;
    Box(double w,double h,double l){
    this(w,h);
    this.l=l;
    }
    Box(double  w,double h){
        this(w);
        this.h=h;
    }
        Box(double w){
            this();
            this.w=w;
        }
        Box(){
            this.w=10;
            this.h=2.0;
            this.l=3.0;
        }
        void volume (){
            voi=this.w*this.h*this.l;
            System.out.println(voi);
        }
        public static void main(String[] args) {
            Box a=new Box(4.0,5.0,6.0);
            a.volume();
        }
    

    
}
