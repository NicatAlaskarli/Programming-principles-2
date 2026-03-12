package week07;

public class Point implements Movable{
   private float x;
   private float y;
   public Point(){
      x = 0f;
      y = 0f;
   }
   public Point(float x, float y){
      this.x = x;
      this.y = y;
   }
   public Point(Point p1){
      this.x = p1.x;
      this.y = p1.y;
   }
   public void moveUp(){
      
      y += 1;
   }
   public void moveDown(){
      y -= 1;
   }
   public void moveLeft(){
      x -= 1;
   }
   public void moveRight(){
      x += 1;
   }
}
