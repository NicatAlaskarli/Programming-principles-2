package week07;

public class Rectangle {
   int width, height;
   public Rectangle(int w, int h){
      width = w;
      height = h;
   }
   public boolean equals(Object obj){
      Rectangle rect = (Rectangle) obj;
      return this.width == rect.width && this.height == rect.height;
   }
   public static void print(){
      System.out.println("I am Rectangle");
   }
}
class Square extends Rectangle {
   public Square(int side){
      super(side, side);
   }
   public static void print(){
      System.out.println("I am Square");
   }
}
