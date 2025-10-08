public class CreditCardAdapter implements PaymentMethod {
    private CreditCard creditCard;

    public CreditCardAdapter(CreditCard creditCard) {
        this.creditCard = creditCard;
    }

    @Override
    public void pay(double amount) {
        creditCard.processCreditCard(amount);
    }
}