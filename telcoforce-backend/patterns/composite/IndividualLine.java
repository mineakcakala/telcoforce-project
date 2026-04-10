package com.mine.telcoforce.patterns.composite;

//Yaprak (Leaf) sınıfımız. Altında başka bir hesap barındırmaz.
public class IndividualLine implements AccountComponent {
 
 private String phoneNumber;
 private double currentBill;

 public IndividualLine(String phoneNumber, double currentBill) {
     this.phoneNumber = phoneNumber;
     this.currentBill = currentBill;
 }

 @Override
 public void showAccountDetails() {
     System.out.println("   -> Bireysel Hat: " + phoneNumber + " | Güncel Borç: " + currentBill + " TL");
 }

 @Override
 public double calculateTotalBill() {
     return currentBill; // Bireysel hattın borcu neyse odur
 }
}
