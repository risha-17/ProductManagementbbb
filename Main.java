public class Main {
   public static void main(String[] args) {
       Product[]products = new Product[5];
       products[0]=new Product();
       products[0].setName("phone");
       products[0].setCategory("Electronic");
       products[0].setPrice(200000);

       products[1]=new Product("Table", "Furniture", 50000);

       products[2]=new Product();
       products[2].setName("pen");
       products[2].setCategory("Stationery");
       products[2].setPrice(500);

       products[3]=new Product("Monitor", "Electronic", 95000);

       products[4]=new Product("Backpack", "Accessories", 18000);


       for (int i=0; i<products.length; i++){
           System.out.println(products[i]);

       }
   }
}
