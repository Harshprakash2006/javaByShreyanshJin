public class calculation {
//     int stockprize=20;
//     static int carprize=30;
//  static int getPriceOfPen(){
//     int capprize=2;
    
//     int penBodyPrize=5;
//     calculation obj = new calculation();
//     carprize=60;//  can be accessed because it is static instance and and associated with class
//     // stockprize=30;cannot be accessed because it is non static instance and it is associated with object not class and cannot accesed by a static method
//     // print();cannot access directly without any objectname because it is associated with object 
//     //we can access through the following syntax
//     obj.print();

//     print2();//can be access directly because it is associated with class
//     return capprize+penBodyPrize;
    
// }
// public void print(){
//     System.out.println("i am harsh ");
// }
// public static void print2(){
//     System.out.println("i am anish");
// }
String name;
int empid;
//constructor chaining using this keyword
calculation (){
    this(19);

}
calculation(int empid){
    this("harsh",empid);

    
}
calculation (String name,int empid){
    this.empid=empid;
    this.name=name;

}
}