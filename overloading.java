class cake{
    void cake(){
        System.out.println("which type of cake you need");
    }
   void cake(String name,int size){
      if(name.equals("velvet")&&size==500){
         System.out.println("total : 650");
      }
   }
}
public class overloading {
    public static void main(String[] args) {
      cake obj = new cake();  
      obj.cake();
      obj.cake("velvet",500);
    }
}