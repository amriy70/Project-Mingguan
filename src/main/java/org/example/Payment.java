package org.example;

public class Payment {
  //private int grandTotal;
  //private Cart[] carts;
  private int totalBeforeDiscount;
  private Discount discount;

  public Payment(int totalBeforeDiscount, Discount discount){
   this.totalBeforeDiscount = totalBeforeDiscount;
   this.discount = discount; 
  }

  public int getTotalBeforDiscount(){
    return totalBeforeDiscount;
  }

  public int getTotalAfterDiscount(){
    return totalBeforeDiscount - discount.calculateDiscount(totalBeforeDiscount);
  }

  public int getDiscountAmount(){
    return discount.calculateDiscount(totalBeforeDiscount);
  }

  /* public Payment(Cart[] carts) {
    this.carts = carts;
    grandTotal = 0;

    calculate();
  }

  private void calculate() {
    for (Cart cart : carts) {
      grandTotal += cart.getSubtotal();
    }
  }

  public int getGrandTotal() {
    return grandTotal;
  }

  public void summary() {
    for (Cart cart : carts) {
      System.out.println(cart.getProduct().getName());
      System.out.println("Harga: " + cart.getProduct().getPrice());
      System.out.println("Quantity: " + cart.getQuantity());
      System.out.println("Subtotal: " + cart.getSubtotal());
    }

    // pertotal - diskon 30/50/70
System.out.println("Harga before discount: " + payment.getTotalBeforDiscount());
System.out.println("Diskon: " +"persentase diskon" );
System.out.println("Harga diskon: " + "masukinb harga diskon");
System.out.println("Harga after discount: " + "masukin after diskon");
  } 
*/
  

  // method buat dapetin harga diskon (diskon yang udeh berbentuk harga)
  // hargaDiskon = grandTotal * (diskon / 100)

  // method buat dapeting total harga yang udeh di potong harga diskon
  // grandTotal - hargaDiskon
}
