package Encapsulation;

public class SmartPhone {
    private String model;
    private String brand;
    private int storagecapa;
    SmartPhone(String model,String brand,int storagecapa)
    {
        this.model=model;
        this.brand=brand;
        this.storagecapa=storagecapa;
    }

    public String getModel()
    {
        return model;
    }
    public String getBrand()
    {
        return brand;
    }
    public int getStorageCapa()
    {
        return storagecapa;
    }

    public void setModel()
    {
        this.model=model;
    }
    public void setBrand()
    {
        this.brand=brand;
    }
    public void setStorageCapa()
    {
        this.storagecapa=storagecapa;
    }

    public void increaseCapa(int incresecapacity)
    {
        this.storagecapa=incresecapacity;
    }

    void display()
    {
        System.out.println("MODEL:"+model+" "+"BRAND:"+brand+" "+"STORAGE:"+storagecapa);
    }
}
