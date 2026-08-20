interface Artist{
  public void present();
}
class Singer implements Artist{
  public void present(){
      System.out.println("entered");
   }
   void name(){
   System.out.println("Blacky");
}
}
 class SingerDemo{
 public static void main(String[] args){
    Singer s=new Singer();
    s.present();
    s.name();
}
}