/*
Telephone nunber word generator - Standard telephone keypads contain the digits zero through nine.  The numbers two through nine each have three letters
associated with them fig 15 17 Many people find it difficult to memorise phone numbers so they use the correspondence between digits and letters to developed
seven letter words that correspond to their phone numbers.  For example a person whose telephone number is 686-2377 might use the correspondence indicated
in figure 15 17 to develop the seven letter word NUMBERS.  Every seven letter word corresponds to exactly one seven digit telephone number.  A restaurant
wishing to increase its takeout business could surely do so with the numbers 825-3688 i.e TAKEOUT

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



public class Ex15_5_TelephoneNumberWordGenerator
{
	
	public void convertStringPhoneNumberToNumericDigitsAndStoreInTheArrayOfDigitsAsNumeric( String telephoneNumberIn, int[] arrayOfDigitsInThePhoneNumberIn )
    {

		char firstDigit = telephoneNumberIn.charAt( 0 );
		int firstNumber = firstDigit - 48;
		arrayOfDigitsInThePhoneNumberIn[ 0 ] = firstNumber;
		
		
		char secondDigit = telephoneNumberIn.charAt( 1 );
		int secondNumber = secondDigit - 48;
		arrayOfDigitsInThePhoneNumberIn[ 1 ] = secondNumber;
		

		char thirdDigit = telephoneNumberIn.charAt( 2 );
		int thirdNumber = thirdDigit - 48;
		arrayOfDigitsInThePhoneNumberIn[ 2 ] = thirdNumber;
		

		char fourthDigit = telephoneNumberIn.charAt( 4 );
		int fourthNumber = fourthDigit - 48;
		arrayOfDigitsInThePhoneNumberIn[ 3 ] = fourthNumber;
		
		
		char fifthDigit = telephoneNumberIn.charAt( 5 );
		int fifthNumber = fifthDigit - 48;
        arrayOfDigitsInThePhoneNumberIn[ 4 ] = fifthNumber;
		

		char sixthDigit = telephoneNumberIn.charAt( 6 );
		int sixthNumber = sixthDigit - 48;
        arrayOfDigitsInThePhoneNumberIn[ 5 ] = sixthNumber;
		

		char seventhDigit = telephoneNumberIn.charAt( 7 );
		int seventhNumber = seventhDigit - 48;
        arrayOfDigitsInThePhoneNumberIn[ 6 ] = seventhNumber;
		
 
    }
	
	public int fillTheDictionaryArrayWithSevenLetterWord( String[] dictionaryOfTheSevenLetterWordsIn )
	{
		
		Scanner input = new Scanner( System.in );
  		
		
        try
        {

            input = new Scanner( Paths.get( "words_alpha.txt" ) );
        }
		catch ( IOException ioException )
		{
			System.err.println( "Error opening file.  Terminating." );
			System.exit( 1 );
		}
        
        int counterOfTheTotalSevenLetterWords = 0;

        try
        {

            while ( input.hasNext() )							// while there is more to read
            {

                String wordFromTheInternetFile = input.next();
				
				if ( wordFromTheInternetFile.length() == 7 )
				{	
				
					
					dictionaryOfTheSevenLetterWordsIn[ counterOfTheTotalSevenLetterWords  ] = wordFromTheInternetFile.toUpperCase();

//					System.out.println( dictionaryOfTheSevenLetterWordsIn[ counterOfTheTotalSevenLetterWords  ] );
				    counterOfTheTotalSevenLetterWords++;
					
					
				}
            }

        }
        catch ( NoSuchElementException elementException )
        {
            System.err.println( "File improperly formed.  Terminating." );
        }
        catch ( IllegalStateException stateException )
        {
            System.err.println( "Error reading from file.  Terminating." );
        }

		if ( input != null )
			input.close();
		
//		System.out.println( counterOfTheTotalSevenLetterWords - 1 );
		
		return counterOfTheTotalSevenLetterWords;
		
		
    }
	
	
	public boolean performABinarySearchOnTheDictionaryForEachWordProducedBySevenLoops( String[] dictionaryOfTheSevenLetterWordsIn, int totalWordsIn, String wordToSearchIn )
    {
		int low = 0; 															// low end of the search area
		int high = totalWordsIn - 1;				// high end of the search area
        int mid = ( low + high + 1 ) / 2;
		
		
		while ( low <= high )
		{
        	
//            int mid = low + ( high - low )  / 2;
			
			// compare the target word with the word at the middle index
			int result = wordToSearchIn.compareTo( dictionaryOfTheSevenLetterWordsIn[ mid ] );
			
			if ( result == 0 )
				return true;
			else if ( result < 0 )
				high = mid - 1;
			else
				low = mid + 1;
			
            mid = ( low + high + 1 ) / 2;
			
			
		}

        return false;
    }

	

	
	public void actionTelephoneNumberWordGenerator( String phoneIn )
	{

        SecureRandom generateRandomNumber = new SecureRandom();

		
		String[] threeLettersAssociatedWithPhoneNumberDigits = { "", "", "ABC", "DEF", "GHI", "JKL", "MNO", "PRS", "TUV", "WXY" };

        String telephoneNumber = phoneIn;
		
		int[] arrayOfDigitsInThePhoneNumber = new int[ 7 ];
		
		convertStringPhoneNumberToNumericDigitsAndStoreInTheArrayOfDigitsAsNumeric( telephoneNumber, arrayOfDigitsInThePhoneNumber );
		

//		for ( int i = 0; i < arrayOfDigitsInThePhoneNumber.length; i++ )
//			System.out.print( arrayOfDigitsInThePhoneNumber[ i ] + " " );
		
		
        System.out.println();
		
		
		
        String poolFirstBasedOnDigitFirst = threeLettersAssociatedWithPhoneNumberDigits[ arrayOfDigitsInThePhoneNumber[ 0 ] ];
        String poolSecondBasedOnDigitSecond = threeLettersAssociatedWithPhoneNumberDigits[ arrayOfDigitsInThePhoneNumber[ 1 ] ];
        String poolThirdBasedOnDigitThird = threeLettersAssociatedWithPhoneNumberDigits[ arrayOfDigitsInThePhoneNumber[ 2 ] ];
		String poolFourthBasedOnDigitFourth = threeLettersAssociatedWithPhoneNumberDigits[ arrayOfDigitsInThePhoneNumber[ 3 ] ];
		String poolFifthBasedOnDigitFifth = threeLettersAssociatedWithPhoneNumberDigits[ arrayOfDigitsInThePhoneNumber[ 4 ] ];
		String poolSixthBasedOnDigitSixth = threeLettersAssociatedWithPhoneNumberDigits[ arrayOfDigitsInThePhoneNumber[ 5 ] ];
		String poolSeventhBasedOnDigitSeventh = threeLettersAssociatedWithPhoneNumberDigits[ arrayOfDigitsInThePhoneNumber[ 6 ] ];
		
		
		
        String[] dictionaryOfTheSevenLetterWords = new String[ 50000 ];
		
		int totalSevenLetterWordsInTheDictionary = fillTheDictionaryArrayWithSevenLetterWord( dictionaryOfTheSevenLetterWords );
		
        Arrays.sort( dictionaryOfTheSevenLetterWords, 0, totalSevenLetterWordsInTheDictionary );
		
//   		String sevenLetterWord = "NUMBERS";
		
		
        String[] listOfSensibleWords = new String[ 100 ];
        int counterOfSensibleWords = 0;		
		
        for ( int i = 0; i < 3; i++ )
		{
			for ( int j = 0; j < 3; j++ )
			{
				for ( int k = 0; k < 3; k++ )
				{

                    for ( int l = 0; l < 3; l++ )
                    {

                        for ( int m = 0; m < 3; m++ )
                        {
                            for ( int n = 0; n < 3; n++ )
                            {

                                for ( int o = 0; o < 3; o++ )
                                {

                                    String sevenLetterWord = "" + poolFirstBasedOnDigitFirst.charAt( i )
                                                                 + poolSecondBasedOnDigitSecond.charAt( j )
                                                                 + poolThirdBasedOnDigitThird.charAt( k )
                                                                 + poolFourthBasedOnDigitFourth.charAt( l )
																 + poolFifthBasedOnDigitFifth.charAt( m )
																 + poolSixthBasedOnDigitSixth.charAt( n )
																 + poolSeventhBasedOnDigitSeventh.charAt( o );
																 
                                    
                                
								    if ( performABinarySearchOnTheDictionaryForEachWordProducedBySevenLoops( dictionaryOfTheSevenLetterWords, totalSevenLetterWordsInTheDictionary, sevenLetterWord ) )
                                    {
							            listOfSensibleWords[ counterOfSensibleWords ] = sevenLetterWord;
									    counterOfSensibleWords++;
										
										System.out.println( sevenLetterWord + "    " + telephoneNumber );
										
								    }
                                }
								
                            }
                        }
					}
                }
            }
        }
		System.out.println();
		
//		System.out.println( counterOfSensibleWords );
		
//		for ( int i = 0; i < counterOfSensibleWords; i++ )
//			System.out.println( listOfSensibleWords[ i ] );
		
		
    }
	

	

	public static void main( String[] args )
	{

		Ex15_5_TelephoneNumberWordGenerator telephoneNumberWordGenerator = new Ex15_5_TelephoneNumberWordGenerator();
		telephoneNumberWordGenerator.actionTelephoneNumberWordGenerator( "686-2377" );
		telephoneNumberWordGenerator.actionTelephoneNumberWordGenerator( "825-3688" );
		telephoneNumberWordGenerator.actionTelephoneNumberWordGenerator( "424-7288" );
		telephoneNumberWordGenerator.actionTelephoneNumberWordGenerator( "738-2273" );
		telephoneNumberWordGenerator.actionTelephoneNumberWordGenerator( "639-2277" );
		telephoneNumberWordGenerator.actionTelephoneNumberWordGenerator( "258-8725" );
		
		
		
		
	}



}    					// end class





