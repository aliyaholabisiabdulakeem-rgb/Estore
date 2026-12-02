package estore;

public class Customer<ShoppingCart, BillingInfo> extends User {
    private BillingInfo[] billingInformation;
    private ShoppingCart cart;
}