class Artist{
 int x=2000000000;
  void present(){
    System.out.println("artist present");

}
}
class Singer extends Artist{
 int x=300;
   void present(){
      System.out.println("singer present");
   }
   void name(){
   System.out.println("Blacky");
}
  void display(){
    present();
     name();
  super.present();
  System.out.println("x"+x);
  System.out.println("x"+super.x);
}
}
 class Demo{
 public static void main(String[] args){
    Singer s=new Singer();
    s.display() ;
    
}
}