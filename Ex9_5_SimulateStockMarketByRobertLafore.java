/*
Write a program that simulates a stock market.  The market consists of 15 individuals who buy and sell.  Individuals are created with a random amount
of cash and random amounts of each of three stocks: GOGO Software( GGS ), HighFlying Systems( HFS ), and Colsolidated Tomison ( CT ).
Each individual has a random opinion concerning the value of the stock of each of the three companies.  Use a loop to cycle through the simulation
and have each cycle represent one quarter of a year.  During each cycle each of the three companies posts an updated random estimate of the value
of its stock.  Those individuals who think stock is worth more attempt to buy additional shares from other individuals.  Those who think stock is worth
less attempt to sell their shares.  The price at which the stock is bought or sold in a given transaction is the square root of the product 
of the sellers notion of its worth and the buyers notion of its worth.  As you should expect buyers who lack sufficient funds cannot buy stock.
You should devise a suitable interface for the simulation, making it possible for the user to track results over time.
*/


import java.util.Scanner;
import java.security.SecureRandom;
import java.util.*;
import java.lang.*;
import java.io.FileNotFoundException;
import java.lang.SecurityException;
import java.util.Formatter;
import java.util.FormatterClosedException;
import java.util.NoSuchElementException;
import java.lang.IllegalStateException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;
import java.util.Arrays;



public class Ex9_5_SimulateStockMarketByRobertLafore
{
	

	public void createIndividualsWithRandomAmountOfCashUpTo5000Dollars( double[] fifteenIndividualsArrayStoringCashIn, SecureRandom generateRandomCashAmountsIn )
	{
		for ( int individuals = 0; individuals < fifteenIndividualsArrayStoringCashIn.length; individuals++ )
		{

            // generate cash from 500 to 5000
            double cashAmount = 500.0 + generateRandomCashAmountsIn.nextInt( 4501 );

            fifteenIndividualsArrayStoringCashIn[ individuals ] = cashAmount;
        }

    }


	public void createIndividualsWithRandomAmountOfEachStock( int[][] fifteenIndividualsHavingRandomNumberOfEachStockIn, SecureRandom generateRandomStocksFigureIn )
	{
		for ( int row = 0; row < fifteenIndividualsHavingRandomNumberOfEachStockIn.length; row++ )
		{
			for ( int column = 0; column < fifteenIndividualsHavingRandomNumberOfEachStockIn[row].length; column++ )
			{
                int stockFigure = generateRandomStocksFigureIn.nextInt( 101 );

                fifteenIndividualsHavingRandomNumberOfEachStockIn[ row ] [ column ] = stockFigure;
            }
        }
		
    }
	
	public void createIndividualsWithRandomOpinionsConcerningTheStockValue( double[][] fifteenIndividualsOpinionConcerningStockValueIn, double[] baseLinesIn, SecureRandom generateRandomOpinionsConcerningStockValueIn )
	{
		
		for ( int row = 0; row < fifteenIndividualsOpinionConcerningStockValueIn.length; row++ )
		{
			for ( int column = 0; column < fifteenIndividualsOpinionConcerningStockValueIn[row].length; column++ )
			{
                // The magic sentence: anchor +/- a random fraction up to $5.00
				
				double variance = ( generateRandomOpinionsConcerningStockValueIn.nextDouble() * 10 ) - 5.0;
                fifteenIndividualsOpinionConcerningStockValueIn[ row ] [ column ] = baseLinesIn[ column ] + variance;
            }
        }
	
    }
	
	
	public void actionSimulateStockMarket()
	{

        SecureRandom generateRandomCashAmounts = new SecureRandom();
        SecureRandom generateRandomStocksFigure = new SecureRandom();
		SecureRandom generateRandomOpinionsConcerningStockValue = new SecureRandom();
		
		
		double[] fifteenIndividualsArrayStoringCash = new double[ 15 ];
		int[][] fifteenIndividualsHavingRandomNumberOfEachStock = new int[ 15 ] [ 3 ];
		double[][] fifteenIndividualsOpinionConcerningStockValue = new double[ 15 ] [ 3 ];
		
		// Establish an intelligent starting market price for each company

        // index: 0 = GGS $50, 1 = HFS $120.00, 2 = CT $15.50
		double[] currentMarketPrices = { 50.00, 120.00, 15.50 };
		
		// Tracks the market value history of all three companies across the simulation cycles
		// Rows equal to four quarters 1 year columns = 3 stocks ( GGS, HFS, CT )
		double[][] marketValueHistory = new double[ 4 ] [ 3 ];
		
		// tracks the total market capatilization total cash + total stock wealth of all 15 traders
		double[][] traderWealthHistory = new double[ 4 ] [ 15 ];
		
		
		
		
		createIndividualsWithRandomAmountOfCashUpTo5000Dollars( fifteenIndividualsArrayStoringCash, generateRandomCashAmounts );
		createIndividualsWithRandomAmountOfEachStock( fifteenIndividualsHavingRandomNumberOfEachStock, generateRandomStocksFigure );
        createIndividualsWithRandomOpinionsConcerningTheStockValue( fifteenIndividualsOpinionConcerningStockValue, currentMarketPrices,generateRandomOpinionsConcerningStockValue );
		
        // Simulation container engine four quarters
           SecureRandom marketFluctuationRand = new SecureRandom();
           for ( int quarter = 1; quarter <= 4; quarter++ )
           {
               // A. update corporate market estimates dynamically +/- $2.00
               for ( int stockIdx = 0; stockIdx < currentMarketPrices.length; stockIdx++ )
               {
                   double priceChange = ( marketFluctuationRand.nextDouble() * 4.0 ) - 2.00;
				   currentMarketPrices[ stockIdx ] += priceChange;
				   if ( currentMarketPrices[ stockIdx] < 1.0 )								// floor safety
					   currentMarketPrices[ stockIdx ] = 1.0;
			   }
			   
			   // B. Future placement slot The trading matching engine loops will go here
			   for ( int stockIdx = 0; stockIdx < 3; stockIdx++ )
			   {
				   for ( int b = 0; b < 15; b++ )												// buyer scanner
				   {
					   // Buyer thinks stock is worth more than corporate posted estimate
					   if ( fifteenIndividualsOpinionConcerningStockValue[ b ] [ stockIdx ] > currentMarketPrices[ stockIdx ] )
					   {
                           for ( int s = 0; s < 15; s++ )
                           {
                                if ( ( b != s ) && fifteenIndividualsOpinionConcerningStockValue[ s ] [ stockIdx ] < currentMarketPrices[ stockIdx ] )
                                {
                                    // verify seller has shares available
                                    if ( fifteenIndividualsHavingRandomNumberOfEachStock[ s ] [ stockIdx ] > 0 )
                                    {
                                        // Geometric mean calculation:square root of the product of the opinions
										double tradePrice = Math.sqrt( fifteenIndividualsOpinionConcerningStockValue[ b ] [ stockIdx ] * fifteenIndividualsOpinionConcerningStockValue[ s ] [ stockIdx ] ); 
                                        int sharesToTrade = 5; 							// trade in small blocks
  
                                        if ( fifteenIndividualsHavingRandomNumberOfEachStock[ s ][ stockIdx ] < sharesToTrade )
										{	
                                            sharesToTrade = fifteenIndividualsHavingRandomNumberOfEachStock[ s ] [ stockIdx ];
										}

                                        double totalCost = sharesToTrade * tradePrice;
                                        
										// cash liquidity verification
                                        if ( fifteenIndividualsArrayStoringCash [ b ] >= totalCost )
										{
                                            fifteenIndividualsArrayStoringCash[ b ] -= totalCost;
                                            fifteenIndividualsArrayStoringCash[ s ] += totalCost;
                                            fifteenIndividualsHavingRandomNumberOfEachStock[ b ] [ stockIdx ] += sharesToTrade;
                                            fifteenIndividualsHavingRandomNumberOfEachStock[ s ] [ stockIdx ] -= sharesToTrade;
											
											// break out of the seller scan loop do thid seller dosent get entirely drained
											// by all 14 other buyers in a single frame sweep
											
											break;
											
											
  										
										}
									}

                                }

						   }

					   }

				   }

			   }												// end of trading engine loops
			   
			   //C Save records to history matrices
			   for ( int s = 0;  s < 3; s++ )
			   {
				   marketValueHistory[ quarter - 1 ] [ s ] = currentMarketPrices[ s ];
			   }
			   
			   for ( int t = 0; t < 15; t++ )
			   {
				   double stockWealth = ( fifteenIndividualsHavingRandomNumberOfEachStock[ t ] [ 0 ] * currentMarketPrices[ 0 ] ) +
				                        ( fifteenIndividualsHavingRandomNumberOfEachStock[ t ] [ 1 ] * currentMarketPrices[ 1 ] ) +
										( fifteenIndividualsHavingRandomNumberOfEachStock[ t ] [ 2 ] * currentMarketPrices[ 2 ] );
									
                    traderWealthHistory[ quarter - 1 ] [ t ] = fifteenIndividualsArrayStoringCash[ t ] + stockWealth;
			   }

                                        										
			   
               // D. Render the interactive terminal screen stacking reports without clear commands
               System.out.println( "=".repeat( 80 ) );
               System.out.printf( "    Financial Market Report  Year 1 - quarter #%d  | 80 char grid%n", quarter );
               System.out.println( "=".repeat( 80 ) );
               System.out.printf( "BENCHMARKS -> [GGS: $%6.2f]  [HFS: $%6.2f]  [CT:$%6.2f]%n",
                   currentMarketPrices[ 0 ], currentMarketPrices[ 1 ], currentMarketPrices[ 2 ] );
               System.out.println( "=".repeat( 80 ) );
			   
			   // print the current status of the top traders as a sample look ahead
				   
		       for ( int row = 0; row < 3; row++ )
		       {
				   
			       System.out.printf( "Indiv #%02d | Cash:%7.2f | GGS%3d  | HSF:%3d  | CT:%3d  \n",
			       row + 1,
				   fifteenIndividualsArrayStoringCash[ row ],
				   fifteenIndividualsHavingRandomNumberOfEachStock[ row ][ 0 ],
				   fifteenIndividualsHavingRandomNumberOfEachStock[ row ][ 1 ],
				   fifteenIndividualsHavingRandomNumberOfEachStock[ row ][ 2 ] );
				   
				
			   }
               System.out.println( "=".repeat( 80 ) );
			   
			   System.out.println( "   Reviewing Quarter Data......Simulation advances automatically after 15 seconds" );
			   
               System.out.println( "=".repeat( 80 ) );
			   
               // D the time delay engine pauses the console engine automatically for 3 seconds
               try
               {
                   Thread.sleep( 15000 );
			   }
               catch ( InterruptedException e )
               {
                   Thread.currentThread().interrupt();
               }

		   }
		   
		   // Post simulation historical trend summary report engine
		   System.out.println( "=".repeat( 80 ) );
		   System.out.println( "SIMULATION COMPLETE: FOUR QUARTERS ACCUMULATED HISTORIC TRENDS" );
		   System.out.println( "=".repeat( 80 ) );
		   System.out.println( "QUARTER | GOGO SOFTWARE ( GGS ) | HIGHFLYING ( HFS ) | Cons. Tomison( CT )" );
		   System.out.println( "=".repeat( 80 ) );

           for ( int q = 0; q < 4; q++ )
           {
 
               System.out.printf( "  Q%d    |      $%6.2f         |     $%6.2f      |     $%6.2f%n",
                       q + 1, marketValueHistory[ q ] [ 0 ], marketValueHistory[ q ] [ 1 ], marketValueHistory[ q ] [ 2 ] );			   
					   
		   }

		   System.out.println( "=".repeat( 80 ) );
           		   
		   
		
    }

	public static void main( String[] args )
	{

		Ex9_5_SimulateStockMarketByRobertLafore simulateStock = new Ex9_5_SimulateStockMarketByRobertLafore();
		simulateStock.actionSimulateStockMarket();
		
		
		
		
		
		
	}



}    					// end class





