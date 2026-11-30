class Cashier {
    int n;
    int d;
    Map<Integer,Integer> map=new HashMap<>();
    int c=0;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        d=discount;
        for(int i=0;i<products.length;i++){
            map.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        c++;
        double bill=0;
        for(int i=0;i<product.length;i++){
            bill+=(double)amount[i]*map.get(product[i]);
        }
        if(c%n==0){
            bill=bill*(100-d)/100.0;
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */