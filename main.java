public class main {
    public static void main(String[] args) {
        String productName=" Iphone 15 pro ";
        double price=2500.0;
        int count=2;
        String newProductName=productName.trim().toUpperCase();
        double totalprice=price*count;
        double discount=0;
        if(totalprice>3000);
        discount=totalprice * 0.1 ;
        totalprice=totalprice-discount;
        for(int i=0;i<3;i++)
        System.out.println("Sifarişiniz hazırlanır...");
        System.out.println("Mehsul: " + newProductName);
        System.out.println( "Umumi Mebleg: " +(totalprice+discount)+"AZN");
        System.out.println("Endirim tetbiq edildi: " + discount +"AZN");
        System.out.println("Yekun ödeniş: "+ totalprice+"AZN");

    }
}
