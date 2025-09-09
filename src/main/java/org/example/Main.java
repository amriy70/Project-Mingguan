package org.example;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {             
      Product produk01 = new Product();
        produk01.setId("P001");
        produk01.setName("Produk 1");
        produk01.setPrice(25000);

        Product produk02 = new Product();
        produk02.setId("P002");
        produk02.setName("Produk 2");
        produk02.setPrice(10500);

        Product produk03 = new Product();
        produk03.setId("P003");
        produk03.setName("Produk 3");
        produk03.setPrice(94500);

         Cart[] carts = {
                new Cart(produk01, (byte) 2), // object cart 0
                new Cart(produk02, (byte) 1), // object cart 1
                new Cart(produk03, (byte) 5), // object cart 2
        };

        int grandTotal = 0;

        for (Cart cart : carts) {
            System.out.println(cart.getProduct().getName());
            System.out.println("Harga: " + cart.getProduct().getPrice());
            System.out.println("Quantity: " + cart.getQuantity());
            System.out.println("Subtotal: " + cart.getSubtotal());
            grandTotal += cart.getSubtotal();
        }

        Discount diskon = new Discount(30);
        Payment payment = new Payment(grandTotal, diskon);

        System.out.println("Harga before diskon: " + payment.getTotalBeforDiscount());
        System.out.println("Diskon: " + (int) (diskon.getPercentage() * 100) + "%" );
        System.out.println("Harga diskon: " + payment.getDiscountAmount());
        System.out.println("Harga after diskon: " + payment.getTotalAfterDiscount());

         //Payment paymentSummary = new Payment(carts);
         //paymentSummary.summary();
         
        /* 
         
        System.out.println("Total yang harus di bayar: " + grandTotal);
        */
        
    }
   } 