interface Animal{
  public void sound();
}
class Dog implements Animal{
  public void sound(){
    System.out.println("entered");
  }
  void bark(){
  System.out.println("dog barks");
  }
}
class puppy extends Dog{
   void cry(){
 System.out.println("puppy crys");
}
}
class Multi{
 public static void main(String[] args){
   puppy p=new puppy();
    p.sound();
    p.bark();
    p.cry();
}
}