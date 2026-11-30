class Cashier {
    private int customerNumber,n,discount;
    private HashMap<Integer,Integer> productPriceMap;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        productPriceMap=new HashMap<>();
        customerNumber=0;
        for(int i=0;i<products.length;i++)
        {
            productPriceMap.put(products[i],prices[i]);
        }
        this.n=n;
        this.discount=discount;
    }
    
    public double getBill(int[] product, int[] amount) {
        double bill=0;
        customerNumber+=1;
        for(int i=0;i<product.length;i++)
        {
            bill+=(productPriceMap.get(product[i])*amount[i]*1.0);
        }
        if(customerNumber%n==0)
        return (100-discount)*(bill/(100.0));
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */