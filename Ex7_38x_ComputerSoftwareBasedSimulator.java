
import java.util.Scanner;
import java.security.SecureRandom;
import java.util.*;
import java.lang.*;

public class Ex7_38x_ComputerSoftwareBasedSimulator
{
	

	public static final int MAXIMUM_WORDS_IN_ONE_D_ARRAY = 256;
	public static final int MAXIMUM_SPECIAL_REGISTERS = 5;
	
	// Input / Output operations:
	public static final int READ_WORD_FROM_KEYBOARD_INTO_SPECIFIC_LOCATION_IN_MEMORY = 16;
	public static final int WRITE_WORD_FROM_SPECIFIC_LOCATION_IN_MEMORY_TO_SCREEN = 17;
	
	// Load/Store operations:
	public static final int LOAD_WORD_FROM_SPECIFIC_LOCATION_IN_MEMORY_INTO_ACCUMULATOR = 32;
	public static final int STORE_WORD_FROM_ACCUMULATOR_INTO_SPECIFIC_LOCATION_IN_MEMORY = 33;
	
	// Arithmetic operations:
	public static final int ADD_WORD_FROM_SPECIFIC_LOCATION_IN_MEMORY_TO_WORD_IN_ACCUMULATOR_LEAVE_RESULT_IN_ACCUMULATOR = 48;
	public static final int SUBTRACT_WORD_FROM_SPECIFIC_LOCATION_IN_MEMORY_FROM_WORD_IN_ACCUMULATOR_LEAVE_RESULT_IN_ACCUMULATOR = 49;
    public static final int DIVIDE_WORD_FROM_SPECIFIC_LOCATION_IN_MEMORY_INTO_WORD_IN_ACCUMULATOR_LEAVE_RESULT_IN_ACCUMULATOR = 50;
	public static final int MULTIPLY_WORD_FROM_SPECIFIC_LOCATION_IN_MEMORY_BY_WORD_IN_ACCUMULATOR_LEAVE_RESULT_IN_ACCUMULATOR = 51;
    public static final int REMAINDER_DIVIDE_WORD_FROM_SPECIFIC_LOCATION_IN_MEMORY_INTO_WORD_IN_ACCUMULATOR_LEAVE_RESULT_IN_ACCUMULATOR = 52;
    public static final int POWER_RAISE_THE_NUMBER_IN_THE_ACCUMLATOR_TO_THE_NUMBER_IN_THE_MEMORY_LEAVE_RESULT_IN_ACCUMULATOR = 53;
	
    // Transfer Of Control Operations:
	public static final int BRANCH_TO_A_SPECIFIC_LOCATION_IN_MEMORY = 64;
	
	public static final int BRANCH_TO_A_SPECIFIC_LOCATION_IN_MEMORY_IF_THE_ACCUMULATOR_IS_NEGATIVE = 65;
    public static final int BRANCH_TO_A_SPECIFIC_LOCATION_IN_MEMORY_IF_THE_ACCUMULATOR_IS_ZERO = 66;
	public static final int HALT_THE_PROGRAM_HAS_COMPLETED_ITS_TASK = 67;
	
	

    public int[] zeroOutArrayof100WordMemoryForSimpletron( int[] anArrayOf100WordMemoryForSimpletronIn )
	{

        int[] localArrayOf100WordsMemoryForSimpletron = new int[ anArrayOf100WordMemoryForSimpletronIn.length ];
		
		for ( int i = 0; i < localArrayOf100WordsMemoryForSimpletron.length; i++ )
		    localArrayOf100WordsMemoryForSimpletron[ i ] = 0;

        return localArrayOf100WordsMemoryForSimpletron;
	}
	
	public void zeroOutAllSpecialRegisters( int[] zeroOutAllSpecialRegistersIn )
	{
		for ( int i = 0; i < zeroOutAllSpecialRegistersIn.length; i++ )
			zeroOutAllSpecialRegistersIn[ i ] = 0;
		
    }
	
	
    public int[] loadProgramInToMemoryOrAnArrayInThisCase( int[] anArrayOf100WordMemoryForSimpletronIn, Scanner inputIn )
	{
		

        System.out.println( "*** Welcome to Simpletron!***" );
		System.out.println( "*** Please enter your program one instruction *** " );
		System.out.println( "( or data word ) at a time in hexadecimal.    *** " );
		System.out.println( "I will display the location number and a      *** " );
		System.out.println( "question mark (?).  You then type the word    *** " );
		System.out.println( "for that location.  Type -1869F to stop       *** " );
		System.out.println( "entering your program.                        *** " );
		
		
		System.out.println();
		
		int counter = -1;
		int enteredInstruction;
		
		int[] localArrayOf100WordsMemoryForSimpletron = new int[ anArrayOf100WordMemoryForSimpletronIn.length ];
		
        // for ( int i = 0; i < 4; i++ )
					
        do
        {
			
			counter++;
			
			System.out.printf( "%02X %c ", counter, '?' );


			enteredInstruction = inputIn.nextInt( 16 );
			
			
			
			if ( enteredInstruction != -99999 )
			{	
            
            // FIXED: Added an extra condition so the sentinel value doesn't get trapped here
                while ( enteredInstruction != -99999 && ( ( enteredInstruction < -0xFFFF ) || ( enteredInstruction > 0xFFFF ) ) )
                {

                    System.out.println( "Please enter number between -0xFFFF and 0xFFFF" );
			        enteredInstruction = inputIn.nextInt( 16 );
			    }



                localArrayOf100WordsMemoryForSimpletron[ counter ]  = enteredInstruction;
				
		
            }
			
			
		} while ( enteredInstruction != -99999 );
	    
	
        System.out.println( "*** Program loading/typing  completed ***" );
/*
		
		System.out.println( localArrayOf100WordsMemoryForSimpletron[ 0 ] );
		System.out.println( localArrayOf100WordsMemoryForSimpletron[ 1 ] );
		System.out.println( localArrayOf100WordsMemoryForSimpletron[ 2 ] );
		System.out.println( localArrayOf100WordsMemoryForSimpletron[ 3 ] );
		System.out.println( localArrayOf100WordsMemoryForSimpletron[ 4 ] );
		
*/
		
        return localArrayOf100WordsMemoryForSimpletron;

    }




	
    public void simpletronExecutesTheSMLProgram( int[] anArrayOf100WordMemoryForSimpletron, int[] accumulatorInstructionCounterOperationCodeOperandInstructionRegister, Scanner inputIn )		
	{

        System.out.println( "*** Program execution begins *** " );
		
		// accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 0 ] is accumulator
        // accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ] is instructionCounter
        // accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 2 ] is operationCode
        // accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ] is operand
        // accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 4 ] is instructionRegister
		
		accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 0 ] = 0;
		accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ] = 0;
		accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 2 ] = 0;
		accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ] = 0;
		accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 4 ] = 0;

	    accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 4 ] = anArrayOf100WordMemoryForSimpletron[ accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ] ];
        accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 2 ] = accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 4 ] / 256;
        accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ] = accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 4 ] % 256;


        
  		
        boolean fatalError = false;
		 
			
        while ( ( accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 2 ] != 67 ) && ( !fatalError ) )
		{	
		
            switch ( accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 2 ] )
			{
				

			    case READ_WORD_FROM_KEYBOARD_INTO_SPECIFIC_LOCATION_IN_MEMORY:
			        // display the prompt enter an integer then input the integer and store it in location memory[ operand ]
				    System.out.println();
				    System.out.printf( "%s", "Please enter hex value: " );
				    int integerEnteredByTheUser = inputIn.nextInt( 16 );
		
                    anArrayOf100WordMemoryForSimpletron[ accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ] ] = integerEnteredByTheUser;
                    
//888                    System.out.println( anArrayOf100WordMemoryForSimpletron[ accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ] ] );
					
					
					accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ]++;
                
				    
                    break;
            



                case WRITE_WORD_FROM_SPECIFIC_LOCATION_IN_MEMORY_TO_SCREEN:
			        // display the word from the specific location in memory onto the screen
				
				    int retrieveIntegerStoredInTheSpecificLocationInMemory = anArrayOf100WordMemoryForSimpletron[ accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ]  ];
				
                    System.out.printf( "\n%04X\n", retrieveIntegerStoredInTheSpecificLocationInMemory );
					
					accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ]++;
				
				    break;



				

	           case LOAD_WORD_FROM_SPECIFIC_LOCATION_IN_MEMORY_INTO_ACCUMULATOR:
                   // accumulator = memory[ operand ]
            
                   // accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 0 ] is accumulator
                   // accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ] is instructionCounter
                   // accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 2 ] is operationCode
                   // accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ] is operand
                   // accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 4 ] is instructionRegister


                   accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 0 ] = anArrayOf100WordMemoryForSimpletron[ accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ] ];

                   accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ]++;
				
			       //   instructionCounter++;
				
                   break;
				



               case STORE_WORD_FROM_ACCUMULATOR_INTO_SPECIFIC_LOCATION_IN_MEMORY:
			      // memory[ operand ] = accumulator
				
				  anArrayOf100WordMemoryForSimpletron[ accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ] ] = accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 0 ];
				
			      accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ]++;
				
			     //	instructionCounter++;
				
				 break;
				



	 
               case ADD_WORD_FROM_SPECIFIC_LOCATION_IN_MEMORY_TO_WORD_IN_ACCUMULATOR_LEAVE_RESULT_IN_ACCUMULATOR:

			      accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 0 ] += anArrayOf100WordMemoryForSimpletron[ accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ] ];
				
				
				
				
                  accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ]++;
				
//				  instructionCounter++;
				
			      break;
				




               case SUBTRACT_WORD_FROM_SPECIFIC_LOCATION_IN_MEMORY_FROM_WORD_IN_ACCUMULATOR_LEAVE_RESULT_IN_ACCUMULATOR:

			      accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 0 ] -= anArrayOf100WordMemoryForSimpletron[ accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ] ];
				
				
//				  System.out.println( accumulator );
				
                  accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ]++;
				
//				  instructionCounter++;
				
				  break;



				
			
	           case DIVIDE_WORD_FROM_SPECIFIC_LOCATION_IN_MEMORY_INTO_WORD_IN_ACCUMULATOR_LEAVE_RESULT_IN_ACCUMULATOR:


                  if ( anArrayOf100WordMemoryForSimpletron[accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ] ] != 0 )
			          accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 0 ] /= anArrayOf100WordMemoryForSimpletron[ accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ] ];
				  else
				  {
 					  
					  fatalError = true;
					  System.out.println( "***Attempt to divide by zero***" );
					  System.out.println( "***Simpletron execution abnormally terminated***" );
				  }
				  
				  
				
//				  System.out.println( accumulator );
				
		          accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ]++;
				
		//		  instructionCounter++;
				
				  break;
				



               case MULTIPLY_WORD_FROM_SPECIFIC_LOCATION_IN_MEMORY_BY_WORD_IN_ACCUMULATOR_LEAVE_RESULT_IN_ACCUMULATOR:

			      accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 0 ] *= anArrayOf100WordMemoryForSimpletron[ accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ] ];
				
				
                  accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ]++;
				
				
				  break;


               case REMAINDER_DIVIDE_WORD_FROM_SPECIFIC_LOCATION_IN_MEMORY_INTO_WORD_IN_ACCUMULATOR_LEAVE_RESULT_IN_ACCUMULATOR:

		
			       accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 0 ] %= anArrayOf100WordMemoryForSimpletron[ accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ] ];
				 

              	   
				   accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ]++;
			
//888        	       System.out.println( accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ] );
                   
     //888              System.out.println( anArrayOf100WordMemoryForSimpletron[ accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ] ] );
				   


               case POWER_RAISE_THE_NUMBER_IN_THE_ACCUMLATOR_TO_THE_NUMBER_IN_THE_MEMORY_LEAVE_RESULT_IN_ACCUMULATOR:

			     accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 0 ] = ( int ) Math.pow( accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 0 ], anArrayOf100WordMemoryForSimpletron[ accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ] ] );
				
//				  System.out.println( accumulator );
				
                  accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ]++;
				
		//888		  System.out.println( accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 0 ] );
//				  System.out.println( Math.pow( accumulatorInstructionCounterOperationCodeOperandInstructionRegister, anArrayOf100WordMemoryForSimpletron[ accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ] ] ) );
				  
//				  instructionCounter++;
				
				  break;


               case BRANCH_TO_A_SPECIFIC_LOCATION_IN_MEMORY:

			      accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ] =  accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ];
				  
//				  System.out.println( "specific locatin in memory" + instructionCounter + " " + operand );
				
				
				  break;
				



			   case BRANCH_TO_A_SPECIFIC_LOCATION_IN_MEMORY_IF_THE_ACCUMULATOR_IS_NEGATIVE:

			      if ( accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 0 ] < 0 )
					 accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ] = accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ];
				 
				

//                System.out.println( "specific locatin in memory" + instructionCounter + " " + operand  + accumulator );//
				
                  break;
				
				
			   case BRANCH_TO_A_SPECIFIC_LOCATION_IN_MEMORY_IF_THE_ACCUMULATOR_IS_ZERO:

                  if ( accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 0 ] == 0 )
					 accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ]  = accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ];

				  break;




				
			   case HALT_THE_PROGRAM_HAS_COMPLETED_ITS_TASK:
			      System.out.println( "Simpletron execution terminated" );
				
			 	  break;
				
	 	

            }
		
	        accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 4 ] = anArrayOf100WordMemoryForSimpletron[ accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ] ];
            accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 2 ] = accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 4 ] / 256;
            accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ] = accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 4 ] % 256;
			

//888            System.out.println( accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 4 ] );

     //888       System.out.println( anArrayOf100WordMemoryForSimpletron[ accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ] ] );
			
        
	    }
		





    }



	

	public void actionComputerSoftwareBasedSimulator()
	{

		Scanner input = new Scanner( System.in );
        SecureRandom generateRandomNumber = new SecureRandom();
		
        int[] anArrayOf100WordMemoryForSimpletron = new int[ MAXIMUM_WORDS_IN_ONE_D_ARRAY ];
		
        int[] accumulatorInstructionCounterOperationCodeOperandInstructionRegister = new int[ MAXIMUM_SPECIAL_REGISTERS ];



        anArrayOf100WordMemoryForSimpletron = zeroOutArrayof100WordMemoryForSimpletron( anArrayOf100WordMemoryForSimpletron );

		

		zeroOutAllSpecialRegisters( accumulatorInstructionCounterOperationCodeOperandInstructionRegister );

		
		anArrayOf100WordMemoryForSimpletron = loadProgramInToMemoryOrAnArrayInThisCase( anArrayOf100WordMemoryForSimpletron, input );
		



        simpletronExecutesTheSMLProgram( anArrayOf100WordMemoryForSimpletron, accumulatorInstructionCounterOperationCodeOperandInstructionRegister, input );






        System.out.println( "***\nREGISTERS: ***" );
	    
        int acc = accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 0 ];
		
	    System.out.printf( "accumulator           %s%04X\n", ( acc >= 0 ? "+" : "-" ), Math.abs( acc ) );
        System.out.printf( "instructionCounter    %02X\n", accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 1 ] );
        System.out.printf( "instructionRegister   %02X\n", accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 4 ] );
        System.out.printf( "operationCode         %02X\n", accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 2 ] );
        System.out.printf( "operand               %02X\n", accumulatorInstructionCounterOperationCodeOperandInstructionRegister[ 3 ] );
	
        System.out.println();
		
    	System.out.println( "***Memory Matrix:***" );

		System.out.print( "   " );
		
		for ( int column = 0; column < 16; column++ )
		{
			System.out.printf( " %5X", column );
		}
		
        
		System.out.println();
		

//		int counter = -1;
		
		for ( int row = 0; row < 256; row = row + 16 )
		{
            System.out.printf( "%02X ", row );

            for ( int col = 0; col < 16; col++ )
            {

//                counter++;
//                if ( anArrayOf100WordMemoryForSimpletron[ counter ] != -99999 )
                  int targetIndex = row + col;
			      int currentWordValue = anArrayOf100WordMemoryForSimpletron[ targetIndex ];
				  
				  System.out.printf( " %s%04X", currentWordValue >= 0 ? "+" : "-", Math.abs( currentWordValue ));
				
			}
			
			System.out.println();
			
        }
		
 
 

		
		
		
	}



	

	public static void main( String[] args )
	{

		Ex7_38x_ComputerSoftwareBasedSimulator softwareSimulator = new Ex7_38x_ComputerSoftwareBasedSimulator();
		
		softwareSimulator.actionComputerSoftwareBasedSimulator();
		
		
		
		
	}




}					// end class


