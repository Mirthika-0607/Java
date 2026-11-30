// You are designing a Bank Account Management System.
// Each account should store the account holder’s name and balance (which must be private for security).
// A subclass called SavingsAccount should inherit from BankAccount and provide a method to add interest to the balance.
// The base class should also include a protected method that allows derived classes to safely access and modify the balance.


class Accountdetail{
    private String name;
    private int balance;
    protected void setvalue(String name, int balance){
        this.name = name;
        this.balance = balance;
    }
    protected int returnbalance(){
        return balance;
    }
}
class bankbalance extends Accountdetail{
    private double interest =0.5;
    protected void saving(){
        System.out.println(returnbalance()+interest*returnbalance());
    }
}
public class Question4{
    public static void main(String rgv[]){
        bankbalance bb = new bankbalance();
        bb.setvalue("sachin",5000);
        bb.saving();
    }
}