/*
Airline Reservation System
A small airline has just purchased  a computer for its new automated reservations system
you have been asked to develop the new system you are to write an application to assign seats on each flight of the airlines
only plane capacity 10 seats
Your application should display the following alternatives pls type 1 for first class pls type 2 for economy
if the user types one your application should assign  a seat in the first class section seats 1-5 if the user types
2 your application should assign a seat in the economy section seats 6 to 10 your application should then display a boarding
pass indicating a persons seat number and whether it is in the first class or economy section of the plane.

use a one dimensional array of primitive type boolean to represent the seating chart of the plane
initilize all the elements of the array to false to indicate all the seats are empty as each seat is assigned
set the corresponding element of the array to true to indicate that the seat is no longer available
Your application should never assign a seat that is already been assigned when the economy section is full
your application should ask the person if it is acceptable to be placed in the first class section and vice versa
if yes make the appropriate seat arrangement if no display the message next flight leaves in 3 hours

*/

/*




	
    // Command constants
	private static final int PEN_UP_POSITION = 1;
	private static final int PEN_DOWN_POSITION = 2;
	private static final int TURTLE_TURN_RIGHT_POSITION = 3;
	private static final int TURTLE_TURN_LEFT_POSITION = 4;
	private static final int TURTLE_MOVE_FORWARD_NUMBER_OF_SPACES_POSITION = 5;
	private static final int TURTLE_DISPLAY_YOUR_2DARRAY_POSITION = 6;
	private static final int TURTLE_END_OF_DATA_STOP_MOVEMENT_POSITION = 9;
	
	//  Direction Constants
    private static final int DIR_EAST = 0;
    private static final int DIR_SOUTH = 1;
    private static final int DIR_WEST = 2;
    private static final int DIR_NORTH = 3;

	
	
	
	
    public void zeroOutFloor2DArray( int[][] floor2DArrayIn )
    {
        // zero out rows and columns of 20 x 20 array
        for ( int r = 0; r < FLOOR_SIZE_POSITION; r++ )
		    for ( int c = 0; c < FLOOR_SIZE_POSITION; c++ )
                floor2DArrayIn[ r ] [ c ] = 0;
			
		System.out.println();

        return;
		
			
	}
	
	public void displayTurtles2DArrayPosition( int[][] floor2DArrayIn )
	{
        for ( int r = 0; r < FLOOR_SIZE_POSITION; r++ )
		{	
		    for ( int c = 0; c < FLOOR_SIZE_POSITION; c++ )
                System.out.printf( "%d", floor2DArrayIn[ r ] [ c ] );
            System.out.println();
		}
		
		System.out.println();
		
		
		return;
    }
	
	
		
    
    public void processTurtleGraphicsMovementsOnTheFloor()
	{
		
	    int[][] floor2DArray = new int[ FLOOR_SIZE_POSITION ] [ FLOOR_SIZE_POSITION ];
	
        int[] oneDimensionalCommandsArray =
		{ 
		    PEN_DOWN_POSITION,
			TURTLE_MOVE_FORWARD_NUMBER_OF_SPACES_POSITION, 12,
			TURTLE_TURN_LEFT_POSITION,
			TURTLE_MOVE_FORWARD_NUMBER_OF_SPACES_POSITION, 12,
			TURTLE_TURN_RIGHT_POSITION,
			TURTLE_MOVE_FORWARD_NUMBER_OF_SPACES_POSITION, 12,
			TURTLE_TURN_RIGHT_POSITION,
			TURTLE_MOVE_FORWARD_NUMBER_OF_SPACES_POSITION, 12,
			PEN_UP_POSITION,
			TURTLE_DISPLAY_YOUR_2DARRAY_POSITION,
		    TURTLE_END_OF_DATA_STOP_MOVEMENT_POSITION
        };
		
		




	    zeroOutFloor2DArray( floor2DArray );
		displayTurtles2DArrayPosition( floor2DArray );
	    
        System.out.println();
		
		// keep track at all times currentRow, currentColumn, currentDirection, and whether Pen is up or Down position
		// Since I am writing this program without using private instance variables and in java you can only pass primitives
		// by value I will use a small array namely currentStatusOfRowColumnDirectionAndPenPositionArray
		// 0 cell will hold row 1 cell hold column 2 cell will hold direction and 3 cell will hold pen poistion

		// direction can be east south west north 0, 1, 2, 3 respectively start with row 0 col 0 direction east 1 and pen up 0
		
		int[] turtleStartingStateInitialValues = { 0, 0, DIR_NORTH, 0 };			// row 0 col 0 direction east 0 and pen up 0
		
    


        // This method will use Switch to process commands and call helper method to move the turtle
		// it will give 1 as a value to a row or a column one at a time in the loop
        processTurtleCommandsPassingAllThreeArraysByReferences( oneDimensionalCommandsArray, turtleStartingStateInitialValues, floor2DArray );

		
		
    }
	
	
	public void processTurtleCommandsPassingAllThreeArraysByReferences( int[] oneDimensionalCommandsArrayIn, int[] turtleStartingStateInitialValuesIn, int[][] floor2DArrayIn )
	{
		
		int currentCommandInProgressIndex = 0;
		int currentCommandIn = oneDimensionalCommandsArrayIn[ currentCommandInProgressIndex ];
	
        while (currentCommandIn != TURTLE_END_OF_DATA_STOP_MOVEMENT_POSITION && currentCommandInProgressIndex < oneDimensionalCommandsArrayIn.length)
		{
            
            switch( currentCommandIn )
			{
                case PEN_UP_POSITION:
                    turtleStartingStateInitialValuesIn[ 3 ] = 0;
                    break;
                case PEN_DOWN_POSITION:
                    turtleStartingStateInitialValuesIn[ 3 ] = 1;
                    break;
				case TURTLE_TURN_RIGHT_POSITION:
                    turtleStartingStateInitialValuesIn[ 2 ] = ( turtleStartingStateInitialValuesIn[ 2 ] + 1 ) % 4;
                    break;
				case TURTLE_TURN_LEFT_POSITION:
                    turtleStartingStateInitialValuesIn[ 2 ] = ( turtleStartingStateInitialValuesIn[ 2 ] + 3 ) % 4;
                    break;
				case TURTLE_MOVE_FORWARD_NUMBER_OF_SPACES_POSITION:
		            currentCommandInProgressIndex++;
					int steps = oneDimensionalCommandsArrayIn[ currentCommandInProgressIndex ];
		            moveTurtleNumberOfSpacesPosition( steps, turtleStartingStateInitialValuesIn, floor2DArrayIn );
                    break;
				case TURTLE_DISPLAY_YOUR_2DARRAY_POSITION:
		            for ( int i = 0; i < 20; i++ )
                    {					
					    for ( int j = 0; j < 20; j++ )
							if ( floor2DArrayIn[ i ] [ j ] == 1 )
								System.out.print( "*" );
							else
								System.out.print( "." );
					    System.out.println();
						
					}		
					break;
            }
			
	        currentCommandInProgressIndex++;
			
            if ( currentCommandInProgressIndex < oneDimensionalCommandsArrayIn.length)
                currentCommandIn = oneDimensionalCommandsArrayIn[ currentCommandInProgressIndex ];
        
					
					
        }						// end while
		


	}
	
			
	
    public void moveTurtleNumberOfSpacesPosition( int stepsIn, int[] turtleStartingStateInitialValuesInIn, int[][] floor2DArrayInIn )
	{
        int currentRow = turtleStartingStateInitialValuesInIn[ 0 ];
        int currentCol = turtleStartingStateInitialValuesInIn[ 1 ];
        int direction = turtleStartingStateInitialValuesInIn[ 2 ];
        boolean isPenInDownPosition = false;
		
		if ( turtleStartingStateInitialValuesInIn[ 3 ] == 1 )
		    isPenInDownPosition = true;
		
		
        for (int i = 0; i < stepsIn; i++)
		{
            // Adjust position bounds based on tracking direction
            if (direction == DIR_EAST) currentCol++;
            else if (direction == DIR_SOUTH) java.lang.Math.min(currentRow++, FLOOR_SIZE_POSITION - 1); // Stay bounded
            else if (direction == DIR_WEST) currentCol--;
            else if (direction == DIR_NORTH) currentRow--;

            // Prevent array index out of bounds defensively
            if (currentRow >= 0 && currentRow < FLOOR_SIZE_POSITION && currentCol >= 0 && currentCol < FLOOR_SIZE_POSITION )
			{
                turtleStartingStateInitialValuesInIn[0] = currentRow;
                turtleStartingStateInitialValuesInIn[1] = currentCol;

                if ( isPenInDownPosition )
                    floor2DArrayInIn[currentRow][currentCol] = 1; // changing matrix by reference
                
            }
        }

    }
	
*/
	
import java.util.*;
import java.util.Scanner;


public class Ex7_19_AirlineReservationSystem
{



	private static final int CAPACITY_OF_THE_ONLY_PLANE_IS_TEN_SEATS = 10;





    public boolean[] initializeAllTheElementsOfTheSeatingChartArrayToFalse() 
	{

        boolean[] representTheSeatingChartOfThePlaneIn = new boolean[ CAPACITY_OF_THE_ONLY_PLANE_IS_TEN_SEATS ];
		
		for ( int i = 0; i < CAPACITY_OF_THE_ONLY_PLANE_IS_TEN_SEATS; i++ )
			representTheSeatingChartOfThePlaneIn[ i ] = false;
		
		return representTheSeatingChartOfThePlaneIn;
		
	}
	

    public int displayMenuAndGetOption( Scanner inputIn )
	{
		
		int choiceSelected = 0;

		System.out.println();
			
        System.out.println( "MAIN MENU FOR AIRLINE RESERVATION SYSTEM" );
        System.out.println();
        System.out.println( "1. Please type 1 for first class:" );
        System.out.println( "2. Please type 2 for Economy Class:" );
			
		System.out.print( "Please enter your choice: " );
			
        choiceSelected = inputIn.nextInt();
        inputIn.nextLine();
		
        return choiceSelected;
    }

	
    public boolean assignAllocateSeatToAPassenger( boolean[] representTheSeatingChartOfThePlaneIn, int startIndex, int endingIndex, int[] optionChosenArrayToStoreFirstClassSeatsAssigned1And2ToStoreEconomySeatsAssigned, int firstOrEconomy )
    {
		
		boolean seatAssigned = false;
		
		for ( int i = startIndex - 1; i < endingIndex; i++ )
		{
        
            if ( representTheSeatingChartOfThePlaneIn[ i ] == false )
            {
                representTheSeatingChartOfThePlaneIn[ i ] = true;
				seatAssigned = true;
				optionChosenArrayToStoreFirstClassSeatsAssigned1And2ToStoreEconomySeatsAssigned[ firstOrEconomy ] += 1;
				
                if ( firstOrEconomy == 0 )
					
		            displayBoardingPass( "First class seat assigned", i + 1 );
				else
		            displayBoardingPass( "Economy class seat assigned", i + 1 );
					
				break;
			}
			
        }
		
		return seatAssigned;
	}
	
	
	public void displayBoardingPass( String sectionMeassage, int seatNumber )
	{
		System.out.println();
		System.out.printf( "%s%s %d", sectionMeassage, " seat number ", seatNumber );
		System.out.println();
	}
	
    public char askTheUserWhetherHeShouldBeBookedForOtherClass( String messageIn, Scanner inputIn )
    {

        System.out.print( messageIn );
	    
		String getYOrN = inputIn.nextLine();
		char getFirstChar = getYOrN.charAt( 0 );
		
		return getFirstChar;
		
	}
	
        		

	public void processAssigningSeatsOnThePlane()
	{
		
		
		Scanner input = new Scanner( System.in );


		boolean[] representTheSeatingChartOfThePlane = initializeAllTheElementsOfTheSeatingChartArrayToFalse();
		
		// 1 for first class seats 2 for economy class seats
        int[] optionChosenArrayToStoreFirstClassSeatsAssigned1And2ToStoreEconomySeatsAssigned = { 0, 0 };
		

		int optionChosen1ForFirstClass2ForEconomyClass = displayMenuAndGetOption( input );


        while ( optionChosenArrayToStoreFirstClassSeatsAssigned1And2ToStoreEconomySeatsAssigned[ 0 ] + optionChosenArrayToStoreFirstClassSeatsAssigned1And2ToStoreEconomySeatsAssigned[ 1 ] < 10 )
		{

            if ( optionChosen1ForFirstClass2ForEconomyClass == 1 )
            {
                boolean firstClassSeatAssigned = assignAllocateSeatToAPassenger( representTheSeatingChartOfThePlane, 1, 5, optionChosenArrayToStoreFirstClassSeatsAssigned1And2ToStoreEconomySeatsAssigned, 0 );
				
				
				if ( !firstClassSeatAssigned )
				{
                    if ( ( optionChosenArrayToStoreFirstClassSeatsAssigned1And2ToStoreEconomySeatsAssigned[ 0 ] + optionChosenArrayToStoreFirstClassSeatsAssigned1And2ToStoreEconomySeatsAssigned[ 1 ] ) < 10 )
					{	
    
                        String sendMessage = "First class seat is not available on this flight, should i book you for economy y/n: ";
                    
                        char yesOrNo = askTheUserWhetherHeShouldBeBookedForOtherClass( sendMessage, input ); 
                        
						// assume yes y for now then will code the input y or n code for now check whether economy seat is assigned correctly
                      //  boolean yes = false;
						
            			if ( yesOrNo == 'y' )
                            assignAllocateSeatToAPassenger( representTheSeatingChartOfThePlane, 6, 10, optionChosenArrayToStoreFirstClassSeatsAssigned1And2ToStoreEconomySeatsAssigned, 1 );
                        else
						{	
							System.out.println();
						    System.out.println( "Next flight leaves in 3 hours" );
						}
						
					}
					
					
				}
				
            }
            else if ( optionChosen1ForFirstClass2ForEconomyClass == 2 )
			{
                
			    boolean economyClassSeatAssigned = assignAllocateSeatToAPassenger( representTheSeatingChartOfThePlane, 6, 10, optionChosenArrayToStoreFirstClassSeatsAssigned1And2ToStoreEconomySeatsAssigned, 1 );
	
				
	
			    if ( !economyClassSeatAssigned )
				{
                    if ( optionChosenArrayToStoreFirstClassSeatsAssigned1And2ToStoreEconomySeatsAssigned[ 0 ] + optionChosenArrayToStoreFirstClassSeatsAssigned1And2ToStoreEconomySeatsAssigned[ 1 ] < 10 )
                    {						
						
	                    String sendMessage = "Economy class seat is not available on this flight, should i book you for first y/n: ";
                    
                        char yesOrNo = askTheUserWhetherHeShouldBeBookedForOtherClass( sendMessage, input ); 
                        
						
            			if ( yesOrNo == 'y' )
                            assignAllocateSeatToAPassenger( representTheSeatingChartOfThePlane, 1, 5, optionChosenArrayToStoreFirstClassSeatsAssigned1And2ToStoreEconomySeatsAssigned, 0 );
                        else
						{	
							System.out.println();
						    System.out.println( "Next flight leaves in 3 hours" );
						}
						
					
					
				    }
		
    
	           }
			
            }
			
		   optionChosen1ForFirstClass2ForEconomyClass = displayMenuAndGetOption( input );
		
        }
		
		System.out.println( "program shut down successfully" );
		
		
	
	}
		


	public static void main( String[] args )
	{
		Ex7_19_AirlineReservationSystem automatedAirlineReservationSystemObject = new Ex7_19_AirlineReservationSystem();
		automatedAirlineReservationSystemObject.processAssigningSeatsOnThePlane();
	}




}					// end class


	


