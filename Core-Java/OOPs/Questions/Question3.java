// You are designing a simple payment system for an e-commerce application.
// The system should support multiple payment methods like Credit Card, UPI, and Cash on Delivery.
// Each payment method should have its own way of processing payment and displaying a confirmation message.

interface Payment{
    abstract void payment();
}
class CreditCard implements Payment{
    int cashamt;
    CreditCard(int cashamt){
        this.cashamt = cashamt;
    }
    @Override
    public void payment(){
        System.out.println("payment done in CreditCard "+cashamt);
    }
}
class UPIPayment implements Payment{
    int cashamt;
    UPIPayment(int cashamt){
        this.cashamt = cashamt;
    }
    @Override
    public void payment(){
        System.out.println("payment done in UPIPayment "+cashamt);
    }
}
class CashOnDelivery implements Payment{
    int cashamt;
    CashOnDelivery(int cashamt){
        this.cashamt = cashamt;
    }
    @Override
    public void payment(){
        System.out.println("payment done in CashOnDelivery "+cashamt);
    }
}



public class Question3{
    public static void main(String argv[]){
        CreditCard cc = new CreditCard(25);
        cc.payment();
        UPIPayment upi = new UPIPayment(50);
        upi.payment();
        CashOnDelivery cod = new CashOnDelivery(75);
        cod.payment();
    }
}