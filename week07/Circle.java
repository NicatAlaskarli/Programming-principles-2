package week07;

public class Circle implements Movable{
   Point center;
   int radius;
   public Circle(Point p1, int r){
      center = new Point(p1);
      radius = r;
   }
   public void moveDown() {
      center.moveDown();
   }
   public void moveUp() {
      center.moveUp();
   }
   public void moveLeft() {
      center.moveLeft();
   }
   public void moveRight() {
      center.moveRight();
   }

}
