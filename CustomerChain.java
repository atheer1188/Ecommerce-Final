package Phase2;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class CustomerChain {

public static Scanner read = new Scanner(System.in);
public static AVLTree<Customers> customers = new AVLTree<Customers>();
 
public AVLTree<Customers> getcustomers()
{
	return customers;
}



public CustomerChain(String fileName) {

    try {
        File f = new File(fileName);
        Scanner scan = new Scanner(f);
        String line =scan.nextLine(); // skip header

        while (scan.hasNext()) {
            line = scan.nextLine();
            String [] data = line.split(",");
            Customers c = new Customers(Integer.parseInt(data[0]) , data[1] , data[2]);
            customers.insert(c.getCustomersId() , c);
        }
        scan.close();
        System.out.println("Customers loaded successfully!");
    } catch (Exception e) {
        System.out.println("Error while loading Custeomers: " + e.getMessage());
    }
}

//=============================================================================
public void registerCustomer() {
	
	System.out.println("Please enter the customers ID:");//1
	int cusid =read.nextInt();//1
	//check if ID exists
	while(customers.findkey(cusid)) {//O(c)
	    System.out.println("Customer ID: " + cusid+" already exists, Please enter a new Id");//O(c)
	    cusid =read.nextInt();//O(c)
	}
	read.nextLine();//clear//1
	System.out.println("Enter customers name: ");//1
	String name = read.nextLine();
	
	
	System.out.println("Enter customers Email : ");
	String email = read.nextLine();
	
	Customers newcustomer = new Customers(cusid , name , email);

	customers.insert(cusid, newcustomer);
	System.out.println("Registeration complete!");
	}

//==============================================================================
public void viewOrderHistory() {
    if(customers.empty()) {
        System.out.println("No customer data is available");
       
    }
    
    System.out.println("Enter Customer ID:");    
    int id = read.nextInt();
    
    if(customers.findkey(id)) {  
       
        Customers customer = customers.retrieve();
        AVLTree<Order> orders = customer.getOrders();
        
        if(orders.empty()) {
            System.out.println("There is no past order from Customer ID: "+customer.getCustomersId());
        } else {
        	 System.out.println("==============================");    
             System.out.println("Orders History for "+customer.getName());    
             System.out.println("==============================");    

            //copy nodes in linked list 
            LinkedList<Order> orderLL = orders.inOrderTrverse();
            orderLL.findfirst();
            for(int i = 0; i < orderLL.size(); i++) {//Print the link list of orders
            	orderLL.retrieve().display();
                System.out.println("-------------------");
                if(!orderLL.last()) orderLL.findnext();
            }
        }
    } else {
        System.out.println("Customer ID doesn't Exist");
    }
}
//==============================================================================
private void linkOrderToCustomer(Order orderObj) {
    if (orderObj == null) {
        System.out.println("Cannot link null order");
        return;
    }

    AVLTree<Customers> tree = CustomerChain.customers;

    if (tree.empty()) {
        System.out.println("No customers available to link order");
        return;
    }

    // Use ExtractKeyData to find the customer
    Customers currentCustomer = tree.ExtractKeyData(orderObj.getCustomerId());
    
    if (currentCustomer != null) {
        currentCustomer.addOrder(orderObj);
        System.out.println("Successfully linked order " + orderObj.getOrderId() + 
                          " to customer " + currentCustomer.getName() + 
                          " (ID: " + currentCustomer.getCustomersId() + ")");
    } else {
        System.out.println("Warning: Customer ID " + orderObj.getCustomerId() + 
                          " not found for order " + orderObj.getOrderId());
    }
}
//==============================================================================
	public Customers searchCustomerById() {
		if(customers.empty()) {
			System.out.println("No customers");
			return null;
		}
		else {
		System.out.println("Enter customers ID");
		int cusID = read.nextInt();
			if(customers.findkey(cusID)) {
				System.out.println("=======================");
				System.out.println("Customers Information");
				System.out.println("=======================");
				System.out.println(customers.retrieve());
				return customers.retrieve();
			}
		}
		System.out.println("customers ID Doesnt Exist");
		return null;

	}
//==============================================================================	
private Customers[] convertListToArray(LinkedList<Customers> list) {
	int size = list.size();//size for the array
	Customers [] array = new Customers[size]; // initialize the array
	list.findfirst();
	for(int i = 0 ; i< size ; i++) {
		array[i]= list.retrieve();//print value of node in the array
		if(!list.last())//to make sure it doesnt point to null
			list.findnext();
	}	
	return array;	
}
//==============================================================================
//sort the array using Merge 
public static void mergeSortByName(Customers[] A , int l , int r) {
  	if(l >= r)
  		return;
  	int m = (l + r) /2;
  	mergeSortByName(A , l , m); // sort first half (left side)
  	mergeSortByName(A , m+1 , r); // sort second half (right side)
  	merge(A, l , m , r);//merge
  }

 private static void merge(Customers[] A , int l , int m , int r) {
	 Customers [] C = new Customers [r -l + 1];
  	int i = l , j =m+1 , k=0;
  	while(i <= m && j<=r) {
  		if(A[i].getName().compareToIgnoreCase(A[j].getName()) <= 0) {
  			C[k++] = A[i++];
  		}
  		else {
  			C[k++] = A[j++];
  		}
  	}
 
  	while(j <= r)
			C[k++] = A[j++];
  	while(i <= m)
  		C[k++] = A[i++];

  	for(k =0 ; k < C.length ; k++)
  		A[k+l] = C[k];   	
  }

//==============================================================================
//method that uses method helpers to print names in alphabetical order
public void ListCustomersInAlphabeticalOrder() {
	//insert all customer nodes from tree to list
	LinkedList<Customers> cusL = customers.inOrderTrverse();
	//convert it to array to sort it
	Customers[] cA =convertListToArray(cusL);
	//sort the array alphabetically using Merge
	 int r =cA.length-1;
	mergeSortByName(cA , 0 ,r);
	//print all the values of the sorted by Merge
	System.out.println("Names of customers in Alphabetical Order:");
	for(int i = 0; i < cA.length ; i++) {
		System.out.printf("%2d. %-20s | (ID: %d)%n", i+1, cA[i].getName(), cA[i].getCustomersId());	}
}

//********************************File Writing*************************************

public void writeCustomersToFile(String fileName) {
    try (PrintWriter Write = new PrintWriter(new FileWriter(fileName))) {

        LinkedList<Customers> Customerslist = customers.inOrderTrverse();
        if (Customerslist.empty()) return;

        Customerslist.findfirst();
        for (int i = 0; i < Customerslist.size(); i++) {
            Customers c = Customerslist.retrieve();
            Write.println(c.CSV());

            if (!Customerslist.last())
            	Customerslist.findnext();
        }

    } catch (Exception e) {
        System.out.println("Error writing file for Customer: " + e.getMessage());
    }
}















}
