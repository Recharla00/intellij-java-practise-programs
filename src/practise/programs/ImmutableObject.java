package practise.programs;

public class ImmutableObject {
   public  static void main(String[] args) {
       String s1 = new String("Prasad");
       String s2 = s1;
       String s3 = "Prasad";

       s1 = s1 + " Recharla";
       System.out.println("s1:"+s1);
       System.out.println("s1:"+s2);
       System.out.println("s3:"+s3);

       System.out.println("s2 == s3:"+ (s2 == s3));
       System.out.println("s2 equals s3:"+ (s2.equals(s3)));
    }

}
