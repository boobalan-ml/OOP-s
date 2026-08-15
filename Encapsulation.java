class student {
    private String name;
    private int age;

    public void setter(String name,int age){
        this.name = name;
        this.age = age;
    }

    public String getname(){
        return name;
    }

    public int getage(){
        return age;
    }

}

class Encapsulation{
    public static void main(String[] args){
        student obj = new student();
        obj.setter("Boobalan",20);
       System.out.println("Name = "+obj.getname());
       System.out.println("Age = "+obj.getage());
    }
}