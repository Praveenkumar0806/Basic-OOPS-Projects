package Encapsulation;

public class ElectronicProdect {
    private int proID;
    private String name;
    private int price;
    ElectronicProdect(int proID,String name,int price)
    {
        this.proID=proID;
        this.name=name;
        this.price=price;
    }

    public int getProID()
    {
        return proID;
    }
    public String getName()
    {
        return name;
    }
    public int getPrice()
    {
        return price;
    }

    public void setProID(int proID)
    {
        this.proID=proID;
    }
    public void setName(String name)
    {
        this.name=name;
    }
    public void setPrice(int price)
    {
        this.price=price;
    }
    public float applyDis(int disprice)
    {
        return price*(disprice/100.0f);
    }
    public float discount(int disprice)
    {
        return price-applyDis(disprice);
    }
    void display()
    {
        System.out.println("PRO ID:"+proID+" "+"NAME:"+name+" "+"PRICE:"+price+" "+"DISCOUNT:"+discount(10));
    }
}

