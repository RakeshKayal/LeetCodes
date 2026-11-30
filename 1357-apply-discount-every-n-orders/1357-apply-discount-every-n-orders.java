class Cashier {

    int count=0;
    Map<Integer,Integer> m=new HashMap<>();
    int nth_customer;
    int dis;



    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.nth_customer=n;
        this.dis=discount;

        for(int i=0;i<products.length;i++){
            m.putIfAbsent(products[i],prices[i]);
        }
    

        
    }
    
    public double getBill(int[] product, int[] amount) {
        double ans=0.0;
        boolean flag=false;
        count++;

        if(count==nth_customer){
            flag=true;
            count=0;
        }

        for(int i=0;i<product.length;i++){
            
            int p=m.get(product[i]);
            ans+=(p*amount[i]);
        }

        if(flag==true){

           
          ans=ans * ((100.0 - dis) / 100.0);
        }
        return ans;



        
        
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */