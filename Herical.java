interface Animal{
  public void sound();
}
class Dog implements Animal{
  public void sound(){
    System.out.println("dog entered");
  }
  void bark(){
  System.out.println("dog barks");
  }
}
class Cat implements Animal{
   public void sound(){
    System.out.println("cat entered");
}
     void cry(){
       System.out.println("puppy crys");
    }
}
class Herical{
 public static void main(String[] args){
  Cat  p=new Cat();
    p.sound();
    p.cry();
    Dog q=new Dog();
    q.sound();
    q.bark();

}
}