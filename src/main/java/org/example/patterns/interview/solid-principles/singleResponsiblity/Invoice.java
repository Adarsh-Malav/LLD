package org.example.patterns.solidprinciples.singleResponsiblity;


// BAD: This class violates SRP by having multiple responsibilities
     public  class Invoice {
        private org.example.patterns.solidprinciples.singleResponsiblity.Marker marker;
        private int quantity;
        private int total;


        public Invoice(org.example.patterns.solidprinciples.singleResponsiblity.Marker marker, int quantity) {
            this.marker = marker;
            this.quantity = quantity;
        }
    // Responsibility 1: Calculate the total(business logic)
        public void calculateTotal() {
            System.out.println("Calculating total...");
            this.total = this.marker.price * this.quantity;
        }
        // Responsibility 2: Database Operations
            public void saveToDB() {
        // Save the data into DB
            System.out.println("Saving to DB...");
             }

         // Responsibility 3: Print the Invoice
         public void printInvoice() {
             // print the Invoice
             System.out.println("Printing Invoice...");
            }
         }
     // Usage example
     class Demo {
 public static void main(String[] args) {
             Invoice invoice = new Invoice(new org.example.patterns.solidprinciples.singleResponsiblity.Marker("name", "color", 10,
                    2020), 10);
             invoice.calculateTotal();
             invoice.saveToDB();
             invoice.printInvoice();
         }

 }