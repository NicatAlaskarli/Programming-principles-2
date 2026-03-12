package week07;

public class Main {
   public static void main(String[] args){
      Rectangle r1 = new Rectangle(10, 15);
      Rectangle r2 = new Rectangle(10, 15);
      System.out.println(r1.equals(r2));
      Square s1 = new Square(10);
      Square s2 = new Square(15);
      System.out.println(s1.equals(s2));
      System.out.println(s2.equals(r2));
   }
}
