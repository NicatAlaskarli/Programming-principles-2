package week06;

public class MathDemo {

   static int min(int a, int b){
      if(a < b) return a;
      else return b;
   }
   static int max(int a, int b){
      if(a < b) return b;
      else return a;
   }
   static int sum(int[] args){
      int cem = 0;
      for(int i: args){
         cem += i;
      }
      return cem;
   }
   static float mean(int[] args){
      float cem = 0, say = 0;
      for(int i: args){
         say++;
         cem += i;
      }
      return cem / say;
   }
   static int factorial(int n){
      int res = 1;
      for(int i = 1; i <= n; i++) res *= i;
      return res;
   }
}

