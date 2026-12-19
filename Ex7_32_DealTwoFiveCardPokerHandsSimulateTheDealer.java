
import java.util.Scanner;
import java.security.SecureRandom;
import java.util.*;
import java.lang.*;

public class Ex7_32_DealTwoFiveCardPokerHandsSimulateTheDealer
{

    public void loadTheDeckOfCardsWithFiftyTwoCards( String[] cardFacesIn, String[] cardSuitsIn, String[][] deckOfCardsArrayWithFacesAndSuitsIn )
	{

        int deckCounter = 0;
		

        for ( int cardSuit = 0; cardSuit < 4; cardSuit++ )
        {

            for ( int cardFace = 0; cardFace < 13; cardFace++ )
            {
				
				deckOfCardsArrayWithFacesAndSuitsIn[ deckCounter ] [ 0 ] = cardFacesIn[ cardFace ];
				deckOfCardsArrayWithFacesAndSuitsIn[ deckCounter ] [ 1 ] = cardSuitsIn[ cardSuit ];
		       
                deckCounter++;

				
			}
        }
		
    }
	
	public void shuffleTheDeckWithFiftyTwoCards( String[][] deckOfCardsArrayWithFacesAndSuitsIn, SecureRandom generateRandomNumberIn )
	{
		
		
		
		for ( int card = 0; card < deckOfCardsArrayWithFacesAndSuitsIn.length; card++ )
		{

            int randomNumberBetween0And51 = generateRandomNumberIn.nextInt( deckOfCardsArrayWithFacesAndSuitsIn.length );
			
		    String tempFace = deckOfCardsArrayWithFacesAndSuitsIn[ card ] [ 0 ];
            deckOfCardsArrayWithFacesAndSuitsIn[ card ] [ 0 ] = deckOfCardsArrayWithFacesAndSuitsIn[ randomNumberBetween0And51 ] [ 0 ];
            deckOfCardsArrayWithFacesAndSuitsIn[ randomNumberBetween0And51 ] [ 0 ] = tempFace;

		    String tempSuit = deckOfCardsArrayWithFacesAndSuitsIn[ card ] [ 1 ];
            deckOfCardsArrayWithFacesAndSuitsIn[ card ] [ 1 ] = deckOfCardsArrayWithFacesAndSuitsIn[ randomNumberBetween0And51 ] [ 1 ];
            deckOfCardsArrayWithFacesAndSuitsIn[ randomNumberBetween0And51 ] [ 1 ] = tempSuit;
		
        }
		
		
	}
	
	

    public void dealAFiveCardPokerHandAsA2DArray( String[][] deckOfCardsArrayWithFacesAndSuitsIn, String[][] holdAFiveCardPokerHandIn, int startTheHandAtParticularIndexIn )
	{
		
		for ( int eachCard = 0; eachCard < 5; eachCard++ )
		{
			String face = deckOfCardsArrayWithFacesAndSuitsIn[ startTheHandAtParticularIndexIn + eachCard ] [ 0 ];
			String suit = deckOfCardsArrayWithFacesAndSuitsIn[ startTheHandAtParticularIndexIn + eachCard ] [ 1 ];
			
			holdAFiveCardPokerHandIn[  eachCard ] [ 0 ] = face;
			holdAFiveCardPokerHandIn[  eachCard ] [ 1 ] = suit;

        }
		
	}

    
    public void printAFiveCardPokerHand( String[][] holdAFiveCardPokerHandIn, int numberOfThePlayer )  	
    {

	    System.out.printf( "Player %d poker hand dealt successfully\n", numberOfThePlayer );
        System.out.println();
		

		for ( int eachCard = 0; eachCard < holdAFiveCardPokerHandIn.length; eachCard++ )
        {
			System.out.printf( "Card %d: %s of %s\n", eachCard + 1, holdAFiveCardPokerHandIn[ eachCard ] [ 0 ], holdAFiveCardPokerHandIn[ eachCard ] [ 1 ] );
			
		}

    }
	
			
	public void	evaluatingWhatTheHandContains( String[][] holdAFiveCardPokerHandOneIn, String[][] holdAFiveCardPokerHandTwoIn, String[] cardFacesIn, String[] cardSuitsIn, String[][] deckOfCardsArrayWithFacesAndSuitsIn )
	{
		int[] faceFrequencyArrayCountsFacesPlayer1 = new int[ 13 ];
		int[] suitFrequencyArrayCountsSuitsPlayer1 = new int[ 4 ];

		int[] faceFrequencyArrayCountsFacesPlayer2 = new int[ 13 ];
		int[] suitFrequencyArrayCountsSuitsPlayer2 = new int[ 4 ];
		
		int player1Score = -1;
		int player2Score = -1;



        int[] startingIndexToWithDrawCard = { 10 };
		
        String resetColor = "\u001B[0m";
		String redColor = "\u001B[31m";
		String yellowColor = "\u001B[33m";
		

        System.out.println( "===Round 1 initial deal===" );
		System.out.println( "Player 1 hand:" );
		



		for ( int eachCard = 0; eachCard < holdAFiveCardPokerHandOneIn.length; eachCard++ )
        {
			System.out.printf( "%d: %s of %s  ", eachCard + 1, holdAFiveCardPokerHandOneIn[ eachCard ] [ 0 ], holdAFiveCardPokerHandOneIn[ eachCard ] [ 1 ] );
			
		}

	
        System.out.println();
		
		System.out.println( "Dealer ( Player 2 ) hand:" );
		
		
	    for ( int eachCard = 0; eachCard < holdAFiveCardPokerHandTwoIn.length; eachCard++ )
        {
			System.out.printf( "%d: %s of %s  ", eachCard + 1, holdAFiveCardPokerHandTwoIn[ eachCard ] [ 0 ], holdAFiveCardPokerHandTwoIn[ eachCard ] [ 1 ] );
			
			
		}

        System.out.println();
		
        System.out.println( "=======================");
		



   
         System.out.println();


	  


        for ( int eachCard = 0; eachCard < holdAFiveCardPokerHandOneIn.length; eachCard++ )
		{
			int faceIndex = convertFaceStringToNumericalValue( holdAFiveCardPokerHandOneIn[ eachCard ] [ 0 ], cardFacesIn );
			faceFrequencyArrayCountsFacesPlayer1[ faceIndex ]++;
			
		}
		
		
        for ( int eachCard = 0; eachCard < holdAFiveCardPokerHandOneIn.length; eachCard++ )
		{
			int suitIndex = convertSuitStringToNumericalValue( holdAFiveCardPokerHandOneIn[ eachCard ] [ 1 ], cardSuitsIn );
			suitFrequencyArrayCountsSuitsPlayer1[ suitIndex ]++;
			
		}
		

		
		
		
//		System.out.println();
		
		
        player1Score = returnTheBaseHandScore( faceFrequencyArrayCountsFacesPlayer1, suitFrequencyArrayCountsSuitsPlayer1 );
		
/*

		
		for ( int i = 0; i < faceFrequencyArrayCountsFacesPlayer1.length; i++ )
			System.out.printf( "%d ", faceFrequencyArrayCountsFacesPlayer1[ i ] );
		
		System.out.println();
		
*/


		System.out.printf( "Player 1 score: %d\n", player1Score );
		
		for ( int eachCard = 0; eachCard < holdAFiveCardPokerHandTwoIn.length; eachCard++ )
		{
			int faceIndex = convertFaceStringToNumericalValue( holdAFiveCardPokerHandTwoIn[ eachCard ] [ 0 ], cardFacesIn );
			faceFrequencyArrayCountsFacesPlayer2[ faceIndex ]++;
			
		}
		
		
        for ( int eachCard = 0; eachCard < holdAFiveCardPokerHandTwoIn.length; eachCard++ )
		{
			int suitIndex = convertSuitStringToNumericalValue( holdAFiveCardPokerHandTwoIn[ eachCard ] [ 1 ], cardSuitsIn );
			suitFrequencyArrayCountsSuitsPlayer2[ suitIndex ]++;
			
		}

        player2Score = returnTheBaseHandScore( faceFrequencyArrayCountsFacesPlayer2, suitFrequencyArrayCountsSuitsPlayer2 );
		
		
		// System.out.println();
		

/*

		
		for ( int i = 0; i < faceFrequencyArrayCountsFacesPlayer2.length; i++ )
			System.out.printf( "%d ", faceFrequencyArrayCountsFacesPlayer2[ i ] );
		
*/


//		System.out.println();
		System.out.printf( "Player 2 score: %d\n", player2Score );


		
		
		System.out.println();
		
		
		if ( ( player2Score == 4 ) || ( player2Score == 5 ) || ( player2Score == 6 ) || ( player2Score == 7 ) )
		{	
			;
	    }
        else if ( player2Score == 3 )
        {			
		    System.out.println( "3" );
		    for ( int eachCard = 0; eachCard < holdAFiveCardPokerHandTwoIn.length; eachCard++ )
		    {

			    int faceIndex = convertFaceStringToNumericalValue( holdAFiveCardPokerHandTwoIn[ eachCard ] [ 0 ], cardFacesIn );
//			faceFrequencyArrayCountsFacesPlayer2[ faceIndex ]++;
            			
			    if ( faceFrequencyArrayCountsFacesPlayer2[ faceIndex ] == 1 )
				// put a draw logic here
			    {
			
					
                    holdAFiveCardPokerHandTwoIn[ eachCard ] [ 0 ] = deckOfCardsArrayWithFacesAndSuitsIn[ startingIndexToWithDrawCard[0] ][ 0 ];
                    holdAFiveCardPokerHandTwoIn[ eachCard ] [ 1 ] = deckOfCardsArrayWithFacesAndSuitsIn[ startingIndexToWithDrawCard[0] ][ 1 ];
				
				
				    startingIndexToWithDrawCard[ 0 ] += 1;
				
			    }	
			    
			
			    else if ( faceFrequencyArrayCountsFacesPlayer2[ faceIndex ] == 3 )
				    continue;
		    }	

            player2Score = returnTheBaseHandScore( faceFrequencyArrayCountsFacesPlayer2, suitFrequencyArrayCountsSuitsPlayer2 );

			
		}
		// insert the logic to draw three cards
		else if ( player2Score == 2 )
		{	
		    for ( int eachCard = 0; eachCard < holdAFiveCardPokerHandTwoIn.length; eachCard++ )
		    {

			int faceIndex = convertFaceStringToNumericalValue( holdAFiveCardPokerHandTwoIn[ eachCard ] [ 0 ], cardFacesIn );
//			faceFrequencyArrayCountsFacesPlayer2[ faceIndex ]++;
            			
			    if ( faceFrequencyArrayCountsFacesPlayer2[ faceIndex ] == 1 )
				// put a draw logic here
			    {
			
				
                    holdAFiveCardPokerHandTwoIn[ eachCard ] [ 0 ] = deckOfCardsArrayWithFacesAndSuitsIn[ startingIndexToWithDrawCard[0] ][ 0 ];
                    holdAFiveCardPokerHandTwoIn[ eachCard ] [ 1 ] = deckOfCardsArrayWithFacesAndSuitsIn[ startingIndexToWithDrawCard[0] ][ 1 ];
				
				
				    startingIndexToWithDrawCard[ 0 ] += 1;
				
			    }	
			    
			
			    else if ( faceFrequencyArrayCountsFacesPlayer2[ faceIndex ] == 2 )
				    continue;
		    }
			
			player2Score = returnTheBaseHandScore( faceFrequencyArrayCountsFacesPlayer2, suitFrequencyArrayCountsSuitsPlayer2 );

			
		}
		else if ( player2Score == 1 )
		{	
		    for ( int eachCard = 0; eachCard < holdAFiveCardPokerHandTwoIn.length; eachCard++ )
		    {

			int faceIndex = convertFaceStringToNumericalValue( holdAFiveCardPokerHandTwoIn[ eachCard ] [ 0 ], cardFacesIn );
//			faceFrequencyArrayCountsFacesPlayer2[ faceIndex ]++;
            			
			    if ( faceFrequencyArrayCountsFacesPlayer2[ faceIndex ] == 1 )
				// put a draw logic here
			    {
			
				
                    holdAFiveCardPokerHandTwoIn[ eachCard ] [ 0 ] = deckOfCardsArrayWithFacesAndSuitsIn[ startingIndexToWithDrawCard[0] ][ 0 ];
                    holdAFiveCardPokerHandTwoIn[ eachCard ] [ 1 ] = deckOfCardsArrayWithFacesAndSuitsIn[ startingIndexToWithDrawCard[0] ][ 1 ];
				
				
				    startingIndexToWithDrawCard[ 0 ] += 1;
				
			    }	
			    
			
			    else if ( faceFrequencyArrayCountsFacesPlayer2[ faceIndex ] == 2 )
				    continue;
		    }
			
			player2Score = returnTheBaseHandScore( faceFrequencyArrayCountsFacesPlayer2, suitFrequencyArrayCountsSuitsPlayer2 );

			
		}
		
		else 
		{	
	        System.out.println( "Dealer has no hand" );
			
            // Find the maximum card value with the dealer
			int maximumCardValueWithTheDealer = -1;
			
			for ( int eachCard = 0; eachCard < holdAFiveCardPokerHandTwoIn.length; eachCard++ )
			{ 
			    int faceIndex = convertFaceStringToNumericalValue( holdAFiveCardPokerHandTwoIn[ eachCard ] [ 0 ], cardFacesIn );
		    
			    if ( faceIndex > maximumCardValueWithTheDealer )
				    maximumCardValueWithTheDealer = faceIndex;

            }

            // swapped every card except the one that matches the highest card value
            boolean skippedTheHighestCardYet = false;

            for ( int eachCard = 0; eachCard < holdAFiveCardPokerHandTwoIn.length; eachCard++ )
			{ 
			    int faceIndex = convertFaceStringToNumericalValue( holdAFiveCardPokerHandTwoIn[ eachCard ] [ 0 ], cardFacesIn );
		    
                if ( ( faceIndex == maximumCardValueWithTheDealer ) && ( !skippedTheHighestCardYet ) )
				{
                    skippedTheHighestCardYet = true;
                    continue;
                }
				
				System.out.println( "Replacing weak card with: " + deckOfCardsArrayWithFacesAndSuitsIn[ startingIndexToWithDrawCard[0]][0] );
				
                holdAFiveCardPokerHandTwoIn[ eachCard ] [ 0 ] = deckOfCardsArrayWithFacesAndSuitsIn[ startingIndexToWithDrawCard[0] ][ 0 ];
                holdAFiveCardPokerHandTwoIn[ eachCard ] [ 1 ] = deckOfCardsArrayWithFacesAndSuitsIn[ startingIndexToWithDrawCard[0] ][ 1 ];
				
				
				startingIndexToWithDrawCard[ 0 ] += 1;

            }
			
		    	
		}	
		

        // Reset and recalculate frequency array before calling the returnBaseScore

        for ( int i = 0; i < faceFrequencyArrayCountsFacesPlayer2.length; i++ )
	        faceFrequencyArrayCountsFacesPlayer2[ i ] = 0;
			
        for ( int i = 0; i < suitFrequencyArrayCountsSuitsPlayer2.length; i++ )
		    suitFrequencyArrayCountsSuitsPlayer2[ i ] = 0;

        for ( int eachCard = 0; eachCard < holdAFiveCardPokerHandTwoIn.length; eachCard++ )
		{
			int faceIndex = convertFaceStringToNumericalValue( holdAFiveCardPokerHandTwoIn[ eachCard ] [ 0 ], cardFacesIn );
			faceFrequencyArrayCountsFacesPlayer2[ faceIndex ]++;
	    }
			
        for ( int eachCard = 0; eachCard < holdAFiveCardPokerHandTwoIn.length; eachCard++ )
	    {
			int suitIndex = convertSuitStringToNumericalValue( holdAFiveCardPokerHandTwoIn[ eachCard ] [ 1 ], cardSuitsIn );
			suitFrequencyArrayCountsSuitsPlayer2[ suitIndex ]++;
	    }



		player2Score = returnTheBaseHandScore( faceFrequencyArrayCountsFacesPlayer2, suitFrequencyArrayCountsSuitsPlayer2 );




		if ( player1Score > player2Score )
			System.out.println( "Congratulations: Player 1 wins" );
		else if ( player2Score > player1Score )
			System.out.println( "Congratulations: player 2 wins" );
		else
		{	
			System.out.printf( "it is a tie at score %d", player1Score );
			if ( player1Score == 0 )
			{

                for ( int i = 12; i >= 0; i-- )
                {
             
                    if ( faceFrequencyArrayCountsFacesPlayer1[ i ] > faceFrequencyArrayCountsFacesPlayer2[ i ] )
                    {
						System.out.println( "Player 1 wins" );
						break;
					}	
                    else if ( faceFrequencyArrayCountsFacesPlayer2[ i ] > faceFrequencyArrayCountsFacesPlayer1[ i ] )
					{	
                        System.out.println( "Player 2 wins" );
						break;
					}
					
				}
            }    // end if score = 0
			

            if ( player1Score == 1 )
			{
            
                int indexWherePairEquals2ForPlayer1 = -1;
			    int indexWherePairEquals2ForPlayer2 = -1;

 			    // get index + 1 from frequency array player 1 where index = 2 which is also the card value
        
				
				for ( int i = 0; i < faceFrequencyArrayCountsFacesPlayer1.length; i++ )
				{
					if ( faceFrequencyArrayCountsFacesPlayer1[ i ] == 2 )
					{	
						indexWherePairEquals2ForPlayer1 = i + 1;
    					break;
					}
					
				}
				
				for ( int i = 0; i < faceFrequencyArrayCountsFacesPlayer2.length; i++ )
				{
					if ( faceFrequencyArrayCountsFacesPlayer2[ i ] == 2 )
					{	
						indexWherePairEquals2ForPlayer2 = i + 1;
					    break;
				    }
				
				}
				
				boolean foundWinner = false;
				
				if ( indexWherePairEquals2ForPlayer1 > indexWherePairEquals2ForPlayer2 )
					System.out.println( "Player 1 wins" );
				else if ( indexWherePairEquals2ForPlayer2 > indexWherePairEquals2ForPlayer1 )
					System.out.println( "Player 2 wins" );
				else
				{
					System.out.println( "it is a pair tie" );
					
					
                    for ( int i = 12; i >= 0; i-- )
                    {
             
                        if ( faceFrequencyArrayCountsFacesPlayer1[ i ] > faceFrequencyArrayCountsFacesPlayer2[ i ] )
                        {
						    System.out.println( "Player 1 wins" );
							foundWinner = true;
						    break;
					    }	
                        else if ( faceFrequencyArrayCountsFacesPlayer2[ i ] > faceFrequencyArrayCountsFacesPlayer1[ i ] )
					    {	
                            System.out.println( "Player 2 wins" );
							foundWinner = true;
							
						    break;
					    }
					
				    }
                    if ( !foundWinner )
                        System.out.println( "It is an absolute tie" );
				}	
            }  // end if score 1
			

			if ( player1Score == 2 )
			{
            
                int player1BiggestPairIndex = -1;
				int player2BiggestPairIndex = -1;

                int player1SecondPairIndex = -1;
				int player2SecondPairIndex = -1;
				
				for ( int i = 12; i >= 0; i-- )
				{
					if ( faceFrequencyArrayCountsFacesPlayer1[ i ] == 2 )
					{	
						player1BiggestPairIndex = i;
					}   break;
				}
				
				for ( int i = 12; i >= 0; i-- )
				{
					if ( faceFrequencyArrayCountsFacesPlayer2[ i ] == 2 )
					{	
						player2BiggestPairIndex = i;
					}   break;
				}
				
				boolean foundWinnerBiggestPair = false;
				
				if ( player1BiggestPairIndex > player2BiggestPairIndex )
				{	
					System.out.println( "Player 1 wins" );
					foundWinnerBiggestPair = true;
				}	
				else if ( player2BiggestPairIndex > player1BiggestPairIndex )
				{	
					System.out.println( "Player 2 wins" );
					foundWinnerBiggestPair = true;
				}	
				else
				{
					System.out.println( "it is a biggest pair tie now look for second pair" );
					boolean foundWinnerSecondPair = false;
					
					
                    
                    for ( int i = 12; i >= 0; i-- )
				    {
				
                        if ( i == player1BiggestPairIndex )
						    continue;
					
				        if ( faceFrequencyArrayCountsFacesPlayer1[ i ] == 2 )
					    {	
						    player1SecondPairIndex = i;
						    foundWinnerSecondPair = true;
					    }   break;
				    }
				
				    for ( int i = 12; i >= 0; i-- )
				    {
					
					    if ( i == player2BiggestPairIndex )
						    continue;
					
					    if ( faceFrequencyArrayCountsFacesPlayer2[ i ] == 2 )
					    {	
						    player2SecondPairIndex = i;
						    foundWinnerSecondPair = true;
					    }   break;
				   }
				   boolean foundWinnerKicker = false;
				   
				
				   if ( !foundWinnerSecondPair )
				   {	// look for the remaining kicker
					   
				       for ( int i = 12; i >= 0; i-- )
                       {
             
                           if ( i == player1BiggestPairIndex )
						       continue;
						
                           if ( faceFrequencyArrayCountsFacesPlayer1[ i ] > faceFrequencyArrayCountsFacesPlayer2[ i ] )
                           {
						       System.out.println( "Player 1 wins" );
							   foundWinnerKicker = true;
						       break;
					       }	
                           else if ( faceFrequencyArrayCountsFacesPlayer2[ i ] > faceFrequencyArrayCountsFacesPlayer1[ i ] )
					       {	
                               System.out.println( "Player 2 wins" );
							   foundWinnerKicker = true;
							
						       break;
					       }
                       } 					
				    }
                    if ( !foundWinnerKicker )
                        System.out.println( "It is an absolute tie" );
				}	
            }  // end if player score = 2
			
            if ( player1Score == 3 )
			{
            
                int player1ThreeIndex = -1;
			    int player2ThreeIndex = -1;

				
				for ( int i = 0; i < faceFrequencyArrayCountsFacesPlayer1.length; i++ )
				{
					System.out.println( i );
					
					if ( faceFrequencyArrayCountsFacesPlayer1[ i ] == 3 )
					{	
						player1ThreeIndex = i + 1;
					    break;
					}
					
				}
				
				for ( int i = 0; i < faceFrequencyArrayCountsFacesPlayer2.length; i++ )
				{
					if ( faceFrequencyArrayCountsFacesPlayer2[ i ] == 3 )
					{	
						player2ThreeIndex = i + 1;
					    break;
				    }
				
				}
				System.out.println();
				System.out.println( player1ThreeIndex );
				System.out.println( player2ThreeIndex );
				
				
				if ( player1ThreeIndex > player2ThreeIndex )
					System.out.println( "Congratulations: Player 1 wins" );
				else
					System.out.println( "Congratulations: Player 2 wins" );
				
				
            }  // end if score 3
			

            if ( player1Score == 7 )
			{
            
                int player1FourIndex = -1;
			    int player2FourIndex = -1;

				
				for ( int i = 0; i < faceFrequencyArrayCountsFacesPlayer1.length; i++ )
				{
					System.out.println( "om " + i );
					
					if ( faceFrequencyArrayCountsFacesPlayer1[ i ] == 4 )
					{	
						player1FourIndex = i + 1;
					    break;
					}
					
				}
				
				for ( int i = 0; i < faceFrequencyArrayCountsFacesPlayer2.length; i++ )
				{
                    System.out.println( "mote " + i );
					
					if ( faceFrequencyArrayCountsFacesPlayer2[ i ] == 4 )
					{	
						player2FourIndex = i + 1;
					    break;
				    }
				
				}
				System.out.println();
				System.out.println( player1FourIndex );
				System.out.println( player2FourIndex );
				
				
				if ( player1FourIndex > player2FourIndex )
					System.out.println( "Congratulations: Player 1 wins" );
				else
					System.out.println( "Congratulations: Player 2 wins" );
				
				
            }  // end if score 7
			
			
			if ( player1Score == 5 )
			{
            
                int player1FlushIndex = -1;
			    int player2FlushIndex = -1;
				
				for ( int i = 0; i < suitFrequencyArrayCountsSuitsPlayer1.length; i++ )
				{
					if ( suitFrequencyArrayCountsSuitsPlayer1[ i ] == 5 )
					{	
						player1FlushIndex = 5;
					    break;
					}
					
				}
				
				for ( int i = 0; i < suitFrequencyArrayCountsSuitsPlayer2.length; i++ )
				{
					if ( suitFrequencyArrayCountsSuitsPlayer2[ i ] == 5 )
					{	
						player2FlushIndex = 5;
					    break;
				    }
				
				}
				
				
				System.out.println( "om" + player1FlushIndex );
				System.out.println( "om" + player2FlushIndex );
				
				boolean foundFlushWinner = false;
            
   			    if ( player1FlushIndex == player2FlushIndex )
                {
					System.out.println( "it is a flush tie, let us look at frequency face array" );
					
				    System.out.println();
					
                    for ( int i = 12; i >= 0; i-- )
                    {
                        System.out.println( faceFrequencyArrayCountsFacesPlayer1[i] );
                        System.out.println( faceFrequencyArrayCountsFacesPlayer2[i] );
						
                        if ( faceFrequencyArrayCountsFacesPlayer1[ i ] > faceFrequencyArrayCountsFacesPlayer2[ i ] )
                        {
						    System.out.println( "Player 1 wins" );
							foundFlushWinner = true;
						    break;
					    }	
                        else if ( faceFrequencyArrayCountsFacesPlayer2[ i ] > faceFrequencyArrayCountsFacesPlayer1[ i ] )
					    {	
                            System.out.println( "Player 2 wins" );
							foundFlushWinner = true;
							
						    break;
					    }
					
				    }
                }
				
                if ( !foundFlushWinner )
                    System.out.println( "It is an absolute tie - divide the pot into two" );
					
            }  // end if score 5
			
	        if ( player1Score == 4 )
			{
            
                int player1WithStraightHighIndex = -1;
			    int player2WithStraightHighIndex = -1;

        		
				if ( ( faceFrequencyArrayCountsFacesPlayer1[ 0 ] == 1 ) && ( faceFrequencyArrayCountsFacesPlayer1[ 12 ] == 1 ) )
                {
                    player1WithStraightHighIndex = 13;
                }

				if ( ( faceFrequencyArrayCountsFacesPlayer2[ 0 ] == 1 ) && ( faceFrequencyArrayCountsFacesPlayer2[ 12 ] == 1 ) )
                {
                    player2WithStraightHighIndex = 13;
                }
				
				boolean checkForTheHigestCardUsingLoopDown = true;
				
				if ( ( player1WithStraightHighIndex == 13 ) && ( player2WithStraightHighIndex == 13 ) )
					checkForTheHigestCardUsingLoopDown = false;
				else if ( player1WithStraightHighIndex == 13 )
				{	
					System.out.println( "Player 1 wins" );
					checkForTheHigestCardUsingLoopDown = false;
				}	
				else if ( player2WithStraightHighIndex == 13 )
				{	
					 System.out.println( "Player 2 wins" );
					 checkForTheHigestCardUsingLoopDown = false;
				}
				
                if ( checkForTheHigestCardUsingLoopDown )				
				{
				    int player1HighestCardIndex = -1;
					int player2HighestCardIndex = -1;
					
					for ( int i = 12; i >= 0; i-- )
				    {
					    System.out.println( "om " + i );
					
					    if ( faceFrequencyArrayCountsFacesPlayer1[ i ] == 1 )
					    {	
						    player1HighestCardIndex = i;
					        break;
						}	
					} 
					
				    for ( int i = 12; i >= 0; i-- )
				    {
					    System.out.println( "om " + i );
					
					    if ( faceFrequencyArrayCountsFacesPlayer2[ i ] == 1 )
					    {	
						    player2HighestCardIndex = i;
					        break;
						}	
					}

                    if ( player1HighestCardIndex > player2HighestCardIndex )
                        System.out.println( "Player 1 wins" );
                    else if ( player2HighestCardIndex > player1HighestCardIndex )
                        System.out.println( "Player 2 wins" );
                    else
                        System.out.println( "It is an absolute tie - share the jackpot" );
					
					
				
				
				}
				
				
				
				
				
				
            }  // end if score 4
			
		    if ( player1Score == 6 )
			{
            
                int player1ThreeOfAKindTripletIndex = -1;
			    int player2ThreeOfAKindTripletIndex = -1;
     		    
				for ( int i = 12; i >= 0; i-- )
				{
					    
			        System.out.println( "om " + i );
					
					if ( faceFrequencyArrayCountsFacesPlayer1[ i ] == 3 )
					{	
				    
					    player1ThreeOfAKindTripletIndex = i;
					    break;
				    }	
			    } 
					
				for ( int i = 12; i >= 0; i-- )
				{
			        System.out.println( "om " + i );
					
					if ( faceFrequencyArrayCountsFacesPlayer2[ i ] == 3 )
					{	
						    
				        player2ThreeOfAKindTripletIndex = i;
					    break;
				    }	
				}

                if ( player1ThreeOfAKindTripletIndex > player2ThreeOfAKindTripletIndex )
                    System.out.println( "Player 1 wins" );
			    else
			        System.out.println( "Player 2 wins" );
				
				
            }  // end if score 6
			

		
        }						// end else
			

        System.out.println();
		
		
		System.out.println( "Final show down ( post draw ) Dealer may draw 1 2 or up to 3 cards lets see who wins" );

        System.out.println( "Player 1: Hand" );
		
		for ( int eachCard = 0; eachCard < holdAFiveCardPokerHandOneIn.length; eachCard++ )
        {
			System.out.printf( "Card %d: %s of %s\n", eachCard + 1, holdAFiveCardPokerHandOneIn[ eachCard ] [ 0 ], holdAFiveCardPokerHandOneIn[ eachCard ] [ 1 ] );
			
		}

	
        System.out.println();
		
		System.out.println( "Dealer ( Player 2 ) hand:" );
		
		
	    for ( int eachCard = 0; eachCard < holdAFiveCardPokerHandTwoIn.length; eachCard++ )
        {
			System.out.printf( "Card %d: %s of %s\n", eachCard + 1, holdAFiveCardPokerHandTwoIn[ eachCard ] [ 0 ], holdAFiveCardPokerHandTwoIn[ eachCard ] [ 1 ] );
			
			
		}
		
		
		if ( player1Score > player2Score )
			System.out.println( "Congratulations: Player 1 wins" );
		else if ( player2Score > player1Score )
			System.out.println( "Congratulations: player 2 wins" );
        else
			System.out.println( "It is an absolute tie - share the pot" );
		
		

    }			
			
		
	
	public int convertFaceStringToNumericalValue( String cardFaceIn, String[] cardFacesInIn )
	{
		
		for ( int i = 0; i < cardFacesInIn.length; i++ )
		{
			
		    if ( cardFaceIn.equals( cardFacesInIn[ i ] ) )
				return i;
		}
		
		return -1;
		
    }
	
	public int convertSuitStringToNumericalValue( String cardFaceIn, String[] suitFacesInIn )
	{
		
		for ( int i = 0; i < suitFacesInIn.length; i++ )
		{
			
		    if ( cardFaceIn.equals( suitFacesInIn[ i ] ) )
				return i;
		}
		
		return -1;
		
    }
	


    public int returnTheBaseHandScore( int[] faceFrequencyIn, int[] suitFrequencyIn	)
	{

        if ( checkIfItIsAFourOfAKind( faceFrequencyIn ) == 1 ) 
		    return 7;
		else if ( checkIfItIsAFullHouse( faceFrequencyIn ) == 1 )
			return 6;
		else if ( checkIfItIsAFlush( suitFrequencyIn ) == 1 )
			return 5;
		else if ( checkIfItIsAStraight( faceFrequencyIn ) == 1 )
			return 4;
		else if ( checkIfItIsAThreeOfAKind( faceFrequencyIn ) == 1 )
			return 3;
		else if ( checkIfItIsTwoPairs( faceFrequencyIn ) == 2 )
			return 2;
		else if ( checkIfItIsAPair( faceFrequencyIn ) == 1 )
			return 1;
		
		return 0;
		

		
	}
	
	
	
	
	public int checkIfItIsAPair( int[] faceFrequencyArrayCountsFacesIn )
	{
		
        int pairCounter = 0;
			
		for ( int i = 0; i < faceFrequencyArrayCountsFacesIn.length; i++ )
		{


            if ( faceFrequencyArrayCountsFacesIn[ i ] == 2 )
                pairCounter++;
			
        }
		
		return pairCounter;
	}
	
	public int checkIfItIsTwoPairs( int[] faceFrequencyArrayCountsFacesIn )
	{
		
        int pairCounter = 0;
			
		for ( int i = 0; i < faceFrequencyArrayCountsFacesIn.length; i++ )
		{


            if ( faceFrequencyArrayCountsFacesIn[ i ] == 2 )
                pairCounter++;
			
        }
		
		return pairCounter;
	}
	
	public int checkIfItIsAThreeOfAKind( int[] faceFrequencyArrayCountsFacesIn )
	{
		
        int isItAThreeOfAKindCounter = 0;
			
		for ( int i = 0; i < faceFrequencyArrayCountsFacesIn.length; i++ )
		{

            
            if ( faceFrequencyArrayCountsFacesIn[ i ] == 3 )
			{	
                isItAThreeOfAKindCounter++;
				System.out.println( isItAThreeOfAKindCounter );
			}
			
			
        }
		
		return isItAThreeOfAKindCounter;
	}


	public int checkIfItIsAFourOfAKind( int[] faceFrequencyArrayCountsFacesIn )
	{
		
        int isItAFourOfAKindCounter = 0;
			
		for ( int i = 0; i < faceFrequencyArrayCountsFacesIn.length; i++ )
		{

            
            if ( faceFrequencyArrayCountsFacesIn[ i ] == 4 )
			{	
                isItAFourOfAKindCounter++;
//				System.out.println( isItAThreeOfAKindCounter );
			}
			
			
        }
		
		return isItAFourOfAKindCounter;
	}

	
	public int checkIfItIsAFlush( int[] suitFrequencyArrayCountsSuitsIn )
	{
		
        int isItAFlush = 0;
			
		for ( int i = 0; i < suitFrequencyArrayCountsSuitsIn.length; i++ )
		{

			
            if ( suitFrequencyArrayCountsSuitsIn[ i ] == 5 )
			{	
                isItAFlush++;
			}
			
			
        }
		
		return isItAFlush;
		
	}
	
	public int checkIfItIsAStraight( int[] faceFrequencyArrayCountsFacesIn )
	{
		
        int isItAStraight = 0;
			
		for ( int i = 0; i <= 8; i++ )
		{
			if ( ( faceFrequencyArrayCountsFacesIn[ i ] == 1 ) &&
			     ( faceFrequencyArrayCountsFacesIn[ i + 1 ] == 1 ) &&
                 ( faceFrequencyArrayCountsFacesIn[ i + 2 ] == 1 ) &&
                 ( faceFrequencyArrayCountsFacesIn[ i + 3 ] == 1 ) &&
                 ( faceFrequencyArrayCountsFacesIn[ i + 4 ] == 1 ) )
                     isItAStraight++;
					 
		}

        if ( ( faceFrequencyArrayCountsFacesIn[ 9 ] == 1 ) &&
             ( faceFrequencyArrayCountsFacesIn[ 10 ] == 1 ) &&
             ( faceFrequencyArrayCountsFacesIn[ 11 ] == 1 ) &&
             ( faceFrequencyArrayCountsFacesIn[ 12 ] == 1 ) &&
             ( faceFrequencyArrayCountsFacesIn[ 0 ] == 1 ) )
                    isItAStraight++;
        
		
		return isItAStraight;
		
	}

	public int checkIfItIsAFullHouse( int[] faceFrequencyArrayCountsFacesIn )
	{
		
        int isItAThreeOfAKind = 0;
		int isItAPairAlso = 0;
		int isItAFullHouse = 0;
			
		for ( int i = 0; i < faceFrequencyArrayCountsFacesIn.length; i++ )
		{

			if ( faceFrequencyArrayCountsFacesIn[ i ] == 3 )
                isItAThreeOfAKind++;
				 
			if ( faceFrequencyArrayCountsFacesIn[ i ] == 2 )
				isItAPairAlso++;
		}

        if ( ( isItAThreeOfAKind == 1 ) && ( isItAPairAlso == 1 ) )
                isItAFullHouse = 1;
			
		
		return isItAFullHouse;
		
	}







	public void actionAndDealATwoFiveCardPokerHandsAndSimulateTheDealer()
	{

		Scanner input = new Scanner( System.in );
        SecureRandom generateRandomNumber = new SecureRandom();
		
		String[] cardFaces = { "Ace", "Deuce", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten",
		                       "Jack", "Queen", "King" };

        String[] cardSuits = { "Hearts", "Diamonds", "Clubs", "Spades" };

        String[][] deckOfCardsArrayWithFacesAndSuits = new String[ 52 ][ 2 ];
		
        String[][] holdAFiveCardPokerHandOne = new String[ 5 ] [ 2 ];
        String[][] holdAFiveCardPokerHandTwo = new String[ 5 ] [ 2 ];
		
		
		
        loadTheDeckOfCardsWithFiftyTwoCards( cardFaces, cardSuits, deckOfCardsArrayWithFacesAndSuits );
		shuffleTheDeckWithFiftyTwoCards( deckOfCardsArrayWithFacesAndSuits, generateRandomNumber );

        dealAFiveCardPokerHandAsA2DArray( deckOfCardsArrayWithFacesAndSuits, holdAFiveCardPokerHandOne, 0 );

//        printAFiveCardPokerHand( holdAFiveCardPokerHandOne, 1 );
 		
        dealAFiveCardPokerHandAsA2DArray( deckOfCardsArrayWithFacesAndSuits, holdAFiveCardPokerHandTwo, 5 );

  //      printAFiveCardPokerHand( holdAFiveCardPokerHandTwo, 2 );
		
//
//
        evaluatingWhatTheHandContains( holdAFiveCardPokerHandOne, holdAFiveCardPokerHandTwo, cardFaces, cardSuits, deckOfCardsArrayWithFacesAndSuits );
		
		System.out.println();
		
			
	}
    
	public static void main( String[] args )
	{

		Ex7_32_DealTwoFiveCardPokerHandsSimulateTheDealer dealSimulateTheDealer = new Ex7_32_DealTwoFiveCardPokerHandsSimulateTheDealer();
		
		
		dealSimulateTheDealer.actionAndDealATwoFiveCardPokerHandsAndSimulateTheDealer();
		
		
		
		
		
		
		
		
		
	}



}    					// end class



