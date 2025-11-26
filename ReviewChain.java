package Phase2;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class ReviewChain {
public static LinkedList<Reviews> reviews = new LinkedList<Reviews>() ;
public static Scanner read = new Scanner(System.in);

public static LinkedList<Reviews> getReviews() {
	return reviews;
}

//------------------------------------------------------------------
public ReviewChain(String fileName) {

    try {
        File f = new File(fileName);
        Scanner scan = new Scanner(f);
        String line =scan.nextLine(); // skip header

        while (scan.hasNextLine()) {
            line = scan.nextLine();
            String [] data = line.split(",");
            if(data.length >= 5) {
            int rvwId =Integer.parseInt(data[0].trim());
            int productid = Integer.parseInt(data[1].trim());
            int customerid = Integer.parseInt(data[2].trim());
            int rating = Integer.parseInt(data[3].trim());
            String comment = data[4].trim();

            Reviews r = new Reviews(rvwId , productid ,  customerid, rating , comment);
            reviews.add(r);
        }
        }
        scan.close();
        System.out.println("Reviews loaded successfully!");

    } catch (Exception e) {
        System.out.println("Error while loading Reviews: " + e.getMessage());
    }
}


//------------------------------------------------------------------
public Reviews addReview(int productID, int customerID ) {
	
	System.out.println("Enter the Reviews ID: ");
	int rvwId = read.nextInt();
	
	while(searchreview(rvwId)) {
		System.out.println("This id already exists, enter a new one: ");//r
		 rvwId = read.nextInt();
	}
	System.out.println("How High would you rate this Product from 1->5:");//1
	int rating = read.nextInt();
	if(rating>5 || rating<1) {
		while(rating>5 || rating<1) {
			System.out.print("Choose a number in the range(1-->5)");//1
			rating = read.nextInt();
		}}
	System.out.println("Comment what you think about this product:");//1
	String comment = read.nextLine();
	comment = read.nextLine();//check garbage 
    Reviews review = new Reviews(rvwId,productID, customerID ,rating, comment);//?
    reviews.findfirst();
    reviews.add(review);
    return review;
		}

	//------------------------------------------------------------------
public boolean editReview(int rvwID) {
	
	if(searchreview(rvwID)) {
		
		
		System.out.println("How High would you rate this Product from 1->5:");
		int rate = read.nextInt();
		if(rate>5 || rate<1) {
			while(rate>5 || rate<1) {
				System.out.print("Choose a number in the range(1-->5)");;
				rate = read.nextInt();
			}}//check
		reviews.retrieve().setRating(rate); // rate edited
		
		System.out.println("Comment what you think about this product:");
		String comment = read.nextLine();
		read.nextLine();//check garbage
		reviews.retrieve().setComment(comment);
		
		System.out.println("Review edited succesfully!");
		return true;		
	}
	else {
		System.out.println("Sorry we couldn't find this review");
		return false;
	}
}


//--------------------------------------------------------------------
public boolean searchreview(int id){
boolean found = false;
if(reviews.empty())
	return found;

else {
	reviews.findfirst();
	for(int i = 0 ; i<reviews.size() ; i++) {
		if(reviews.retrieve().getReviewID()==id)
		{
			found=true;
			break;
		}
		reviews.findnext();
	}
		return found;	
}
}
//----------------------------------------------------------shaden

public LinkedList<Reviews> searchReviewsByCustomer(int customerId) {
    LinkedList<Reviews> out = new LinkedList<Reviews>();          
    if (reviews.empty()) return out;                            
    reviews.findfirst();                                          

    for (int i = 0; i < reviews.size(); i++) {                    
        Reviews r = reviews.retrieve();                         

        if (r.getCustomerID() == customerId)                     
          out.add(r);
        	// appendToEnd(out, r);                                  

        if (reviews.last()) break;                                
        reviews.findnext();                                       
    }

    return out;                                                   
}


//********************************File Writing*************************************

public void writeReviewsToFile(String fileName) {
  try (PrintWriter Write = new PrintWriter(new FileWriter(fileName))) {

      if (reviews.empty()) return;

      reviews.findfirst();
      for (int i = 0; i < reviews.size(); i++) {
          Reviews c = reviews.retrieve();
          Write.println(c.CSV());

          if (!reviews.last())
        	  reviews.findnext();
      }

  } catch (Exception e) {
      System.out.println("Error writing file for Reviews: " + e.getMessage());
  }
}



/*public LinkedList<Reviews> searchReviewsByProduct(int productId) {
    LinkedList<Reviews> out = new LinkedList<Reviews>();
    if (reviews.empty()) return out;
    reviews.findfirst();
    for (int i = 0; i < reviews.size(); i++) {
        Reviews r = reviews.retrieve();
        if (r.getProductID() == productId) appendToEnd(out, r);
        if (reviews.last()) break;
        reviews.findnext();
    }
    return out;
}

private void appendToEnd(LinkedList<Reviews> list, Reviews r) {
    if (list.empty()) {
        list.add(r);
    } else {
        list.findfirst();
        while (!list.last()) list.findnext();
        list.add(r);
    }
}*/

}



