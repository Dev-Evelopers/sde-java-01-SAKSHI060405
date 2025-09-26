import java.util.*;
abstract class calculator
{
    abstract int add(int x,int y);

}
class MyCalculator extends calculator{
    int add(int x,int y){
    if(x==0){
        System.out.println("Add Integer: "+x+""+y);
        return y;
        }
        System.out.println("Add Integer: "+x+""+y);
        int z=x+y;
        return z;
    }
}
class Multiplication{
    int multiply(int x,int y,calculator c){
        int result =0;
        int times =0;
        if (x==0){
            return 0;
        }
        while (true){
            if (times>=y){
                break;
            }
            result=c.add(result,x);
            times=times+1;

        }
        return result;
    }
}
public class Java1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int y=sc.nextInt();
        int tempSum=0;
        int tempProduct=1;
        System.out.println("Testing Addition");
        MyCalculator cal = new MyCalculator();
        tempSum = cal.add(x, y);
        System.out.println("Sum = " + tempSum);
        System.out.println();
        System.out.println("Testing Multiplication");
        Multiplication mul = new Multiplication();
        tempProduct = mul.multiply(x, y, cal);
        System.out.println("Product = " + tempProduct);
        if (tempProduct == 0 && tempSum == 0) {
            System.out.println("Nothing to show!");
    }
}
}