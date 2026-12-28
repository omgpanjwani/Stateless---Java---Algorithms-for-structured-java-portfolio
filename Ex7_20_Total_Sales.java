/*

Ex 7- 20 Total Sales
Use a two dimensional array to solve the following problem: A company has four salespeople 1 to 4 who sell five different
products 1 to 5 Once a day each salesperson passes in a slip for each type of product sold.
Each slip contains the following: a the salesperson number, b the product number, c the total dollar value of the product
sold that day.
thus each salesperson passes in between 0 and 5 sales slips per day.  Assume that the information from all the slips for
last month is available write an application that will read all this information for last months sales and summarize the total
sales by salesperson and by product
all total should be stored in a two dimensional array sales after processing all the information for last month display
the result in tabular format with each column representing a salesperson and each row representing a particular product
cross total each row to get the total sales of each product for last month cross total each column to get the
total sales by salesperson for last month your output should include those cross totals to the right of the totaled rows
and to the bottom of the totaled columns
*/






import java.util.*;
import java.util.Scanner;
import java.security.SecureRandom;



public class Ex7_20_Total_Sales
{
        		
    // This method generates amount as random double and stores in 2 d array amount the actual amount
	// and two one d array are used as indices in two d array



	public void addTheRowTotalIndependently( double[] addTheRowTotalIndependentArray, double[][] amountsArrayToStoreGeneratedAmountForEachSalesPersonEachProductIn )
    {
        double rowSum;
		
        for ( int row = 0; row < amountsArrayToStoreGeneratedAmountForEachSalesPersonEachProductIn.length; row++ )
        {
            rowSum = 0.0;
			
		    for ( int column = 0; column < amountsArrayToStoreGeneratedAmountForEachSalesPersonEachProductIn[ row ].length; column++ )
			{	
				rowSum += amountsArrayToStoreGeneratedAmountForEachSalesPersonEachProductIn[ row ][ column ];
			}
            
            addTheRowTotalIndependentArray[ row ] = rowSum;
        }

    }

	

           


    public void printTheOriginalSalesPersonNumbersTheProductsNumbersAndTheAmountsInTabularFormat( double[][] amountsArrayToStoreGeneratedAmountForEachSalesPersonEachProductIn, double[] addTheRowTotalIndependentArrayIn )
	{
		
	
        System.out.println();
		System.out.printf( "%-10s%-10s%-12s%-10s%-10s%-10s%-10s%-10s","Day", "SalesMan", "Prod 1", "Prod 2", "Prod 3", "Prod 4", "Prod 5", "Amount" );
		
		
        
        System.out.println();
		
		
		for ( int day = 0; day < 1; day++ )
		{
            
			for ( int salesPerson = 0; salesPerson < 4; salesPerson++ )
			{	
    
            	System.out.printf( " %d", day + 1 );
	
              	System.out.printf( "%13d", salesPerson + 1 );
				
				for ( int products = 0; products < 5; products++ )
				{
                    System.out.printf( "%11.2f", amountsArrayToStoreGeneratedAmountForEachSalesPersonEachProductIn[ salesPerson ] [ products ] );
                }
                
                System.out.printf( "%10.2f", addTheRowTotalIndependentArrayIn[ salesPerson ] );
				
				System.out.println();
					
					
            }
        }
		
    }






    public void displayTheOriginalSalesPersonNumbersTheProductsNumbersAndTheAmounts( int[] salesPersonsArrayToStoreSalesPersonsNumberBetween1And4In, int[] productsArrayToStoreProductsNumberBetween1And5In, double[][] amountsArrayToStoreGeneratedAmountForEachSalesPersonEachProductIn )
	{
		
	
        System.out.println();
		
		int printCounter = 0;
		
		for ( int day = 0; day < 1; day++ )
		{
			
			for ( int salesPerson = 0; salesPerson < 4; salesPerson++ )
			{	
				
    			for ( int products = 0; products < 5; products++ )
				{
                    System.out.printf( "%10d%10d%10d%10.2f", day + 1, salesPersonsArrayToStoreSalesPersonsNumberBetween1And4In[printCounter], productsArrayToStoreProductsNumberBetween1And5In[printCounter], amountsArrayToStoreGeneratedAmountForEachSalesPersonEachProductIn[ salesPerson ] [ products ] );
					
					
					
				
				    System.out.println();
                    printCounter++;
                }
				
            }
        }
		
    }
	
    public void generateAndStoreSalesPersonNumberProductNumberAndAmount( int[] salesPersonsArrayToStoreSalesPersonsNumberBetween1And4In, int[] productsArrayToStoreProductsNumberBetween1And5In, double[][] amountsArrayToStoreGeneratedAmountForEachSalesPersonEachProductIn, SecureRandom generateRandomNumberIn )
	{
		
	
	    int counter = -1;							// It is used as an index for one d array to store sales person and product as row and column
		
		
		for ( int days = 0; days < 1; days++ )
		{
			
			for ( int salesPerson = 0; salesPerson < 4; salesPerson++ )
			{	
				for ( int products = 0; products < 5; products++ )
				{
                    double amount = generateRandomNumberIn.nextInt( 100001 ) / 100.00;			// generate amount between 0 and 1000
					
                    counter++;

                    salesPersonsArrayToStoreSalesPersonsNumberBetween1And4In[ counter ] = salesPerson;
                    productsArrayToStoreProductsNumberBetween1And5In[ counter ] = products;
                    amountsArrayToStoreGeneratedAmountForEachSalesPersonEachProductIn[ salesPerson ] [ products ] = amount;


				}
			}
        }
	
    }
	
	public void processTotalSales()
	{
		
		
		Scanner input = new Scanner( System.in );
        SecureRandom generateRandomNumber = new SecureRandom();
		
		double[] [] totalSalesArrayToStoreTotalSalesAmounts = new double[ 4 ] [ 5 ];

        int[] salesPersonsArrayToStoreSalesPersonsNumberBetween1And4 = new int[ 1 * 4 * 5 ];
        int[] productsArrayToStoreProductsNumberBetween1And5 = new int[ 1 * 4 * 5 ];
        double[][] amountsArrayToStoreGeneratedAmountForEachSalesPersonEachProduct = new double[ 4 ] [ 5 ];
		
		double[] addTheRowTotalIndependentArray = new double [ 4 ];
		
		generateAndStoreSalesPersonNumberProductNumberAndAmount( salesPersonsArrayToStoreSalesPersonsNumberBetween1And4, productsArrayToStoreProductsNumberBetween1And5, amountsArrayToStoreGeneratedAmountForEachSalesPersonEachProduct, generateRandomNumber );
		displayTheOriginalSalesPersonNumbersTheProductsNumbersAndTheAmounts( salesPersonsArrayToStoreSalesPersonsNumberBetween1And4, productsArrayToStoreProductsNumberBetween1And5, amountsArrayToStoreGeneratedAmountForEachSalesPersonEachProduct );
		addTheRowTotalIndependently( addTheRowTotalIndependentArray, amountsArrayToStoreGeneratedAmountForEachSalesPersonEachProduct );
		printTheOriginalSalesPersonNumbersTheProductsNumbersAndTheAmountsInTabularFormat( amountsArrayToStoreGeneratedAmountForEachSalesPersonEachProduct, addTheRowTotalIndependentArray );
		
		
		
    }
	
	
	

	public static void main( String[] args )
	{
		Ex7_20_Total_Sales totalSalesObject = new Ex7_20_Total_Sales();
		totalSalesObject.processTotalSales();
		
	}




}					// end class

