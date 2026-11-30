class Cashier {
    double n,disc;
    HashMap<Integer,Integer> map=new HashMap<>();
    int c=0;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        disc=discount;
        for(int i=0;i<products.length;i++){
            map.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double sum=0;
        for(int i=0;i<product.length;i++){
            sum+=map.get(product[i])*amount[i];
        }
        c++;
        if(n!=0 && c%n==0){
            return sum * (1 - disc / 100.0);
        }
        return sum;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */