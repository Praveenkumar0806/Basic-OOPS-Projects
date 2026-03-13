package Inheritance;

import java.lang.foreign.AddressLayout;

public class Employee {
    private String name;
    private String address;
    private double salary;
    private String jobTitle;
    String perfomance;
    String project="WEB APPLICATION";
    Employee(String name, String address, double salary, String jobTitle,String perfomance) {
        this.name = name;
        this.address = address;
        this.salary = salary;
        this.jobTitle = jobTitle;
        this.perfomance=perfomance;
    }

    public double calculateBonus() {
        return getSalary()+(salary/2);
    }
    public double getSalary() {
        return salary;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }
    public String getJobTitle() {
        return jobTitle;
    }

    public String getProject()
    {
        return project;
    }
    public void display()
    {
        System.out.println("NAME: "+name+"\n"+ "ADDRESS: "+address+"\n"+"SALARY: "+salary+" "+"AFETRBONUS: " + this.calculateBonus()+"\n"+"JOBTITLE: "+jobTitle+"\n"+"PERFORMANCE: "+perfomance);
       // System.out.println("==================================================================");
    }

    public static void main(String[] args)
    {

        Manager man= new Manager("Siva","09,South car street",200000.0,"Manager","Excellent");
        man.display();
        System.out.println("MANAGEING PROJECT: "+ man.getProject());
        System.out.println("=====================================================");
        Developer dev= new Developer("Ganesh","63/2,Gandhi street",180000.0,"Developer","Very Good");
        dev.display();
        System.out.println("=====================================================");

        Programmer pro= new Programmer("Vijayanand","100/5,SMR - 2 Street",80000.0,"Programmer","Great");
        pro.display();
        System.out.println("=====================================================");

    }

}


class  Manager extends Employee{

    Manager(String name,String address,double salary,String jobTitle,String perfomance)
    {
        super(name,address,salary,jobTitle,perfomance);
    }

    public double calculateBonus(double bonus) {

        return getSalary()+bonus;
    }
    public void display()
    {
        super.display();
    }
}


class Developer extends Employee{

    Developer(String name,String address,double salary,String jobTitle,String perfomance)
    {
        super(name,address,salary,jobTitle,perfomance);
    }

    public double calculateBonus(float devBonus)
    {
        float bonusResult=devBonus/100.0f;
        return getSalary()+bonusResult;

    }
    public void display()
    {
        super.display();
    }
}


class  Programmer extends Employee {

    Programmer(String name, String address, double salary, String jobTitle, String perfomance) {
        super(name, address, salary, jobTitle, perfomance);
    }

    public double calculateBonus(float programBonus) {
        float bonusResult = programBonus / 100.0f;
        return getSalary() + bonusResult;
    }

    public void display() {
        super.display();
    }
}

