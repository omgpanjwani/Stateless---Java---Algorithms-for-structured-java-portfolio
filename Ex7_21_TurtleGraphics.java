
public class Ex7_21_TurtleGraphics
{
	private static final int FLOOR_SIZE_POSITION = 20;
	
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
	


	public static void main( String[] args )
	{
		Ex7_21_TurtleGraphics turtleGraphicsObject = new Ex7_21_TurtleGraphics();
		turtleGraphicsObject.processTurtleGraphicsMovementsOnTheFloor();
	}




}					// end class


	



