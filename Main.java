public class Main {
    public static void main(String[]args){
        Account a1=new Account("1122345","nourh",1000);
        Account a2=new Account("111246787","SARA",2000);
a1.transferTo(a2,200);
        System.out.println(a1);
        System.out.println(a2);
        //Q2------------------------------------------------------------------------
        Employee e1 = new Employee("12345554", "Nora", 5000);

        System.out.println(e1);
        System.out.println("Annual Salary = " + e1.getAnnualSalary());

        e1.raisedSalary(10);

        System.out.println("New Salary = " + e1.getSalary());

    }
}
