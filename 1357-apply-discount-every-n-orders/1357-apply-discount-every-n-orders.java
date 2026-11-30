class Cashier {
    int count=0, n, discount;
    int products[];
    int prices[];
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        this.products=products;
        this.prices=prices;
    }
    
    public double getBill(int[] product, int[] amount) {
        double bill = 0;
        count++;
        for(int i = 0; i < product.length; i++){
            for(int j = 0; j < products.length; j++){
                if(product[i] == products[j]){
                    bill += amount[i] * prices[j];
                    break;
                }
            }
        }
        if(count % n == 0){
            bill = bill * (100 - discount) / 100.0;
        }
        return bill;
    }
}
/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */