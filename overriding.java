class fruit{
    void fruit(){
    String fruit = "orange";
    int nofruits = 2;
    }
}

class juice extends fruit{
    void fruit(){
         System.out.println(" juice is ready");
    }
}

public class overriding {
    public static void main(String[] args) {
       juice obj = new juice();
       obj.fruit();
    }
}