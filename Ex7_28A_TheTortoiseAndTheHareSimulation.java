import java.util.Scanner;
import java.security.SecureRandom;

public class Ex7_28A_TheTortoiseAndTheHareSimulation
{
	
	public static final int TOTAL_NUMBER_OF_SQUARES = 70;
	
	public static final int TORTOISE_FAST_PLOD_50PERCENT_ACTUAL_MOVE_3SQUARES_TO_THE_RIGHT = 3;
	public static final int TORTOISE_SLIP__20PERCENT_ACTUAL_MOVE_6SQUARES_TO_THE_LEFT = 6;
	public static final int TORTOISE_SLOW_POD_30PERCENT_ACTUAL_MOVE_1SQUARE_TO_THE_RIGHT = 1;
	
	public static final int HARE_SLEEP_20PERCENT_ACTUAL_MOVE_NO_MOVE_AT_ALL = 0;
	public static final int HARE_BIG_HOP_20PERCENT_ACTUAL_MOVE_9SQUARES_TO_THE_RIGHT = 9;
	public static final int HARE_BIG_SLIP_10PERCENT_ACTUAL_MOVE_12SQUARES_TO_THE_LEFT = 12;
    public static final int HARE_SMALL_HOP_30PERCENT_ACTUAL_MOVE_1SQUARE_TO_THE_RIGHT = 1;
	public static final int HARE_SMALL_SLIP_20PERCENT_ACTUAL_MOVE_2SQAURES_TO_THE_LEFT = 2;
	
    public void calculateAndUpdateTortoisePosition( int[] oneDArrayRaceOfSeventySquaresIn, SecureRandom generateRandomNumberIn, int[] arrayPositionOfTortoiseAndHareContenderIn )
    {
		
        int tortoiseNumberGeneratedBetween1And10 = 1 + generateRandomNumberIn.nextInt( 10 );
        

        if ( ( tortoiseNumberGeneratedBetween1And10 >= 1 ) && ( tortoiseNumberGeneratedBetween1And10 <= 5 ) )
        {
            arrayPositionOfTortoiseAndHareContenderIn[ 0 ] += TORTOISE_FAST_PLOD_50PERCENT_ACTUAL_MOVE_3SQUARES_TO_THE_RIGHT;

        }
		else if ( ( tortoiseNumberGeneratedBetween1And10 >= 6 ) && ( tortoiseNumberGeneratedBetween1And10 <= 7 ) )
		{
            arrayPositionOfTortoiseAndHareContenderIn[ 0 ] -= TORTOISE_SLIP__20PERCENT_ACTUAL_MOVE_6SQUARES_TO_THE_LEFT;
		}
		else
		{
		    arrayPositionOfTortoiseAndHareContenderIn[ 0 ] += TORTOISE_SLOW_POD_30PERCENT_ACTUAL_MOVE_1SQUARE_TO_THE_RIGHT;
		}

        if ( arrayPositionOfTortoiseAndHareContenderIn[ 0 ] < 1 )
            arrayPositionOfTortoiseAndHareContenderIn[ 0 ] = 1;
		
        return; 
		
	}
	
	
	public void calculateAndUpdateHarePosition( int[] oneDArrayRaceOfSeventySquaresIn, SecureRandom generateRandomNumberIn, int[] arrayPositionOfTortoiseAndHareContenderIn )
	{
        int hareNumberGeneratedBetween1And10 = 1 + generateRandomNumberIn.nextInt( 10 );
        
		
        if ( ( hareNumberGeneratedBetween1And10 >= 1 ) && ( hareNumberGeneratedBetween1And10 <= 2 ) )
        {
            arrayPositionOfTortoiseAndHareContenderIn[ 1 ] += HARE_SLEEP_20PERCENT_ACTUAL_MOVE_NO_MOVE_AT_ALL;
		
        }
		else if ( ( hareNumberGeneratedBetween1And10 >= 3 ) && ( hareNumberGeneratedBetween1And10 <= 4 ) )
		{
		    arrayPositionOfTortoiseAndHareContenderIn[ 1 ] += HARE_BIG_HOP_20PERCENT_ACTUAL_MOVE_9SQUARES_TO_THE_RIGHT;
		}
		else if ( ( hareNumberGeneratedBetween1And10 == 5 ) )
		{
		    arrayPositionOfTortoiseAndHareContenderIn[ 1 ] -= HARE_BIG_SLIP_10PERCENT_ACTUAL_MOVE_12SQUARES_TO_THE_LEFT;
		}
		else if ( ( hareNumberGeneratedBetween1And10 >= 6 ) && ( hareNumberGeneratedBetween1And10 <= 8 ) )
		{
		    arrayPositionOfTortoiseAndHareContenderIn[ 1 ] += HARE_SMALL_HOP_30PERCENT_ACTUAL_MOVE_1SQUARE_TO_THE_RIGHT;
        }
		else
		{
            arrayPositionOfTortoiseAndHareContenderIn[ 1 ] -= HARE_SMALL_SLIP_20PERCENT_ACTUAL_MOVE_2SQAURES_TO_THE_LEFT;
        }
			
        if ( arrayPositionOfTortoiseAndHareContenderIn[ 1 ] < 1 )
            arrayPositionOfTortoiseAndHareContenderIn[ 1 ] = 1;
	
      	
		return;
		
    }
	
    public void displayTortoiseAndHarePositionLine( int positionOfTheTortoiseContenderIn, int positionOfTheHareContenderIn )
    {
   		
        char tick = '-';
        char tortoise = 'T';
        char hare = 'H';
			
        for ( int i = 1; i <= 70; i++ )
        {
            if ( ( i == positionOfTheTortoiseContenderIn ) && ( i == positionOfTheHareContenderIn ) )
                System.out.printf( "%c", 'O' );
            else if ( i == positionOfTheTortoiseContenderIn )
				System.out.printf("%c", 'T' );
            else if ( i == positionOfTheHareContenderIn )
                System.out.printf( "%c", 'H' );
            else
                System.out.printf( "%c", '-' );
        }
	
        System.out.println();
		
    }
	
	
	public void displayTheWinnerOrTheTie( int positionOfTheTortoiseContenderIn, int positionOfTheHareContenderIn )
	{
		if ( ( positionOfTheTortoiseContenderIn >= TOTAL_NUMBER_OF_SQUARES ) && ( positionOfTheHareContenderIn >= TOTAL_NUMBER_OF_SQUARES ) )
			System.out.println( "Tie" );
        else if ( positionOfTheTortoiseContenderIn >= 70 )
			System.out.println( "Tortoise win" );
		else
			System.out.println( "Hare win" );
    }
	

	public void actionTortoiseHareSimulation()
	{
		
		Scanner input = new Scanner( System.in );
        SecureRandom generateRandomNumber = new SecureRandom();
		
        int[] oneDArrayRaceOfSeventySquares = new int[ TOTAL_NUMBER_OF_SQUARES ];

        int[] arrayPositionOfTortoiseAndHareContender = new int[ 2 ];
		
        arrayPositionOfTortoiseAndHareContender[ 0 ] = 1;
        arrayPositionOfTortoiseAndHareContender[ 1 ] = 1;
		

		while ( ( arrayPositionOfTortoiseAndHareContender[ 0 ] <= TOTAL_NUMBER_OF_SQUARES ) && ( arrayPositionOfTortoiseAndHareContender[ 1 ] <= TOTAL_NUMBER_OF_SQUARES ) )
        {
			calculateAndUpdateTortoisePosition( oneDArrayRaceOfSeventySquares, generateRandomNumber, arrayPositionOfTortoiseAndHareContender );
			calculateAndUpdateHarePosition( oneDArrayRaceOfSeventySquares, generateRandomNumber, arrayPositionOfTortoiseAndHareContender );
            displayTortoiseAndHarePositionLine( arrayPositionOfTortoiseAndHareContender[ 0 ], arrayPositionOfTortoiseAndHareContender[ 1 ] );
		}

			displayTheWinnerOrTheTie( arrayPositionOfTortoiseAndHareContender[ 0 ], arrayPositionOfTortoiseAndHareContender[ 1 ] );


	}
	

	public static void main( String[] args )
	{
		Ex7_28A_TheTortoiseAndTheHareSimulation tortoiseHareSimulation = new Ex7_28A_TheTortoiseAndTheHareSimulation();
		
		tortoiseHareSimulation.actionTortoiseHareSimulation();
		
		
	}




}					// end class


*/
