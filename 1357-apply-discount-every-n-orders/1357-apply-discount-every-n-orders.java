class Cashier {

    int n;
    int discount;
    int[] products;
    int[] prices;
    int freq = 0;
    HashMap<Integer,Integer> map;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;
        map = new HashMap<>();

        for(int i=0;i<products.length;i++) {
            map.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        freq += 1;
        double bill = 0;
        for(int i=0;i<product.length;i++) {
            bill += (double)map.get(product[i]) * amount[i];
        }

        if(freq == n) {
            bill = bill * (100 - discount) / 100;
            freq = 0;
        }

        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */