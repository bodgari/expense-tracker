
class Mobile
{
    String brand;
    int price;
    static String name;

    public void show()
    {
        System.out.println(brand + " : " + price + " : " + name);
    }
}

    public class Main{
    public static void main(String[] args){
       
        Mobile obj1 = new Mobile();
        obj1.brand = "APple";
        obj1.price = 900;
        Mobile.name = "smartphone";

        System.out.println(Mobile.name);

        obj1.show();
  
    }     
}

