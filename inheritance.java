class animal{
   public void eat(){
        System.out.println("can eat");
    }
    public void walk(){
        System.out.println("can walk");
    }
}

class cat extends animal{
       public void food(){
        System.out.println("it favourite food is fish ans milk");
       }
}


public class inheritance{
    public static void main(String[] args) {
         cat obj = new cat();
         obj.food();
         obj.eat();
         obj.walk();
    }
}