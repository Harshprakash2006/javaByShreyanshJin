// import java.util.Arrays;
// import java.lang.Math;

public class  student{
    char a;
public static void main(String args[]){
// int a=Math.abs(-1);
// int[] arr= {1,5,8,9};
//  Arrays.sort(arr);
//  System.out.println("value of a   is :"+a);
employee object=new employee();
object.dummymethod();
int u=128;
Math.sqrt(u);//----system defined method
// range of byte : -128 to 127
byte x=(byte)u; //explicit type conversion
System.out.println(x);

int intvar=x; //implicit type conversion
    
System.out.println(intvar);
//promotion during expression
int i=7;
double d=44d;
double p=i+d;
System.out.println(p);



//types of variable
//1.member variable --defined outside the ethod and under the class
//2.local variable and
// 3 method parameter
// 4.constructor variable-variable passed in paramiterized constructor
//5.static variable
float a=4.125f;
System.out.println((double)a);

}

public int dummymethod(int a,int b){//here a and bare method parameters
    return a+b;
}
}

