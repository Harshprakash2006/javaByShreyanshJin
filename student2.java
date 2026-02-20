public class student2 {
    public static void main(String arg[]) {
        String s1 = "hello";// string is also predefined class in java and python
        String s2 = "hello";// here s1 and s2 both point to the same memory location
        String s3 = new String("hello");
        System.out.println(s1 == s2);
        System.out.println(s1.equals(s3));
        s1 = s3;// String immutability means: the CONTENT of a String object cannot be changed.
                // It does NOT mean that a reference variable cannot point to another String
                // object.
                // You are NOT modifying the string "hello"
// ❗                You are only changing where s1 points
        System.out.println(s3.equals(s1));
        System.out.println(s1 == s3);


    }

}
