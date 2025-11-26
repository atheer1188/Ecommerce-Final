package Phase2;

import java.io.File;
import java.util.Scanner;



public class Main {
public static Scanner read = new Scanner(System.in);

public static CustomerChain customersdata = new CustomerChain("customers.csv");	
public static AVLTree<Customers> customers = customersdata.getcustomers() ;	

public static ProductChain productdata = new ProductChain("products.csv");	
public static AVLTree<Products> products =productdata.getProductChain();

public static OrderChain orderdata = new OrderChain();

public static ReviewChain reviewdata = new ReviewChain("reviews.csv" ) ;
public static LinkedList<Reviews> reviews=reviewdata.getReviews() ;	

//---------------------------------------------------------------------------------------
public static void CustomersMenu() {
	int choice;

		System.out.println("===================================");	
		System.out.println("What would you like to do:");	
		System.out.println("1. Register new customer");	
		System.out.println("2. View order history");	
		System.out.println("3. Search for Customer (By Id)");
		System.out.println("4. List customers names Alphabetically");	
		System.out.println("5. Return to Main Menu");	
		System.out.println("===================================");	
		choice = read.nextInt();
	
		switch(choice) {
		case 1: 
		    customersdata.registerCustomer();
		    break;
		
		case 2:
			customersdata.viewOrderHistory();
			break;
		case 3:
			customersdata.searchCustomerById();
			break;
		
		case 4:
			customersdata.ListCustomersInAlphabeticalOrder();
			break;
		case 5:
			System.out.println("Returning to Main Menu...");
		break;
		default:
			System.out.println("Incorrect choice, choose a valid number:");
			break;

	
	}//End of switch


}
//-----------------------------------------------------------------------------------------
public static void ProductsMenu() {
	 
	 
	 int choice;

	 System.out.println("==================================="); 
	 System.out.println("What would you like to do:"); 
	 System.out.println("1. Add a new product"); 
	 System.out.println("2. Remove a product"); 
	 System.out.println("3. Update a product's information");
	 System.out.println("4. Search for a product");
	 System.out.println("5. Track out of stock products");
	 System.out.println("6. poduct in a price range");
	 System.out.println("7. reviews sorted by rating");
	 System.out.println("8. reviews sorted by Customer ID");
	 System.out.println("9. Exit"); 
	 System.out.println("==================================="); 
	 choice = read.nextInt();

	 switch(choice) {
	 case 1: // adding a new product
	  System.out.println("Enter product name: ");
	  read.nextLine();
	  String pName = read.nextLine();
	  System.out.println("Enter product ID: ");
	  int pId = read.nextInt();
	  System.out.println("Enter product price: ");
	  double pPrice = read.nextDouble();
	  System.out.println("Enter product stock: ");
	  int pStock = read.nextInt();
	  
	  Products p = new Products(pId, pName, pPrice, pStock);
	  if(productdata.addProduct(p));
	  System.out.println("Product added successfully");
	  
	  break;  
	  
	 case 2: //remove product
	  System.out.println("Enter product ID: ");
	  int ID = read.nextInt();
	  if(productdata.remove(ID));
	  System.out.println("Product Removed successfully");

	  break;

	 case 3: //update product
	  System.out.println("Enter product ID: ");
	  int ID2 = read.nextInt();
	  System.out.println("Enter new name: ");
	  String newName = read.nextLine();
	  newName = read.nextLine();
	  System.out.println("Enter new price: ");
	  double newPrice = read.nextDouble();
	  System.out.println("Enter product stock: ");
	  int newStock = read.nextInt();
	  
	  productdata.updateProduct(ID2, newName, newPrice, newStock);
	  
	  break;

	 case 4: //search for a product
	  System.out.println("Enter 1 if your'e searching by the name, 2 if your'e using ID: ");
	  int option = read.nextInt();
	  
	  switch(option) {
	  case 1:
	   System.out.println("Enter product name: ");
	   read.nextLine();//clear
	   String ppName = read.nextLine();
	   
	   System.out.println( productdata.search(ppName));
	   break;
	  case 2:
	   System.out.println("Enter product ID: ");
	   int ppID = read.nextInt();
	   
	   System.out.println(productdata.search(ppID));
	   
	   break;
	   default:
	    System.out.println("Incorrect choice, choose a valid number:");
	  } // end of search switch

	  break;
	  
	 case 5: //Track out of stock
	  System.out.println("Here is a list of all out of stock products: ");
	  System.out.println("---------------------------------------------------- ");
	  productdata.TrackOutOfStock().display();
	  
	  break;
	 case 6:
	  System.out.println("Enter minimum price ");
	  double minPrice = read.nextDouble();
	  System.out.println("Enter maximum price ");
	  double maxPrice = read.nextDouble();
	  System.out.println ("Products with a price between "+minPrice+" And "+maxPrice+" :");
	    (productdata.rangeQueryByPrice(minPrice, maxPrice)).display();

	  break;
	 case 7:
	     System.out.println("Enter Product ID: ");
	     int pid = read.nextInt();
	     
	     Reviews[] r = productdata.SortReviewsByRating(pid);
	     
	     if (r.length == 0) {
	         System.out.println("No reviews found for product ID: " + pid);
	     } else {
	         System.out.println("\n=== Reviews for Product ID: " + pid + " ===");
	         System.out.println("Sorted by Rating (Highest First)");
	         System.out.println("=================================");
	         
	         for(int i = 0; i < r.length; i++) {
	             System.out.println((i+1) + ". ");
	             r[i].display();
	         }
	         System.out.println("Total reviews: " + r.length);
	     }
	     break;
	 case 8:
	     System.out.println("Enter Product ID: ");
	     int PId = read.nextInt();
	     
	     Reviews[] R = productdata.SortReviewsByCustomerID(PId);
	     
	     if (R.length == 0) {
	         System.out.println("No reviews found for product ID: " + PId);
	     } else {
	         System.out.println("\n=== Reviews for Product ID: " + PId + " ===");
	         System.out.println("Sorted by Customers ID (Lowest First)");
	         System.out.println("=================================");
	         
	         for(int i = 0; i < R.length; i++) {
	             System.out.println((i+1) + ". ");
	             R[i].display();
	         }
	         System.out.println("Total reviews: " + R.length);
	     }
	     break;
	     
	 case 9:
	  System.out.println("Exiting...");
	  break;
	 default:
	  System.out.println("Incorrect choice, choose a valid number:");


	}//End of switch
}
//-------------------------------------------------------------------------------------------------

public static void OrdersMenu() {
    int choice = -1;
    java.time.format.DateTimeFormatter DF =
        java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd");

    while (choice != 8) {
        System.out.println("===================================");
        System.out.println("Orders Menu - choose an option:");
        System.out.println("1. Load orders from CSV");
        System.out.println("2. Create a new order");
        System.out.println("3. Update order status");
        System.out.println("4. Cancel an order");
        System.out.println("5. Search & display order");
        System.out.println("6. Display all orders");
        System.out.println("7. All orders between two dates");
        System.out.println("8. Return");
        System.out.println("===================================");
        choice = read.nextInt();

        switch (choice) {
        case 1: { // Load from CSV
           
            if (!orderdata.getOrderTree().empty()) {
                System.out.println("Orders are already loaded.");
            } else {
                System.out.print("Enter CSV file path: ");
                String path = read.next();
                orderdata.readOrdersFromFile(path);
            }
            break;
        }


        case 2: { // Create new order (price from products)
            System.out.print("Order ID: ");
            int oid = read.nextInt();
            while (orderdata.findOrderById(oid) != null) {
                System.out.println("Order already exists, enter new one:");
                oid = read.nextInt();
            }

            System.out.print("Customer ID: ");
            int cid = read.nextInt();
            while (!customersdata.getcustomers().findkey(cid)) {
                System.out.println("Customer ID doesn't exist, enter new one:");
                cid = read.nextInt();
            }


            System.out.print("Enter product IDs separated by ';' (e.g. 101;102;103): ");
            String ids = read.next();   

            String[] parts = ids.split(";");
            double price = 0;
            boolean valid = true;

            
            for (int i = 0; i < parts.length; i++) {
                int pid = Integer.parseInt(parts[i].trim());
                Products p = productdata.search(pid);
                if (p == null) {
                    System.out.println("Product ID " + pid + " not found. Order cancelled.");
                    valid = false;
                    break;
                }
                price += p.getPrice();
            }

            if (!valid) break;

           
            java.time.LocalDate date = null;
            while (true) {
                try {
                    System.out.print("Date (yyyy-MM-dd): ");
                    String d = read.next();
                    date = java.time.LocalDate.parse(d, DF);
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid date, try again (yyyy-MM-dd).");
                }
            }

            String st = "Pending";

         
            Order o = new Order(oid, cid, price, date, st);

            o.addIds(ids);                
            orderdata.insertOrder(o);    

            System.out.println("Order created successfully with status: " + st);
            break;
        }

           

            case 3: { // Update status
                System.out.print("Order ID: ");
                int oid = read.nextInt();  

                String st = "";
                int sChoice = 0;

                while (true) {
                    System.out.println("Choose new status:");
                    System.out.println("1. Pending");
                    System.out.println("2. Processing");
                    System.out.println("3. Delivered");
                    System.out.println("4. Cancelled");

                    sChoice = read.nextInt();

                    if (sChoice == 1) { st = "Pending"; break; }
                    else if (sChoice == 2) { st = "Processing"; break; }
                    else if (sChoice == 3) { st = "Delivered"; break; }
                    else if (sChoice == 4) { st = "Cancelled"; break; }
                    else System.out.println("Invalid choice. Try again.");
                }

                orderdata.changeStatus(oid, st);
                break;
            }


            case 4: { 
                System.out.print("Order ID: ");
                int oid = read.nextInt();
                orderdata.cancelOrder(oid);
                break;
            }

            case 5: { // Search and display
                System.out.print("Order ID: ");
                int oid = read.nextInt();
                Order found = orderdata.findOrderById(oid);
                if (found == null)
                    System.out.println("Order not found.");
                else
                    found.display();
                break;
            }

            case 6: { // Display all 
                orderdata.displayAllOrders();
                break;
            }

            case 7: { // All orders between two dates
                System.out.println("Enter two dates in order:");

                java.time.LocalDate date1 = null;
                java.time.LocalDate date2 = null;

                while (true) {
                    try {
                        System.out.print("First Date (yyyy-MM-dd): ");
                        String d1 = read.next();
                        date1 = java.time.LocalDate.parse(d1, DF);
                        break;
                    } catch (Exception e) {
                        System.out.println("Invalid date, try again (yyyy-MM-dd).");
                    }
                }

                while (true) {
                    try {
                        System.out.print("Second Date (yyyy-MM-dd): ");
                        String d2 = read.next();
                        date2 = java.time.LocalDate.parse(d2, DF);
                        break;
                    } catch (Exception e) {
                        System.out.println("Invalid date, try again (yyyy-MM-dd).");
                    }
                }

                orderdata.AllOrdersBetweenDates(date1, date2);
                break;
            }

            case 8:
                System.out.println("Returning to Main Menu...");
                break;

            default:
                System.out.println("Invalid choice.");
                break;
        }

        System.out.println();
    }
}



//method that extracts all reviews by certain customer 
public static void ReviewsForCustomer() {
    System.out.println("Enter customer ID:"); 
    int cid = read.nextInt(); 
    while(!customers.findkey(cid)) { 
        System.out.println("This customer ID doesnt Exist input new one:"); 
        cid = read.nextInt(); 
    } 
 
    LinkedList<Reviews> rs = reviewdata.searchReviewsByCustomer(cid); 
    if (rs == null || rs.empty()) { 
        System.out.println("No reviews for this customer."); 
 
    } 
 
    System.out.println("Reviews by customer ID " + cid + ":"); 
    rs.findfirst(); 
    for (int i = 0; i < rs.size(); i++) { 
        Reviews r = rs.retrieve(); 
        System.out.println("- ReviewID: " + r.getReviewID() + 
                           " | ProductID: " + r.getProductID() + 
                           " | Rating: " + r.getRating() + 
                           " | Comment: " + r.getComment()); 
        if (rs.last()) break; 
        rs.findnext(); 
    } 

}
//--------------------------------------------------------------------------------------------------
public static void ReviewsMenu() {
    int choice;

    System.out.println("===================================");
    System.out.println("What would you like to do:");
    System.out.println("1. Add review");
    System.out.println("2. Edit review");
    System.out.println("3. Check top 3 highest reviewed products");
    System.out.println("4. Check top 3 most reviewed products");
    System.out.println("5. Average rating");
    System.out.println("6. Show all reviews by a customer");
    System.out.println("7. common review by two customers");
    System.out.println("8. Return");
    System.out.println("===================================");
    choice = read.nextInt();

    switch(choice) {
        case 1: { // Add review
            int cusid;
            int proid;
            System.out.println("Enter customer ID");
            cusid = read.nextInt();
            while(!customers.findkey(cusid)) {
                System.out.println("This customer ID doesnt Exist input new one:");
                cusid = read.nextInt();
            }
            System.out.println("Enter product ID");
            proid = read.nextInt();
            while(!products.findkey(proid)) {
                System.out.println("This Product ID doesnt Exist input new one:");
                proid = read.nextInt();
            }
            
            Reviews newReview = reviewdata.addReview(proid, cusid);
            productdata.addReviewToProduct(proid, newReview);//check
            newReview.display();
            break;
        }
        case 2:{
        	System.out.println("Enter Review ID");
            int revid = read.nextInt();
            reviewdata.editReview(revid);
            break;
        	
        }
        
        case 3:
        	productdata.Top3HighestRatedProducts();
        	break;
        	
        case 4:
        	productdata.Top3MostRatedProducts();
        	break;
     
        case 5: { // Average rating
           int id;
            System.out.println("Enter products ID:");
            id = read.nextInt();
            while(!productdata.searchProductId(id)){
                System.out.println("Wrong ID,Enter a new products ID:");
                id = read.nextInt();
            }
            Products p = productdata.search(id);
            
            System.out.println("The products Average rating is: " + productdata.getAverageRating(p));
            break;
        }
        
        
        case 6:  // Search/Show all reviews for a product 
        	ReviewsForCustomer();
        	break;
      
 
        case 7:
            System.out.println("Enter first customer ID:");
            int cid1 = read.nextInt();
            while(!customers.findkey(cid1))  {
                System.out.println("This customer ID doesnt Exist input new one:");
                cid1 = read.nextInt();}
            
            System.out.println("Enter second customer ID:");
            int cid2 = read.nextInt();
            while(!customers.findkey(cid2)) {
                System.out.println("This customer ID doesnt Exist input new one:");
                cid2 = read.nextInt();}
            
          LinkedList<Products> common = commonProducts(cid1,cid2);
            common.display();
   break;

        case 8:
            System.out.println("Returning to Main Menu...");
            break;

        default:
            System.out.println("Incorrect choice, choose a valid number:");
            break;
    } // End of switch
}

//-----------------------------------------------------------------------------------------------
private static void LinkReviewssToProducts() {
	if(reviews == null||  reviews.empty()) {
		System.out.println("No reviews to link");
		return ;
	}
	reviews.findfirst();
	for(int i = 0 ; i<reviews.size(); i++) {
		Reviews review = reviews.retrieve();
		int productId = review.getProductID();
		Products product = productdata.search(productId);
		if(product != null) {
		product.addReview(review);	
}
		if(reviews.last())break;
		reviews.findnext();
	}System.out.println("Reviews Linked to Products successfully");
}


//-----------------------------------------------------------------------------------------------

	public static LinkedList<Products> commonProducts(int cusID1, int cusID2){
		
		if(reviewdata.reviews.empty()) {
			System.out.println("There are no reviews by any of the customers");
		    return new LinkedList<Products>();
		}
		
		LinkedList<Products> comProducts = new LinkedList();
		LinkedList<Reviews> R1 = reviewdata.searchReviewsByCustomer(cusID1);
		LinkedList<Reviews> R2 = reviewdata.searchReviewsByCustomer(cusID2);

		
		if(R1.empty() || R2.empty()) {
	        System.out.println("One customer has no reviews");
	        return comProducts;
	    }
		
		R1.findfirst();
		for(int i=0; i<R1.size(); i++) {
			
			R2.findfirst();
			for(int j=0; j<R2.size(); j++ ) {
			
				if(R1.retrieve().ProductID == R2.retrieve().ProductID) {
					Products p = productdata.search(R2.retrieve().ProductID);
					
						if(p != null && productdata.getAverageRating(p) > 4) {
							comProducts.add(p);  }
							break;
				}
				R2.findnext();
			}
			R1.findnext();
		}
		
		return comProducts;
	}
	public static void SaveAllNewData() {
	    System.out.println("Saving data before exit...");
	    customersdata.writeCustomersToFile("newCustomers.csv");
	    productdata.writeCustomersToFile("newProducts.csv");
	    orderdata.writeOrdersToFile("newOrders.csv");
	    reviewdata.writeReviewsToFile("newReviews.csv");
	    System.out.println("All data saved successfully!");
	}

	
//-----------------------------------------------------------------------------------------------


public static void main(String[] args) {	
    orderdata.readOrdersFromFile("orders.csv");
	LinkReviewssToProducts();

	
	// Optional: Verify the loading worked
	System.out.println("Total orders loaded: " + orderdata.getOrderTree().size());
	int choice;
	
	do {
		System.out.println("==============Main Menu==============");	
		System.out.println("1. Customer Menu");	
		System.out.println("2. Product Menu");	
		System.out.println("3. Orders Menu");	
		System.out.println("4. Check Reviews");	
		System.out.println("5. Exit + (save data)");	
		System.out.println("=====================================");	
		choice = read.nextInt();
	
		switch(choice) {
		case 1: 
			CustomersMenu();
		    break;
		case 2:
			ProductsMenu();
			break;
			
		case 3:
			 OrdersMenu();
			 break;
			
		case 4:
		    ReviewsMenu();
		    break;
		
		case 5:
			SaveAllNewData();
			System.out.println("GoodBye!");
			break;
			
		default:
			System.out.println("Incorrect choice, choose a valid number:");
			break;

	
	}//End of switch

		}while(choice!=5);
	}



}//end Main











