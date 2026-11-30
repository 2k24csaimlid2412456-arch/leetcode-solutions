class Cashier {
    private int n;
    private int discount;
    private int customerCount;
    private int[] priceLookup;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customerCount = 0;
        
        // Since 1 <= products[i] <= 200, an array of size 201 acts as an O(1) lookup table
        this.priceLookup = new int[201];
        for (int i = 0; i < products.length; i++) {
            priceLookup[products[i]] = prices[i];
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        customerCount++;
        
        double totalBill = 0.0;
        for (int i = 0; i < product.length; i++) {
            totalBill += (double) priceLookup[product[i]] * amount[i];
        }
        
        // Apply discount for every nth customer
        if (customerCount % n == 0) {
            totalBill *= (100.0 - discount) / 100.0;
        }
        
        return totalBill;
    }
}
