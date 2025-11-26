package Phase2;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

import Phase2.AVLTree.AVLNode;


public class ProductChain {
	
	private AVLTree<Products> ProductChain;
	
	 public ProductChain() {
	        ProductChain = new AVLTree<Products>();
	    }
	
	 //constructer
	 public ProductChain(String fileName) {
	        ProductChain = new AVLTree<Products>();
	        if (fileName != null && !fileName.trim().isEmpty()) {
	            readProductsFromFile(fileName);
	        }
	    }
	 
	 public AVLTree<Products> getProductChain(){
		 return ProductChain;
	 }
	 
	 
	 public static Products convertLineToProduct(String line) {
	        try {
	            String[] data = line.split(",");
	            if (data.length < 4) return null;

	            int productId = Integer.parseInt(data[0].trim().replace("\"", ""));
	            String name    = data[1].trim().replace("\"", "");
	            double price   = Double.parseDouble(data[2].trim());
	            int stock      = Integer.parseInt(data[3].trim());

	            return new Products(productId, name, price, stock);
	        } catch (Exception e) {
	            System.out.println("Error in product line: " + line);
	            return null;
	        }
	    }

	 
	 
	    public void readProductsFromFile(String fileName) {
	        try {
	            File f = new File(fileName);
	            Scanner scan = new Scanner(f);

	            if (scan.hasNextLine()) scan.nextLine(); // skip header

	            while (scan.hasNextLine()) {
	                String line = scan.nextLine().trim();
	                if (line.equals("")) continue;

	                Products p = convertLineToProduct(line);
	                if (p != null) {
	                    addProduct(p); 
	                }
	            }

	            scan.close();
	            System.out.println("Products loaded successfully!");

	        } catch (Exception e) {
	            System.out.println("Error while loading products: " + e.getMessage());
	        }
	    }
	    
	    
	    
	    
	    
	    //-------------------------------------------------------------------------------

	    public boolean addProduct(Products p) {
	        if (p == null) 			
	        	return false;
	        int id = p.getProductId();

	       
	        
	        if(ProductChain.insert(id, p)) {      //already checks for duplicates
	        	//System.out.println("Product added successfully!");
	        	return true; }
	        	else {
		        	//System.out.println("Couldn't add your product :( try again");
		        	return false; }
	        		
	        	}
	    
	    //-------------------------------------------------------------------------------
	    
	    public boolean remove(int id) { //assuming it exsists (Check in main)
	    			
	    	if(ProductChain.removeKey(id)) {
	    		System.out.print("Product deleted successfully!");
	    		return true;
	    	}
	    	else return false;
	    	
	    }
	    
	    //-------------------------------------------------------------------------------
	    
	    public boolean updateProduct(int id, String newName, double newPrice, int newStck) {
	        Products p = search(id);
	        if (p == null) {
	            System.out.println("Product not found");
	            return false;
	        }
	        p.setName(newName);
	        p.setPrice(newPrice);
	        p.setStock(newStck);
	        System.out.println("Product updated successfully");
	        return true;
	    }
	    
	    //-------------------------------------------------------------------------------
	    //needs to be checked
	    public Products search(int id) {
	        if (ProductChain.empty()) {
	        	System.out.println("There is No Products");
	        	return null;
	        	}
	        
	        Products p = ProductChain.ExtractKeyData(id);
	        return p;
	      
	    }
	    
	    //-------------------------------------------------------------------------------
	    public Products search(String name) {
	    	 if (ProductChain.empty()) {
		        	System.out.println("There is No Products");
		        	return null;
		        	}
	    	 
	    	 //list of all products O(p)
	    	 LinkedList<Products> Products = ProductChain.inOrderTrverse();
	    	 
	    	 Products p = null;
	    	 Products.findfirst();
	    	 while(!Products.last()) {
	    		 if(Products.retrieve().getName().equalsIgnoreCase(name)) {
	    			 p = Products.retrieve();
	    			 break; 
	    			 }
	    		 Products.findnext();
	    	 }
	    	 // one more time for last
	    	 if(Products.retrieve().getName().equalsIgnoreCase(name)) 
    			 p = Products.retrieve();
	    	 
	    	 return p;	 
	    }
	    //-------------------------------------------------------------------------------
	    
	    public boolean searchProductId(int id) {
	        if (ProductChain.empty()) {
	        	return false;
	        	}
	        
	         return ProductChain.findkey(id);
	    }
	    
	    //-------------------------------------------------------------------------------

	    public void addReviewToProduct(int Pid, Reviews r) {
	        Products p = search(Pid);
	        if (p != null) {
	            p.addReview(r);
	        }
	    }
	    
	    //-------------------------------------------------------------------------------

	  
	    
	    public LinkedList<Products> TrackOutOfStock(){
	    	return ProductChain.inOrderOOS();
	    }
	    
	   	
	    
	    //-------------------------------------------------------------------------------

	    public Reviews[] SortReviewsByRating(int ProductID){
	        Products p = search(ProductID);
	        if (p == null) {
	            return new Reviews[0]; // Return empty array if product not found
	        }
	        
	        LinkedList<Reviews> reviews = p.getReviews();
	        
	        // Check if reviews are empty
	        if (reviews.empty()) {
	            return new Reviews[0];
	        }
	        
	        Reviews[] RevArray = new Reviews[reviews.size()];  // convert to array for sorting
	        
	        reviews.findfirst();
	        for(int i = 0; i < reviews.size(); i++) {
	            RevArray[i] = reviews.retrieve();
	            
	            if(reviews.last())
	                break;
	            reviews.findnext();
	        } //end conversion
	        
	        mergeSortByRating(RevArray, 0, RevArray.length - 1);
	        return RevArray;
	    }

	    // Merge sort for reviews by rating (descending - highest first)
	    public void mergeSortByRating(Reviews[] A, int l, int r) {
	        if (l >= r) return;
	        
	        int m = (l + r) / 2;
	        mergeSortByRating(A, l, m);
	        mergeSortByRating(A, m + 1, r);
	        mergeByRating(A, l, m, r);
	    }

	    private void mergeByRating(Reviews[] A, int l, int m, int r) {
	        Reviews[] B = new Reviews[r - l + 1];
	        int i = l, j = m + 1, k = 0;
	        
	        while (i <= m && j <= r) {
	            // Descending order: higher ratings first
	            if (A[i].getRating() >= A[j].getRating()) {
	                B[k++] = A[i++];
	            } else {
	                B[k++] = A[j++];
	            }
	        }
	        
	        while (i <= m) B[k++] = A[i++];
	        while (j <= r) B[k++] = A[j++];
	        
	        for (k = 0; k < B.length; k++) {
	            A[l + k] = B[k];
	        }
	    }
	    //----------------------------Sort By Customer ID--------------------------------
	    public Reviews[] SortReviewsByCustomerID(int ProductID){
	        Products p = search(ProductID);
	        if (p == null) {
	            return new Reviews[0]; // Return empty array if product not found
	        }
	        
	        LinkedList<Reviews> reviews = p.getReviews();
	        
	        // Check if reviews are empty
	        if (reviews.empty()) {
	            return new Reviews[0];
	        }
	        
	        Reviews[] RevArray = new Reviews[reviews.size()];  // convert to array for sorting
	        
	        reviews.findfirst();
	        for(int i = 0; i < reviews.size(); i++) {
	            RevArray[i] = reviews.retrieve();
	            
	            if(reviews.last())
	                break;
	            reviews.findnext();
	        } //end conversion
	        
	        mergeSortByCustomerID(RevArray, 0, RevArray.length - 1);
	        return RevArray;
	    }

	    // Merge sort for reviews by customer ID (ascending)
	    public void mergeSortByCustomerID(Reviews[] A, int l, int r) {
	        if (l >= r) return;
	        
	        int m = (l + r) / 2;
	        mergeSortByCustomerID(A, l, m);
	        mergeSortByCustomerID(A, m + 1, r);
	        mergeByCustomerID(A, l, m, r);
	    }

	    private void mergeByCustomerID(Reviews[] A, int l, int m, int r) {
	        Reviews[] B = new Reviews[r - l + 1];
	        int i = l, j = m + 1, k = 0;
	        
	        while (i <= m && j <= r) {
	            // Ascending order: lower customer IDs first
	            if (A[i].getCustomerID() <= A[j].getCustomerID()) {
	                B[k++] = A[i++];
	            } else {
	                B[k++] = A[j++];
	            }
	        }
	        
	        while (i <= m) B[k++] = A[i++];
	        while (j <= r) B[k++] = A[j++];
	        
	        for (k = 0; k < B.length; k++) {
	            A[l + k] = B[k];
	        }
	    }

	 
	    //-------------------------------------------------------------------------------
	    
	    public LinkedList<Products> rangeQueryByPrice(double minPrice, double maxPrice) {
	    	
	    	 LinkedList<Products> Products = ProductChain.inOrderTrverse();
	        LinkedList<Products> results = new LinkedList<Products>();
	        
	        Products.findfirst();
	        for (int i = 0; i < Products.size(); i++) {
	            Products p = Products.retrieve();
	            if (p.getPrice() >= minPrice && p.getPrice() <= maxPrice) {
	                results.add(p);
	            }
	            if (Products.last())
	            	break;
	            Products.findnext();
	        }
	        if(results.empty())
	        	System.out.println("There are No products that fall in that range of price");
	        return results;
	    }	    
	    
	    public double getAverageRating(Products pro) {
	          

	         LinkedList<Reviews> ReveiwsForProduct = pro.getReviews();
	          if(ReveiwsForProduct.empty()) return 0;
	          double sum = 0;//1
	          int count =0;//1
	          ReveiwsForProduct.findfirst();
	          for(int i=0; i<ReveiwsForProduct.size(); i++){
	              {
	                  sum += ReveiwsForProduct.retrieve().getRating();
	                  count++;
	                  if(i<ReveiwsForProduct.size()-1)
	                	  ReveiwsForProduct.findnext(); 
	                 }
	                
	                       
	              }  
	           if(count == 0) return 0;
	          return sum / count;
	      }
	    
	    //-------------------------------------------------------------------------------

	//edit review left
	    //-------------------------------------------------------------------------------

//******************convert List of Products to Array***************************
	
	    private Products[] convertListToArray(LinkedList<Products> list) {
	    	int size = list.size();//size for the array
	    	Products [] array = new Products[size]; // initialize the array
	    	list.findfirst();
	    	for(int i = 0 ; i< size ; i++) {
	    		array[i]= list.retrieve();//print value of node in the array
	    		if(!list.last())//to make sure it doesnt point to null
	    			list.findnext();
	    	}	
	    	return array;	
	    }

	 
	    
	 //******************Sort By Merge Sort(For most reviewed)******************************************
	      public static void mergeSort(Products[] A , int l , int r) {
	    	if(l >= r)
	    		return;
	    	int m = (l + r) /2;
	    	mergeSort(A , l , m); // sort first half (left side)
	    	mergeSort(A , m+1 , r); // sort second half (right side)
	    	merge(A, l , m , r);//merge
	    }
	 
	   private static void merge(Products[] A , int l , int m , int r) {
	    	Products [] P = new Products [r -l + 1];
	    	int i = l , j =m+1 , k=0;
	    	while(i <= m && j<=r) {
	    		if(A[i].reviews.size() >= A[j].reviews.size()) {//sorts from most reviewed to least
	    			P[k++] = A[i++];
	    		}
	    		else {
	    			P[k++] = A[j++];
	    		}
	    	}
	   
	    	while(j <= r)
    			P[k++] = A[j++];
	    	while(i <= m)
    			P[k++] = A[i++];
	  
	    	for(k =0 ; k < P.length ; k++)
	    		A[k+l] = P[k];   	
	    }

	  //******************Top 3 Most Rated Products************************************
	   public void Top3MostRatedProducts() {

	    	LinkedList<Products> p = ProductChain.inOrderTrverse();//list all nodes from tree to linked list
	    	Products[] pA = convertListToArray(p);//Convert list of products to Array 
	    	 int r =pA.length-1;
	    	mergeSort(pA , 0 , r);
	    	
	    	//Print First Three elements of array with are the highest
	    	System.out.println("Top Three Most Reviewed Products:");
	    	for(int b=0; b<3 ; b++) {
		    	System.out.println(pA[b]+", Number Of Reviews: " +pA[b].getReviews().size());
	    	}    	
	    }
	   
		 //******************Sort By Merge Sort(For Highest reviewed)******************************************
	      public static void mergeSortHighest(Products[] A , int l , int r) {
	    	if(l >= r)
	    		return;
	    	int m = (l + r) /2;
	    	mergeSortHighest(A , l , m); // sort first half (left side)
	    	mergeSortHighest(A , m+1 , r); // sort second half (right side)
	    	mergeHighest(A, l , m , r);//merge
	    }
	 
	   private static void mergeHighest(Products[] A , int l , int m , int r) {
	    	Products [] P = new Products [r -l + 1];
	    	int i = l , j =m+1 , k=0;
	    	while(i <= m && j<=r) {
	    		if(A[i].getAverageRating() >= A[j].getAverageRating()) {//sorts from Highest reviewes to lowest
	    			P[k++] = A[i++];
	    		}
	    		else {
	    			P[k++] = A[j++];
	    		}
	    	}
	   
	    	while(j <= r)
 			P[k++] = A[j++];
	    	while(i <= m)
 			P[k++] = A[i++];
	  
	    	for(k =0 ; k < P.length ; k++)
	    		A[k+l] = P[k];   	
	    }
		  //******************Top 3 Highest Rated Products************************************
	   public void Top3HighestRatedProducts() {

	    	LinkedList<Products> p = ProductChain.inOrderTrverse();//list all nodes from tree to linked list
	    	Products[] pA = convertListToArray(p);//Convert list of products to Array 
	    	 int r =pA.length-1;
	    	 mergeSortHighest(pA , 0 , r);
	    	
	    	//Print First Three elements of array with are the highest
	    	System.out.println("Top Three Highest Reviewed Products:");
	    	for(int b=0; b<3 ; b++) {
		    	System.out.println(pA[b]+", Average Rating: "+ pA[b].getAverageRating());
	    	}    	
	    }
	    
	   
	 //********************************File Writing*************************************
	   public void writeCustomersToFile(String fileName) {
		    try (PrintWriter Write = new PrintWriter(new FileWriter(fileName))) {

		        LinkedList<Products> Productslist = ProductChain.inOrderTrverse();
		        if (Productslist.empty()) return;

		        Productslist.findfirst();
		        for (int i = 0; i < Productslist.size(); i++) {
		            Products product = Productslist.retrieve();
		            Write.println(product.CSV());
		            
		            if (!Productslist.last())
		            	Productslist.findnext();
		        }

		    } catch (Exception e) {
		        System.out.println("error writing file for Product: " + e.getMessage());
		    }
		}
	    
	    
	    
	    }// end class
	    


	 






