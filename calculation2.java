public class calculation2 {
    String name;
    int empid;
//     calculation2(){
//         //default constructor 
//     }
//    calculation2(String empname){
//     name=empname;//paramiterized constructor
//    }
//    calculation2(String name,int empid){
//     this.name=name ;
//     this.empid=empid;//constructor overloading
//    }

   //private constructor
   private calculation2(int empid){
    this.empid=empid;
   }
   public static calculation2 getinstanse(){
    return new calculation2(89);
   }
}
 