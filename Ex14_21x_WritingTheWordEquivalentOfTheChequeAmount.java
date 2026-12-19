import java.util.Scanner;
import java.security.SecureRandom;
import java.util.*;
import java.lang.*;

public class Ex14_21x_WritingTheWordEquivalentOfTheChequeAmount
{
	

	public void actionWritingWordEquivalentOfOfTheChequeAmount( double amount )
	{

		Scanner input = new Scanner( System.in );
        SecureRandom generateRandomNumber = new SecureRandom();
		
        String[] unitsAndTensArrayStoringZeroToNineteen = { "\"\"", "ONE", "TWO", "THREE", "FOUR", "FIVE", "SIX", "SEVEN", "EIGHT", "NINE", "TEN", "ELEVEN", "TWELVE", "THIRTEEN", "FOURTEEN", "FIFTEEN", "SIXTEEN", "SEVENTEEN", "EIGHTEEN", "NINETEEN" };
        String[] tensPoolArrayStoringTenToNinety = { "\"\"", "\"\"", "TWENTY", "THIRTY", "FORTY", "FIFTY", "SIXTY", "SEVENTY", "EIGTHY", "NINETY" };

		
		double amountInDigitsWithDecimal = amount;
		
        int amountInDigitsBeforeDecimal = ( int ) ( amountInDigitsWithDecimal );
		int amountInDigitsAsAWholeNumber = ( int )  ( amountInDigitsWithDecimal * 100 );
		int amountInDigitsAfterDecimal = ( int ) (  amountInDigitsAsAWholeNumber - ( amountInDigitsBeforeDecimal * 100 ) );
		

		StringBuilder makeAWordEquivalentOfTheChequeAmount = new StringBuilder( 100 );



		if ( amountInDigitsBeforeDecimal <= 19 )
		{
            String convertTheTwoDigitsNumberToWords = unitsAndTensArrayStoringZeroToNineteen[ amountInDigitsBeforeDecimal ];
		    System.out.println( amount );
			
       		System.out.println( convertTheTwoDigitsNumberToWords );
        }
        else
        {
			
            int positionCounter = 0;
            int saveIntegerUnitsPlace = -1;
			int backUpAmountInDigitsBeforeDecimal = amountInDigitsBeforeDecimal;
			int saveIntegerFor10000AndAbove = -1;
			

            while ( amountInDigitsBeforeDecimal > 0 )
            {

                positionCounter++;
                
                int quotient = amountInDigitsBeforeDecimal / 10;
                int remainder = amountInDigitsBeforeDecimal - ( quotient * 10 );
				
				if ( positionCounter == 1 )
				{
                    saveIntegerUnitsPlace = remainder;
                }
				
				if ( positionCounter == 2 )
				{
			        if ( remainder == 1 )
				    {
                        int makeAnInteger = saveIntegerUnitsPlace;
                        makeAnInteger = makeAnInteger + remainder * 10;
                        String convertTheTwoDigitsNumberToWords = unitsAndTensArrayStoringZeroToNineteen[ makeAnInteger ];
					    makeAWordEquivalentOfTheChequeAmount.insert( 0, convertTheTwoDigitsNumberToWords );
			            makeAWordEquivalentOfTheChequeAmount.insert( 0, " " );

					
			        }
				    else
				    {
                        if ( saveIntegerUnitsPlace > 0 )
						{	
                            String convertExtractedDigitToAWord = unitsAndTensArrayStoringZeroToNineteen[ saveIntegerUnitsPlace ];
					        makeAWordEquivalentOfTheChequeAmount.insert( 0, convertExtractedDigitToAWord );
			                makeAWordEquivalentOfTheChequeAmount.insert( 0, " " );
						}
                        if ( remainder > 0 )
						{	
					        String convertTheTwoDigitsNumberToWords = tensPoolArrayStoringTenToNinety[ remainder ];
                            makeAWordEquivalentOfTheChequeAmount.insert( 0, convertTheTwoDigitsNumberToWords );
			                makeAWordEquivalentOfTheChequeAmount.insert( 0, " " );

                        }
					}	
					
				}	

                if ( positionCounter == 3 )
				{	
					
					if ( remainder > 0 )
					{	
                        makeAWordEquivalentOfTheChequeAmount.insert( 0, " HUNDRED" );
					
					    String convertTheTwoDigitsNumberToWords = unitsAndTensArrayStoringZeroToNineteen[ remainder ];
                        makeAWordEquivalentOfTheChequeAmount.insert( 0, convertTheTwoDigitsNumberToWords );
			            makeAWordEquivalentOfTheChequeAmount.insert( 0, " " );
				    }
                }


                if ( positionCounter == 4 )
				{	
					if ( backUpAmountInDigitsBeforeDecimal > 9999 )
					{
						saveIntegerFor10000AndAbove = remainder;
						makeAWordEquivalentOfTheChequeAmount.insert( 0, " THOUSAND" );
					}
                    else
                    {						
                        makeAWordEquivalentOfTheChequeAmount.insert( 0, " THOUSAND" );
					    String convertTheTwoDigitsNumberToWords = unitsAndTensArrayStoringZeroToNineteen[ remainder ];
                        makeAWordEquivalentOfTheChequeAmount.insert( 0, convertTheTwoDigitsNumberToWords );
				    }
					
                }
				
				
                if ( positionCounter == 5 )
				{
					
			        if ( remainder == 1 )
				    {
                        int makeAnInteger = saveIntegerFor10000AndAbove;
                        makeAnInteger = makeAnInteger + remainder * 10;
                        String convertTheTwoDigitsNumberToWords = unitsAndTensArrayStoringZeroToNineteen[ makeAnInteger ];
					    makeAWordEquivalentOfTheChequeAmount.insert( 0, convertTheTwoDigitsNumberToWords );
			            makeAWordEquivalentOfTheChequeAmount.insert( 0, " " );

					
			        }
				    else
				    {
                        if ( saveIntegerFor10000AndAbove > 0 )
						{	
                            String convertExtractedDigitToAWord = unitsAndTensArrayStoringZeroToNineteen[ saveIntegerFor10000AndAbove ];
					        makeAWordEquivalentOfTheChequeAmount.insert( 0, convertExtractedDigitToAWord );
			                makeAWordEquivalentOfTheChequeAmount.insert( 0, " " );
						}
                        if ( remainder > 0 )
						{	
					        String convertTheTwoDigitsNumberToWords = tensPoolArrayStoringTenToNinety[ remainder ];
                            makeAWordEquivalentOfTheChequeAmount.insert( 0, convertTheTwoDigitsNumberToWords );
			                makeAWordEquivalentOfTheChequeAmount.insert( 0, " " );

                        }
					}	
					
                }


				
                amountInDigitsBeforeDecimal = quotient;

				
				
			}
			

			System.out.println( amount );
				
            System.out.println( makeAWordEquivalentOfTheChequeAmount );


			

				
		
		}
		

		
		
		
    
	}
	
	public static void main( String[] args )
	{

		Ex14_21x_WritingTheWordEquivalentOfTheChequeAmount writeWordEquivalentOfTheChequeAmount = new Ex14_21x_WritingTheWordEquivalentOfTheChequeAmount();
		writeWordEquivalentOfTheChequeAmount.actionWritingWordEquivalentOfOfTheChequeAmount( 10000 );
		writeWordEquivalentOfTheChequeAmount.actionWritingWordEquivalentOfOfTheChequeAmount( 351 );
		writeWordEquivalentOfTheChequeAmount.actionWritingWordEquivalentOfOfTheChequeAmount( 19 );
		writeWordEquivalentOfTheChequeAmount.actionWritingWordEquivalentOfOfTheChequeAmount( 9505 );
		writeWordEquivalentOfTheChequeAmount.actionWritingWordEquivalentOfOfTheChequeAmount( 5000 );
		
		
	}



}    					// end class


