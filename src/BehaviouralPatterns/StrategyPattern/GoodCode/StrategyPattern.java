package BehaviouralPatterns.StrategyPattern.GoodCode;

interface PaymentStrategy{
    public void pay();
}

class CreditCard implements PaymentStrategy{
    @Override
    public void pay(){
        System.out.println("Making payment via Credit card");
    }
}

class DebitCard implements PaymentStrategy{
    @Override
    public void pay(){
        System.out.println("Making payment via Debit card");
    }
}

class PaymentService{
    private PaymentStrategy paymentStrategy;

    PaymentService(PaymentStrategy paymentStrategy){
        this.paymentStrategy = paymentStrategy;
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void pay(){
        paymentStrategy.pay();;
    }
}

public class StrategyPattern {
    public static void main(String[] args){
        PaymentService paymentService = new PaymentService(new CreditCard());
        paymentService.pay();
    }
}
