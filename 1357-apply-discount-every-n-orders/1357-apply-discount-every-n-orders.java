class Cashier {
    int[] a=new int[201];
    int b,c,d;
    public Cashier(int n,int discount,int[] products,int[] prices){
        b=n;
        c=discount;
        d=n;
        for(int i=0;i<products.length;i++){
            a[products[i]]=prices[i];
        }
    }
    public double getBill(int[] product,int[] amount){
        double e=0;
        for(int i=0;i<product.length;i++){
            e+=a[product[i]]*amount[i];
        }
        if(--d==0){
            d=b;
            e=e*(100-c)/100;
        }
        return e;
    }
}