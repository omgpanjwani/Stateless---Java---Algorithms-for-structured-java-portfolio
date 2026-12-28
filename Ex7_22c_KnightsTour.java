
import java.util.Scanner;
import java.security.SecureRandom;
import java.util.*;
import java.lang.*;

public class Ex7_22c_KnightsTour
{

    public void zeroOutTwoDimensionalArrayBoard( int[][] twoDimensionalArrayBoard )
	{

        
		for ( int row = 0; row < twoDimensionalArrayBoard.length; row++ )
		{	
			for ( int column = 0; column < twoDimensionalArrayBoard[ row ].length; column++ )
			{

                twoDimensionalArrayBoard[ row ] [ column ] = 0;
            }

        }

    }
	
    public void moveTheKnightAroundTheChessBoard( int[][] twoDimensionalArrayBoardIn, int[] horizontalArrayDescribesEightMovesIn, int[] verticalArrayDescribesEightMovesIn, int[] arrayOfCurrrentRowandCurrentColumnIn, int[][] accessibilityArray )
    {
        int checkAllMovesOfAKnight = 8;
        int counterOfMovesMade = 1;
        boolean knightTrapped = false;
		
        // Mark absolute first starting square position step as "01"
        int currentRow = arrayOfCurrrentRowandCurrentColumnIn[0];
        int currentColumn = arrayOfCurrrentRowandCurrentColumnIn[1];
        twoDimensionalArrayBoardIn[ currentRow ] [ currentColumn ] = counterOfMovesMade;
        
        // LOOP 1 (Outside the while loop): Update accessibility for step "01" neighbors right away
        decrementNeighbors(currentRow, currentColumn, verticalArrayDescribesEightMovesIn, horizontalArrayDescribesEightMovesIn, accessibilityArray);
        
        counterOfMovesMade++;
		
        while ( ( counterOfMovesMade <= 64 ) && ( !knightTrapped ) )
        {
            boolean moveFound = false;
            int lowestAccessibility = 12; // Start higher than max possible (8)
            int bestMoveNumber = -1;
				
            // Scan loop to look at all 8 paths for the lowest score
            for ( int moveNO = 0; moveNO < checkAllMovesOfAKnight; moveNO++ )
            {
                int testRow = currentRow + verticalArrayDescribesEightMovesIn[ moveNO ];
                int testColumn = currentColumn + horizontalArrayDescribesEightMovesIn[ moveNO ];
   
                if ( ( testRow >= 0 && testRow <= 7 ) && ( testColumn >= 0 && testColumn <= 7 ) )
                {	
                    // Confirm the square is unvisited
                    if ( twoDimensionalArrayBoardIn[ testRow ] [ testColumn ] == 0 )
                    {
                        // Strict less-than (<) automatically acts as our tie-breaker
                        if ( accessibilityArray[ testRow ] [ testColumn ] < lowestAccessibility )
                        {
                            lowestAccessibility = accessibilityArray[ testRow ] [ testColumn ];
                            bestMoveNumber = moveNO;
                        }
                    }
                }
            }

            // If a valid best option was found, execute the jump
            if ( bestMoveNumber != -1 )
            {
                currentRow += verticalArrayDescribesEightMovesIn[ bestMoveNumber ];
                currentColumn += horizontalArrayDescribesEightMovesIn[ bestMoveNumber ];
				
                twoDimensionalArrayBoardIn[ currentRow ] [ currentColumn ] = counterOfMovesMade;
					
                arrayOfCurrrentRowandCurrentColumnIn[0] = currentRow;
                arrayOfCurrrentRowandCurrentColumnIn[1] = currentColumn;
                
                moveFound = true;
                
                // LOOP 2 (Inside the while loop): Update accessibility for our new square's neighbors
                decrementNeighbors(currentRow, currentColumn, verticalArrayDescribesEightMovesIn, horizontalArrayDescribesEightMovesIn, accessibilityArray);
            }
		
            if ( moveFound )
            {    
                counterOfMovesMade++;
            }
            else
            {    
                knightTrapped = true;
            }
        }
    }

    // THE DECREMENT HELPER METHOD
    // This looks at all 8 directions from a point and subtracts 1 from valid squares
    public void decrementNeighbors(int rowIn, int colIn, int[] vertMoves, int[] horizMoves, int[][] accessArray) 
    {
        for ( int i = 0; i < 8; i++ )
        {
            int neighborRow = rowIn + vertMoves[ i ];
            int neighborCol = colIn + horizMoves[ i ];
            
            // Guard: Ensure we stay inside the 8x8 chessboard boundaries
            if ( ( neighborRow >= 0 && neighborRow <= 7 ) && ( neighborCol >= 0 && neighborCol <= 7 ) )
            {
                accessArray[ neighborRow ][ neighborCol ]--;
            }
        }
    }







	public void actionKnightsTourOnTheChessBoard()
	{

		Scanner input = new Scanner( System.in );
        SecureRandom generateRandomNumber = new SecureRandom();
		
        

        int[][] twoDimensionalArrayBoard = new int[ 8 ] [ 8 ];
        int[][] accessibilityArray = {{ 2, 3, 4, 4, 4, 4, 3, 2 },
			                          { 3, 4, 6, 6, 6, 6, 4, 3 },
								      { 4, 6, 8, 8, 8, 8, 6, 4 },
								      { 4, 6, 8, 8, 8, 8, 6, 4 },
								      { 4, 6, 8, 8, 8, 8, 6, 4 },
								      { 4, 6, 8, 8, 8, 8, 6, 4 },
								      { 3, 4, 6, 6, 6, 6, 4, 3 },
		                              { 2, 3, 4, 4, 4, 4, 3, 2 } };


		zeroOutTwoDimensionalArrayBoard( twoDimensionalArrayBoard );
		
    
	    int[] horizontalArrayDescribesEightMoves = { 2, 1, -1, -2, -2, -1, 1, 2 };
	   	int[] verticalArrayDescribesEightMoves = { -1, -2, -2, -1, 1, 2, 2, 1 };
		int[] arrayOfCurrrentRowandCurrentColumn = { 5, 4 };
		
        moveTheKnightAroundTheChessBoard( twoDimensionalArrayBoard, horizontalArrayDescribesEightMoves, verticalArrayDescribesEightMoves, arrayOfCurrrentRowandCurrentColumn, accessibilityArray );
		
		
        for ( int row = 0; row < 8; row++ )
		{	
            for ( int column = 0; column < 8; column++ )
            { 
                System.out.printf( "%02d ", twoDimensionalArrayBoard[ row ] [ column ] );				
	        }
			System.out.println();
		}
		
		System.out.println( accessibilityArray[ 0 ] [ 0 ] );
		System.out.println( accessibilityArray[ 1 ] [ 0 ] );
		System.out.println( accessibilityArray[ 0 ] [ 1 ] );
		
		System.out.println( accessibilityArray[ 7 ] [ 2 ] );
		System.out.println( accessibilityArray[ 6 ] [ 2 ] );
		
			
	}
    
	public static void main( String[] args )
	{

		Ex7_22c_KnightsTour knightsTourOnTheChessBoard = new Ex7_22c_KnightsTour();
		
		knightsTourOnTheChessBoard.actionKnightsTourOnTheChessBoard();
		
		
		
		
		
	}




}					// end class


