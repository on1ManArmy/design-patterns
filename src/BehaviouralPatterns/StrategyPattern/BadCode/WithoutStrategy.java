package BehaviouralPatterns.StrategyPattern.BadCode;

public class WithoutStrategy {
    public void processPayment(String payMethod){
        if (payMethod.equals("Credit card")){
            System.out.println("Paying via credit card");
        } else if(payMethod.equals("Debit card")){
            System.out.println("Pay via debit card");
        } else if(payMethod.equals("Upi")){
            System.out.println("Pay via Upi");
        }
    }
}
