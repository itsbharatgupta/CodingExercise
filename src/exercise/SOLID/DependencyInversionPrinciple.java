package exercise.SOLID;

public class DependencyInversionPrinciple {
    /**
     * High-level modules should not depend on low-level modules. Both should depend on abstractions.
     * High-level modules: represent core business logic or overarching system behavior (e.g., a PaymentProcessor).
     * Low-level modules: represent implementation details or utilities (e.g., a StripePaymentGateway or PayPalPaymentGateway).
     * Instead of PaymentProcessor directly depending on StripePaymentGateway, both should depend on an abstraction, like a PaymentGateway interface.
     *
     */


}

class ShoppingCart {

    StripePaymentGateway stripePaymentGateway = new StripePaymentGateway();

    public void pay(){
        stripePaymentGateway.doPayment();
    }

}

class StripePaymentGateway {

    public void doPayment() {

    }
}


// SHoppingCart violates the principle

// in below example, do the loose coupling

interface Payment {
    void doPayment();
}

class StripePayment implements Payment {

    @Override
    public void doPayment() {

    }
}

class PaypalPayment implements Payment {

    @Override
    public void doPayment() {

    }
}

class shoppingCartPayments {

    public void doPaypal() {
        Payment payment = new PaypalPayment();
        payment.doPayment();
    }
}
// above example follows the DIP